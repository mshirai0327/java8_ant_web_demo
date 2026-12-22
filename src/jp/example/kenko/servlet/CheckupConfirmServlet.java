package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.dto.CheckupDto;
import jp.example.kenko.dto.CheckupForm;
import jp.example.kenko.dto.EmployeeDto;
import jp.example.kenko.service.CheckupService;
import jp.example.kenko.service.CodeService;
import jp.example.kenko.service.EmployeeService;
import jp.example.kenko.service.JudgeLogic;

/**
 * 健診結果の確認画面。ここで判定も計算して見せる。
 */
public class CheckupConfirmServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			EmployeeDto emp = new EmployeeService().find(getParam(request, "empNo"));
			if (emp == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
			CheckupForm form = new CheckupForm();
			form.setEmpNo(emp.getEmpNo());
			form.setEmpName(emp.getEmpName());
			form.setFiscalYear(getParam(request, "fiscalYear"));
			form.setCheckupDate(getParam(request, "checkupDate"));
			form.setHeight(getParam(request, "height"));
			form.setWeight(getParam(request, "weight"));
			form.setBpHigh(getParam(request, "bpHigh"));
			form.setBpLow(getParam(request, "bpLow"));
			form.setHba1c(getParam(request, "hba1c"));
			form.setLdl(getParam(request, "ldl"));
			form.setVersion(getParam(request, "version"));
			if (!form.getFiscalYear().matches("[0-9]{4}") || !form.getVersion().matches("[0-9]{0,9}")) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST);
				return;
			}

			CheckupService service = new CheckupService();
			request.setAttribute("form", form);
			List<String> errors = service.validate(form);
			if (!errors.isEmpty()) {
				request.setAttribute("errors", errors);
				forward(request, response, "checkup/input.jsp");
				return;
			}
			request.getSession().setAttribute(AppConst.SESSION_CHECKUP_FORM, form);
			CheckupDto dto = service.toDto(form);
			request.setAttribute("bmi", new JudgeLogic().calcBmi(dto.getHeight(), dto.getWeight()));
			request.setAttribute("judgeKbn", dto.getJudgeKbn());
			request.setAttribute("judgeName",
					CodeService.getName(new CodeService().getCodes(AppConst.CODE_JUDGE), dto.getJudgeKbn()));
			forward(request, response, "checkup/confirm.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
