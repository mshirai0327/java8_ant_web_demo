package jp.example.kenko.batch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.dao.CheckupDao;
import jp.example.kenko.dto.CheckupListDto;
import jp.example.kenko.util.CsvUtil;
import jp.example.kenko.util.DateUtil;
import jp.example.kenko.util.DbUtil;

/**
 * 健診の未受診者の一覧を CSV に出すバッチ。
 *
 * 引数: 設定ファイルのパス [年度]（年度を省略すると今の年度）
 * 終了コード: 0 = 正常、1 = 引数の誤り、9 = 異常終了
 */
public class NotExaminedListBatch {

	public static void main(String[] args) {
		if (args.length < 1 || args.length > 2 || (args.length == 2 && !args[1].matches("[0-9]{4}"))) {
			System.err.println("使い方: NotExaminedListBatch 設定ファイル [年度]");
			System.exit(1);
		}
		int fiscalYear = args.length == 2 ? Integer.parseInt(args[1]) : DateUtil.getCurrentFiscalYear();
		try {
			log("開始 年度=" + fiscalYear);
			int count = new NotExaminedListBatch().execute(args[0], fiscalYear);
			log("正常終了 件数=" + count);
		} catch (Exception e) {
			log("異常終了 " + e);
			e.printStackTrace();
			System.exit(9);
		}
	}

	private int execute(String configPath, int fiscalYear) throws IOException, SQLException {
		Properties config = new Properties();
		FileInputStream in = new FileInputStream(configPath);
		try {
			config.load(in);
		} finally {
			in.close();
		}

		List<CheckupListDto> rows;
		Connection con = null;
		try {
			// Tomcat の外で動くので、コネクションプール（DbUtil.getConnection）は使えない
			con = DriverManager.getConnection(config.getProperty("db.url"), config.getProperty("db.user"),
					config.getProperty("db.password"));
			rows = new CheckupDao(con).search(fiscalYear, "", AppConst.JUDGE_NONE);
		} finally {
			DbUtil.close(con);
		}

		File dir = new File(config.getProperty("out.dir"));
		if (!dir.isDirectory() && !dir.mkdirs()) {
			throw new IOException("出力先のフォルダを作れません: " + dir.getAbsolutePath());
		}
		File file = new File(dir, "not_examined_" + fiscalYear + ".csv");
		Writer writer = new OutputStreamWriter(new FileOutputStream(file), CsvUtil.ENCODING);
		try {
			writer.write(CsvUtil.toLine("従業員番号", "氏名", "部署"));
			for (CheckupListDto row : rows) {
				writer.write(CsvUtil.toLine(row.getEmpNo(), row.getEmpName(), row.getDeptName()));
			}
		} finally {
			writer.close();
		}
		log("出力 " + file.getPath());
		return rows.size();
	}

	private static void log(String message) {
		System.out.println(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date())
				+ " [NotExaminedListBatch] " + message);
	}
}
