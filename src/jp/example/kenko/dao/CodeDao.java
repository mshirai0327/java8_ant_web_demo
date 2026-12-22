package jp.example.kenko.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.example.kenko.dto.CodeDto;
import jp.example.kenko.util.DbUtil;

/**
 * コードマスタ（m_code）と部署マスタ（m_department）の DAO。
 */
public class CodeDao {

	private final Connection con;

	public CodeDao(Connection con) {
		this.con = con;
	}

	public List<CodeDto> findByType(String codeType) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement(
					"SELECT code_value, code_name FROM m_code WHERE code_type = ? ORDER BY sort_no");
			ps.setString(1, codeType);
			rs = ps.executeQuery();
			return toList(rs);
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	public List<CodeDto> findDepartments() throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement("SELECT dept_cd, dept_name FROM m_department ORDER BY sort_no");
			rs = ps.executeQuery();
			return toList(rs);
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	private List<CodeDto> toList(ResultSet rs) throws SQLException {
		List<CodeDto> list = new ArrayList<CodeDto>();
		while (rs.next()) {
			CodeDto code = new CodeDto();
			code.setValue(rs.getString(1));
			code.setName(rs.getString(2));
			list.add(code);
		}
		return list;
	}
}
