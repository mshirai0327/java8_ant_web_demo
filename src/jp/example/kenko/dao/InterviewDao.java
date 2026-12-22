package jp.example.kenko.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.example.kenko.dto.InterviewDto;
import jp.example.kenko.dto.InterviewTargetDto;
import jp.example.kenko.util.DbUtil;

/**
 * 産業医面談（t_interview）の DAO。
 */
public class InterviewDao {

	private final Connection con;

	public InterviewDao(Connection con) {
		this.con = con;
	}

	/** その年度の健診が D 判定の、在籍中の従業員 */
	public List<InterviewTargetDto> findTargets(int fiscalYear) throws SQLException {
		String sql = "SELECT e.emp_no, e.emp_name, d.dept_name, c.checkup_date,"
				+ " (SELECT MAX(i.interview_date) FROM t_interview i WHERE i.emp_no = e.emp_no) AS last_date"
				+ " FROM t_checkup c"
				+ " INNER JOIN m_employee e ON e.emp_no = c.emp_no"
				+ " INNER JOIN m_department d ON d.dept_cd = e.dept_cd"
				+ " WHERE c.fiscal_year = ? AND c.judge_kbn = 'D'"
				+ " AND (e.retire_date IS NULL OR e.retire_date >= CURRENT_DATE)"
				+ " ORDER BY c.checkup_date, e.emp_no";
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement(sql);
			ps.setInt(1, fiscalYear);
			rs = ps.executeQuery();
			List<InterviewTargetDto> list = new ArrayList<InterviewTargetDto>();
			while (rs.next()) {
				InterviewTargetDto dto = new InterviewTargetDto();
				dto.setEmpNo(rs.getString("emp_no"));
				dto.setEmpName(rs.getString("emp_name"));
				dto.setDeptName(rs.getString("dept_name"));
				dto.setCheckupDate(rs.getDate("checkup_date"));
				dto.setLastInterviewDate(rs.getDate("last_date"));
				list.add(dto);
			}
			return list;
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	/** 1人分の面談記録。新しい順 */
	public List<InterviewDto> findByEmpNo(String empNo) throws SQLException {
		String sql = "SELECT i.emp_no, i.interview_date, i.reason_kbn, r.code_name AS reason_name,"
				+ " i.work_kbn, w.code_name AS work_name, i.memo, i.created_by"
				+ " FROM t_interview i"
				+ " LEFT JOIN m_code r ON r.code_type = 'REASON' AND r.code_value = i.reason_kbn"
				+ " LEFT JOIN m_code w ON w.code_type = 'WORK' AND w.code_value = i.work_kbn"
				+ " WHERE i.emp_no = ? ORDER BY i.interview_date DESC, i.interview_id DESC";
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, empNo);
			rs = ps.executeQuery();
			List<InterviewDto> list = new ArrayList<InterviewDto>();
			while (rs.next()) {
				InterviewDto dto = new InterviewDto();
				dto.setEmpNo(rs.getString("emp_no"));
				dto.setInterviewDate(rs.getDate("interview_date"));
				dto.setReasonKbn(rs.getString("reason_kbn"));
				dto.setReasonName(rs.getString("reason_name"));
				dto.setWorkKbn(rs.getString("work_kbn"));
				dto.setWorkName(rs.getString("work_name"));
				dto.setMemo(rs.getString("memo"));
				dto.setCreatedBy(rs.getString("created_by"));
				list.add(dto);
			}
			return list;
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	public void insert(InterviewDto dto, String userId) throws SQLException {
		String sql = "INSERT INTO t_interview (emp_no, interview_date, reason_kbn, work_kbn, memo, created_by, created_at)"
				+ " VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";
		PreparedStatement ps = null;
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, dto.getEmpNo());
			ps.setDate(2, dto.getInterviewDate());
			ps.setString(3, dto.getReasonKbn());
			ps.setString(4, dto.getWorkKbn());
			ps.setString(5, dto.getMemo());
			ps.setString(6, userId);
			ps.executeUpdate();
		} finally {
			DbUtil.close(null, ps);
		}
	}
}
