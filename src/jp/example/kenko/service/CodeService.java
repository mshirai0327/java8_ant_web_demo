package jp.example.kenko.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import jp.example.kenko.dao.CodeDao;
import jp.example.kenko.dto.CodeDto;
import jp.example.kenko.util.DbUtil;

/**
 * プルダウンなどに使う区分値の取得。
 */
public class CodeService {

	public List<CodeDto> getCodes(String codeType) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new CodeDao(con).findByType(codeType);
		} finally {
			DbUtil.close(con);
		}
	}

	public List<CodeDto> getDepartments() throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new CodeDao(con).findDepartments();
		} finally {
			DbUtil.close(con);
		}
	}

	/** 一覧の中から値に合う名称を探す。なければ空文字 */
	public static String getName(List<CodeDto> codes, String value) {
		for (CodeDto code : codes) {
			if (code.getValue().equals(value)) {
				return code.getName();
			}
		}
		return "";
	}

	public static boolean contains(List<CodeDto> codes, String value) {
		for (CodeDto code : codes) {
			if (code.getValue().equals(value)) {
				return true;
			}
		}
		return false;
	}
}
