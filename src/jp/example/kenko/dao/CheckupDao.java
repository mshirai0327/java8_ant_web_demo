package jp.example.kenko.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.dto.CheckupDto;
import jp.example.kenko.dto.CheckupListDto;
import jp.example.kenko.util.DbUtil;
import jp.example.kenko.util.StringUtil;

/**
 * 健康診断（t_checkup）の DAO。
 */
public class CheckupDao {

	private final Connection con;

	public CheckupDao(Connection con) {
		this.con = con;
	}

	/**
	 * 在籍中の従業員と、その年度の健診結果の一覧。受けていない人も含む。
	 *
	 * @param deptCd 部署コード。空なら条件にしない
	 * @param judgeKbn 判定区分。空なら条件にしない。AppConst.JUDGE_NONE なら未受診の人だけ
	 */
	public List<CheckupListDto> search(int fiscalYear, String deptCd, String judgeKbn) throws SQLException {
		StringBuilder sql = new StringBuilder();
		List<Object> params = new ArrayList<Object>();
		sql.append("SELECT e.emp_no, e.emp_name, d.dept_name, c.checkup_date, c.judge_kbn, j.code_name AS judge_name");
		sql.append(" FROM m_employee e");
		sql.append(" INNER JOIN m_department d ON d.dept_cd = e.dept_cd");
		// 年度の条件は WHERE ではなく ON に書く。WHERE に書くと未受診の人が消える
		sql.append(" LEFT JOIN t_checkup c ON c.emp_no = e.emp_no AND c.fiscal_year = ?");
		params.add(fiscalYear);
		sql.append(" LEFT JOIN m_code j ON j.code_type = 'JUDGE' AND j.code_value = c.judge_kbn");
		sql.append(" WHERE (e.retire_date IS NULL OR e.retire_date >= CURRENT_DATE)");
		if (!StringUtil.isEmpty(deptCd)) {
			sql.append(" AND e.dept_cd = ?");
			params.add(deptCd);
		}
		if (AppConst.JUDGE_NONE.equals(judgeKbn)) {
			sql.append(" AND c.checkup_id IS NULL");
		} else if (!StringUtil.isEmpty(judgeKbn)) {
			sql.append(" AND c.judge_kbn = ?");
			params.add(judgeKbn);
		}
		sql.append(" ORDER BY d.sort_no, e.emp_no");

		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < params.size(); i++) {
				ps.setObject(i + 1, params.get(i));
			}
			rs = ps.executeQuery();
			List<CheckupListDto> list = new ArrayList<CheckupListDto>();
			while (rs.next()) {
				CheckupListDto row = new CheckupListDto();
				row.setEmpNo(rs.getString("emp_no"));
				row.setEmpName(rs.getString("emp_name"));
				row.setDeptName(rs.getString("dept_name"));
				row.setCheckupDate(rs.getDate("checkup_date"));
				row.setJudgeKbn(rs.getString("judge_kbn"));
				row.setJudgeName(rs.getString("judge_name"));
				list.add(row);
			}
			return list;
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	/** @return 健診結果。なければ null */
	public CheckupDto find(String empNo, int fiscalYear) throws SQLException {
		String sql = "SELECT checkup_id, emp_no, fiscal_year, checkup_date, height, weight, bp_high, bp_low,"
				+ " hba1c, ldl, judge_kbn, version FROM t_checkup WHERE emp_no = ? AND fiscal_year = ?";
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, empNo);
			ps.setInt(2, fiscalYear);
			rs = ps.executeQuery();
			if (!rs.next()) {
				return null;
			}
			CheckupDto dto = new CheckupDto();
			dto.setCheckupId(rs.getInt("checkup_id"));
			dto.setEmpNo(rs.getString("emp_no"));
			dto.setFiscalYear(rs.getInt("fiscal_year"));
			dto.setCheckupDate(rs.getDate("checkup_date"));
			dto.setHeight(rs.getBigDecimal("height"));
			dto.setWeight(rs.getBigDecimal("weight"));
			dto.setBpHigh(rs.getInt("bp_high"));
			dto.setBpLow(rs.getInt("bp_low"));
			dto.setHba1c(rs.getBigDecimal("hba1c"));
			dto.setLdl(rs.getInt("ldl"));
			dto.setJudgeKbn(rs.getString("judge_kbn"));
			dto.setVersion(rs.getInt("version"));
			return dto;
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	public void insert(CheckupDto dto, String userId) throws SQLException {
		String sql = "INSERT INTO t_checkup (checkup_date, height, weight, bp_high, bp_low, hba1c, ldl, judge_kbn,"
				+ " updated_by, emp_no, fiscal_year, created_by, created_at, updated_at, version)"
				+ " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)";
		PreparedStatement ps = null;
		try {
			ps = con.prepareStatement(sql);
			setValues(ps, dto, userId);
			ps.setString(10, dto.getEmpNo());
			ps.setInt(11, dto.getFiscalYear());
			ps.setString(12, userId);
			ps.executeUpdate();
		} finally {
			DbUtil.close(null, ps);
		}
	}

	/** @return 更新した件数。0 なら、ほかの人が先に更新している */
	public int update(CheckupDto dto, String userId) throws SQLException {
		String sql = "UPDATE t_checkup SET checkup_date = ?, height = ?, weight = ?, bp_high = ?, bp_low = ?,"
				+ " hba1c = ?, ldl = ?, judge_kbn = ?, updated_by = ?, updated_at = CURRENT_TIMESTAMP,"
				+ " version = version + 1 WHERE emp_no = ? AND fiscal_year = ? AND version = ?";
		PreparedStatement ps = null;
		try {
			ps = con.prepareStatement(sql);
			setValues(ps, dto, userId);
			ps.setString(10, dto.getEmpNo());
			ps.setInt(11, dto.getFiscalYear());
			ps.setInt(12, dto.getVersion());
			return ps.executeUpdate();
		} finally {
			DbUtil.close(null, ps);
		}
	}

	/** INSERT と UPDATE で共通の、1〜9番目の引数 */
	private void setValues(PreparedStatement ps, CheckupDto dto, String userId) throws SQLException {
		ps.setDate(1, dto.getCheckupDate());
		ps.setBigDecimal(2, dto.getHeight());
		ps.setBigDecimal(3, dto.getWeight());
		ps.setInt(4, dto.getBpHigh());
		ps.setInt(5, dto.getBpLow());
		ps.setBigDecimal(6, dto.getHba1c());
		ps.setInt(7, dto.getLdl());
		ps.setString(8, dto.getJudgeKbn());
		ps.setString(9, userId);
	}
}
