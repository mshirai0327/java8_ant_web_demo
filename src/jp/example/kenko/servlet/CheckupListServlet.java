package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.service.CheckupService;
import jp.example.kenko.service.CodeService;
import jp.example.kenko.util.DateUtil;

/**
 * 健診結果の一覧。
 */
public class CheckupListServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	/** 年度のパラメータ。ない場合や数字でない場合は今の年度 */
	static int getFiscalYear(String value) {
		if (value.matches("[0-9]{4}")) {
			return Integer.parseInt(value);
		}
		return DateUtil.getCurrentFiscalYear();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int fiscalYear = getFiscalYear(getParam(request, "fiscalYear"));
			String deptCd = getParam(request, "deptCd");
			String judgeKbn = getParam(request, "judgeKbn");

			request.setAttribute("fiscalYear", fiscalYear);
			request.setAttribute("currentFiscalYear", DateUtil.getCurrentFiscalYear());
			request.setAttribute("deptCd", deptCd);
			request.setAttribute("judgeKbn", judgeKbn);
			request.setAttribute("departments", new CodeService().getDepartments());
			request.setAttribute("judges", new CodeService().getCodes(AppConst.CODE_JUDGE));
			request.setAttribute("rows", new CheckupService().search(fiscalYear, deptCd, judgeKbn));
			forward(request, response, "checkup/list.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
