package jp.example.kenko.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import jp.example.kenko.dao.InterviewDao;
import jp.example.kenko.dto.InterviewDto;
import jp.example.kenko.dto.InterviewTargetDto;
import jp.example.kenko.util.DbUtil;

/**
 * 産業医面談の処理。
 */
public class InterviewService {

	public List<InterviewTargetDto> getTargets(int fiscalYear) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new InterviewDao(con).findTargets(fiscalYear);
		} finally {
			DbUtil.close(con);
		}
	}

	public List<InterviewDto> getHistory(String empNo) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new InterviewDao(con).findByEmpNo(empNo);
		} finally {
			DbUtil.close(con);
		}
	}

	public void register(InterviewDto dto, String userId) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			new InterviewDao(con).insert(dto, userId);
			con.commit();
		} catch (SQLException e) {
			DbUtil.rollback(con);
			throw e;
		} finally {
			DbUtil.close(con);
		}
	}
}
