package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.dto.EmployeeDto;
import jp.example.kenko.dto.EmployeeForm;
import jp.example.kenko.service.CodeService;
import jp.example.kenko.service.EmployeeService;
import jp.example.kenko.util.DateUtil;

/**
 * 従業員の入力画面。empNo があれば変更、なければ新規登録。
 */
public class EmployeeInputServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			EmployeeForm form = new EmployeeForm();
			String empNo = getParam(request, "empNo");
			if ("1".equals(getParam(request, "back"))) {
				// 確認画面から戻ったとき。入力した内容をもう一度表示する
				form = (EmployeeForm) request.getSession().getAttribute(AppConst.SESSION_EMPLOYEE_FORM);
				if (form == null) {
					redirect(request, response, "/employee/list");
					return;
				}
			} else if (!empNo.isEmpty()) {
				EmployeeDto emp = new EmployeeService().find(empNo);
				if (emp == null) {
					response.sendError(HttpServletResponse.SC_NOT_FOUND);
					return;
				}
				form.setEmpNo(emp.getEmpNo());
				form.setEmpName(emp.getEmpName());
				form.setEmpKana(emp.getEmpKana());
				form.setGenderKbn(emp.getGenderKbn());
				form.setBirthDate(DateUtil.format(emp.getBirthDate()));
				form.setDeptCd(emp.getDeptCd());
				form.setHireDate(DateUtil.format(emp.getHireDate()));
				form.setRetireDate(DateUtil.format(emp.getRetireDate()));
				form.setVersion(String.valueOf(emp.getVersion()));
			}
			request.setAttribute("form", form);
			request.setAttribute("genders", new CodeService().getCodes(AppConst.CODE_GENDER));
			request.setAttribute("departments", new CodeService().getDepartments());
			forward(request, response, "employee/input.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
