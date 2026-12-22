package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.dto.CodeDto;
import jp.example.kenko.dto.EmployeeForm;
import jp.example.kenko.service.CodeService;
import jp.example.kenko.service.EmployeeService;

/**
 * 従業員の確認画面。
 */
public class EmployeeConfirmServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			EmployeeForm form = new EmployeeForm();
			form.setEmpNo(getParam(request, "empNo"));
			form.setEmpName(getParam(request, "empName"));
			form.setEmpKana(getParam(request, "empKana"));
			form.setGenderKbn(getParam(request, "genderKbn"));
			form.setBirthDate(getParam(request, "birthDate"));
			form.setDeptCd(getParam(request, "deptCd"));
			form.setHireDate(getParam(request, "hireDate"));
			form.setRetireDate(getParam(request, "retireDate"));
			form.setVersion(getParam(request, "version"));
			if (!form.getVersion().matches("[0-9]{0,9}")) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST);
				return;
			}

			List<CodeDto> genders = new CodeService().getCodes(AppConst.CODE_GENDER);
			List<CodeDto> departments = new CodeService().getDepartments();
			request.setAttribute("form", form);
			List<String> errors = new EmployeeService().validate(form);
			if (!errors.isEmpty()) {
				request.setAttribute("errors", errors);
				request.setAttribute("genders", genders);
				request.setAttribute("departments", departments);
				forward(request, response, "employee/input.jsp");
				return;
			}
			request.getSession().setAttribute(AppConst.SESSION_EMPLOYEE_FORM, form);
			request.setAttribute("genderName", CodeService.getName(genders, form.getGenderKbn()));
			request.setAttribute("deptName", CodeService.getName(departments, form.getDeptCd()));
			forward(request, response, "employee/confirm.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
