package jp.example.kenko.util;

/**
 * 文字列の共通処理。
 */
public final class StringUtil {

	private StringUtil() {
	}

	public static boolean isEmpty(String value) {
		return value == null || value.length() == 0;
	}

	/** LIKE で特別な意味を持つ文字（% _ \）を、ただの文字として検索できるようにする */
	public static String escapeLike(String value) {
		return value.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
	}

	/** HTML に出す文字列の変換。スクリプトレットで値を出すときは必ず通す */
	public static String escapeHtml(Object value) {
		if (value == null) {
			return "";
		}
		return value.toString().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("\"", "&quot;").replace("'", "&#39;");
	}
}
