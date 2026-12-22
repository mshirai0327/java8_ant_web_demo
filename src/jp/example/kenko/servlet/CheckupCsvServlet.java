package jp.example.kenko.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Logger;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.dto.CheckupListDto;
import jp.example.kenko.service.CheckupService;
import jp.example.kenko.util.CsvUtil;
import jp.example.kenko.util.DateUtil;

/**
 * 健診結果の CSV ダウンロード。検索条件は一覧と同じ。
 */
public class CheckupCsvServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(CheckupCsvServlet.class.getName());

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int fiscalYear = CheckupListServlet.getFiscalYear(getParam(request, "fiscalYear"));
			List<CheckupListDto> rows = new CheckupService().search(fiscalYear, getParam(request, "deptCd"),
					getParam(request, "judgeKbn"));
			logger.info("健診結果の CSV を出力します 件数=" + rows.size() + " userId=" + getLoginUser(request).getUserId());

			// getWriter より前に文字コードを決める
			response.setContentType("text/csv; charset=" + CsvUtil.ENCODING);
			response.setHeader("Content-Disposition", "attachment; filename=\"checkup_" + fiscalYear + ".csv\"");
			PrintWriter out = response.getWriter();
			out.print(CsvUtil.toLine("従業員番号", "氏名", "部署", "受診日", "判定"));
			for (CheckupListDto row : rows) {
				out.print(CsvUtil.toLine(row.getEmpNo(), row.getEmpName(), row.getDeptName(),
						DateUtil.format(row.getCheckupDate()),
						row.getJudgeKbn() == null ? "未受診" : row.getJudgeKbn()));
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
