package jp.example.kenko.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.example.kenko.dto.EmployeeDto;
import jp.example.kenko.util.DbUtil;
import jp.example.kenko.util.StringUtil;

/**
 * 従業員マスタ（m_employee）の DAO。
 */
public class EmployeeDao {

	private static final String SELECT = "SELECT e.emp_no, e.emp_name, e.emp_kana, e.gender_kbn, e.birth_date,"
			+ " e.dept_cd, d.dept_name, e.hire_date, e.retire_date, e.version"
			+ " FROM m_employee e INNER JOIN m_department d ON d.dept_cd = e.dept_cd";

	private final Connection con;

	public EmployeeDao(Connection con) {
		this.con = con;
	}

	/**
	 * 従業員の検索。
	 *
	 * @param keyword 氏名・カナ・従業員番号の一部。空なら条件にしない
	 * @param deptCd 部署コード。空なら条件にしない
	 * @param includeRetired 退職者も含めるなら true
	 */
	public List<EmployeeDto> search(String keyword, String deptCd, boolean includeRetired) throws SQLException {
		// 条件の数だけ SQL と引数を足していく
		StringBuilder sql = new StringBuilder(SELECT);
		List<Object> params = new ArrayList<Object>();
		sql.append(" WHERE 1 = 1");
		if (!StringUtil.isEmpty(keyword)) {
			sql.append(" AND (e.emp_name LIKE ? OR e.emp_kana LIKE ? OR e.emp_no LIKE ?)");
			String pattern = "%" + StringUtil.escapeLike(keyword) + "%";
			params.add(pattern);
			params.add(pattern);
			params.add(pattern);
		}
		if (!StringUtil.isEmpty(deptCd)) {
			sql.append(" AND e.dept_cd = ?");
			params.add(deptCd);
		}
		if (!includeRetired) {
			sql.append(" AND (e.retire_date IS NULL OR e.retire_date >= CURRENT_DATE)");
		}
		sql.append(" ORDER BY e.emp_no");

		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement(sql.toString());
			for (int i = 0; i < params.size(); i++) {
				ps.setObject(i + 1, params.get(i));
			}
			rs = ps.executeQuery();
			List<EmployeeDto> list = new ArrayList<EmployeeDto>();
			while (rs.next()) {
				list.add(toDto(rs));
			}
			return list;
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	/** @return 従業員。いなければ null */
	public EmployeeDto findByEmpNo(String empNo) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement(SELECT + " WHERE e.emp_no = ?");
			ps.setString(1, empNo);
			rs = ps.executeQuery();
			return rs.next() ? toDto(rs) : null;
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	public void insert(EmployeeDto emp, String userId) throws SQLException {
		String sql = "INSERT INTO m_employee (emp_no, emp_name, emp_kana, gender_kbn, birth_date, dept_cd,"
				+ " hire_date, retire_date, created_by, created_at, updated_by, updated_at, version)"
				+ " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, ?, CURRENT_TIMESTAMP, 1)";
		PreparedStatement ps = null;
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, emp.getEmpNo());
			ps.setString(2, emp.getEmpName());
			ps.setString(3, emp.getEmpKana());
			ps.setString(4, emp.getGenderKbn());
			ps.setDate(5, emp.getBirthDate());
			ps.setString(6, emp.getDeptCd());
			ps.setDate(7, emp.getHireDate());
			ps.setDate(8, emp.getRetireDate());
			ps.setString(9, userId);
			ps.setString(10, userId);
			ps.executeUpdate();
		} finally {
			DbUtil.close(null, ps);
		}
	}

	/** @return 更新した件数。0 なら、ほかの人が先に更新している */
	public int update(EmployeeDto emp, String userId) throws SQLException {
		String sql = "UPDATE m_employee SET emp_name = ?, emp_kana = ?, gender_kbn = ?, birth_date = ?,"
				+ " dept_cd = ?, hire_date = ?, retire_date = ?,"
				+ " updated_by = ?, updated_at = CURRENT_TIMESTAMP, version = version + 1"
				+ " WHERE emp_no = ? AND version = ?";
		PreparedStatement ps = null;
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, emp.getEmpName());
			ps.setString(2, emp.getEmpKana());
			ps.setString(3, emp.getGenderKbn());
			ps.setDate(4, emp.getBirthDate());
			ps.setString(5, emp.getDeptCd());
			ps.setDate(6, emp.getHireDate());
			ps.setDate(7, emp.getRetireDate());
			ps.setString(8, userId);
			ps.setString(9, emp.getEmpNo());
			ps.setInt(10, emp.getVersion());
			return ps.executeUpdate();
		} finally {
			DbUtil.close(null, ps);
		}
	}

	private EmployeeDto toDto(ResultSet rs) throws SQLException {
		EmployeeDto emp = new EmployeeDto();
		emp.setEmpNo(rs.getString("emp_no"));
		emp.setEmpName(rs.getString("emp_name"));
		emp.setEmpKana(rs.getString("emp_kana"));
		emp.setGenderKbn(rs.getString("gender_kbn"));
		emp.setBirthDate(rs.getDate("birth_date"));
		emp.setDeptCd(rs.getString("dept_cd"));
		emp.setDeptName(rs.getString("dept_name"));
		emp.setHireDate(rs.getDate("hire_date"));
		emp.setRetireDate(rs.getDate("retire_date"));
		emp.setVersion(rs.getInt("version"));
		return emp;
	}
}
