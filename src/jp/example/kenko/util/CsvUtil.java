package jp.example.kenko.util;

/**
 * CSV の共通処理。
 */
public final class CsvUtil {

	/** Excel でそのまま開けるよう、Windows の Shift_JIS にする */
	public static final String ENCODING = "MS932";

	private static final String CRLF = "\r\n";

	private CsvUtil() {
	}

	/** 1行分の文字列を作る。すべての項目を " で囲む */
	public static String toLine(Object... values) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < values.length; i++) {
			if (i > 0) {
				sb.append(",");
			}
			String value = values[i] == null ? "" : values[i].toString();
			sb.append("\"").append(value.replace("\"", "\"\"")).append("\"");
		}
		return sb.append(CRLF).toString();
	}
}
