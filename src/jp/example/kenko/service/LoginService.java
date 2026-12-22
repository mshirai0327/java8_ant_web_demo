package jp.example.kenko.service;

import java.sql.Connection;
import java.sql.SQLException;

import jp.example.kenko.dao.UserDao;
import jp.example.kenko.dto.UserDto;
import jp.example.kenko.util.DbUtil;
import jp.example.kenko.util.PasswordUtil;

/**
 * ログインの処理。
 */
public class LoginService {

	/** @return ログインできた利用者。ID かパスワードが違えば null */
	public UserDto login(String userId, String password) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			UserDao dao = new UserDao(con);
			String hash = dao.findPasswordHash(userId);
			boolean matched = PasswordUtil.matches(password, hash == null ? PasswordUtil.DUMMY_HASH : hash);
			if (hash == null || !matched) {
				return null;
			}
			return dao.findById(userId);
		} finally {
			DbUtil.close(con);
		}
	}
}
