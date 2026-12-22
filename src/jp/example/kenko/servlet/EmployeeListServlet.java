package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.service.CodeService;
import jp.example.kenko.service.EmployeeService;

/**
 * 従業員一覧。
 */
public class EmployeeListServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String keyword = getParam(request, "keyword");
			String deptCd = getParam(request, "deptCd");
			boolean includeRetired = "1".equals(getParam(request, "includeRetired"));

			request.setAttribute("keyword", keyword);
			request.setAttribute("deptCd", deptCd);
			request.setAttribute("includeRetired", includeRetired);
			request.setAttribute("departments", new CodeService().getDepartments());
			request.setAttribute("employees", new EmployeeService().search(keyword, deptCd, includeRetired));
			forward(request, response, "employee/list.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
