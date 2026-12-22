package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.service.InterviewService;
import jp.example.kenko.util.DateUtil;

/**
 * 面談の対象者一覧（今年度の健診が D 判定の人）。
 */
public class InterviewListServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int fiscalYear = DateUtil.getCurrentFiscalYear();
			request.setAttribute("fiscalYear", fiscalYear);
			request.setAttribute("targets", new InterviewService().getTargets(fiscalYear));
			forward(request, response, "interview/list.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
