package jp.example.kenko.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jp.example.kenko.dto.UserDto;
import jp.example.kenko.util.DbUtil;

/**
 * 利用者マスタ（m_user）の DAO。
 */
public class UserDao {

	private final Connection con;

	public UserDao(Connection con) {
		this.con = con;
	}

	/** @return 利用者。いなければ null */
	public UserDto findById(String userId) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement("SELECT user_id, user_name, role_kbn FROM m_user WHERE user_id = ?");
			ps.setString(1, userId);
			rs = ps.executeQuery();
			if (!rs.next()) {
				return null;
			}
			UserDto user = new UserDto();
			user.setUserId(rs.getString("user_id"));
			user.setUserName(rs.getString("user_name"));
			user.setRoleKbn(rs.getString("role_kbn"));
			return user;
		} finally {
			DbUtil.close(rs, ps);
		}
	}

	/** @return パスワードのハッシュ。利用者がいなければ null */
	public String findPasswordHash(String userId) throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = con.prepareStatement("SELECT password_hash FROM m_user WHERE user_id = ?");
			ps.setString(1, userId);
			rs = ps.executeQuery();
			return rs.next() ? rs.getString("password_hash") : null;
		} finally {
			DbUtil.close(rs, ps);
		}
	}
}
