package jp.example.kenko.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

/**
 * DB 接続の共通処理。
 */
public final class DbUtil {

	private static final Logger logger = Logger.getLogger(DbUtil.class.getName());

	/** context.xml の Resource の name と合わせる */
	private static final String JNDI_NAME = "java:comp/env/jdbc/kenko";

	private DbUtil() {
	}

	/**
	 * コネクションプールから接続を取り出す。自動コミットは切ってある。
	 * Tomcat の中でしか使えない（バッチからは使えない）。
	 */
	public static Connection getConnection() throws SQLException {
		try {
			DataSource ds = (DataSource) new InitialContext().lookup(JNDI_NAME);
			Connection con = ds.getConnection();
			con.setAutoCommit(false);
			return con;
		} catch (NamingException e) {
			throw new SQLException("DB の接続設定が見つかりません。META-INF/context.xml を確認してください", e);
		}
	}

	public static void rollback(Connection con) {
		if (con != null) {
			try {
				con.rollback();
			} catch (SQLException e) {
				logger.log(Level.WARNING, "ロールバックに失敗しました", e);
			}
		}
	}

	/** プールから取り出した接続の場合、切断ではなくプールに返す */
	public static void close(Connection con) {
		if (con != null) {
			try {
				con.close();
			} catch (SQLException e) {
				logger.log(Level.WARNING, "接続のクローズに失敗しました", e);
			}
		}
	}

	public static void close(ResultSet rs, Statement stmt) {
		if (rs != null) {
			try {
				rs.close();
			} catch (SQLException e) {
				logger.log(Level.WARNING, "ResultSet のクローズに失敗しました", e);
			}
		}
		if (stmt != null) {
			try {
				stmt.close();
			} catch (SQLException e) {
				logger.log(Level.WARNING, "Statement のクローズに失敗しました", e);
			}
		}
	}
}
