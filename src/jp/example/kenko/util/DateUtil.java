package jp.example.kenko.util;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * 日付の共通処理。
 */
public final class DateUtil {

	private static final String FORMAT = "yyyy-MM-dd";

	private DateUtil() {
	}

	/** yyyy-MM-dd の文字列を日付にする。空、形式違い、存在しない日付なら null */
	public static Date parse(String value) {
		if (value == null || !value.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
			return null;
		}
		// SimpleDateFormat はスレッドセーフではないので、static で共有せず毎回作る
		SimpleDateFormat sdf = new SimpleDateFormat(FORMAT);
		sdf.setLenient(false);
		try {
			return new Date(sdf.parse(value).getTime());
		} catch (ParseException e) {
			return null;
		}
	}

	public static String format(java.util.Date date) {
		if (date == null) {
			return "";
		}
		return new SimpleDateFormat(FORMAT).format(date);
	}

	/** 日付が入る年度（4月始まり） */
	public static int getFiscalYear(java.util.Date date) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		int year = cal.get(Calendar.YEAR);
		if (cal.get(Calendar.MONTH) < Calendar.APRIL) {
			return year - 1;
		}
		return year;
	}

	public static int getCurrentFiscalYear() {
		return getFiscalYear(new java.util.Date());
	}
}
