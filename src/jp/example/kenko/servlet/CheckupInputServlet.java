package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.dto.CheckupDto;
import jp.example.kenko.dto.CheckupForm;
import jp.example.kenko.dto.EmployeeDto;
import jp.example.kenko.service.CheckupService;
import jp.example.kenko.service.EmployeeService;
import jp.example.kenko.util.DateUtil;

/**
 * 健診結果の入力画面。その年度の結果があれば変更、なければ新規登録。
 */
public class CheckupInputServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			CheckupForm form = new CheckupForm();
			if ("1".equals(getParam(request, "back"))) {
				form = (CheckupForm) request.getSession().getAttribute(AppConst.SESSION_CHECKUP_FORM);
				if (form == null) {
					redirect(request, response, "/checkup/list");
					return;
				}
			} else {
				EmployeeDto emp = new EmployeeService().find(getParam(request, "empNo"));
				if (emp == null) {
					response.sendError(HttpServletResponse.SC_NOT_FOUND);
					return;
				}
				int fiscalYear = CheckupListServlet.getFiscalYear(getParam(request, "fiscalYear"));
				form.setEmpNo(emp.getEmpNo());
				form.setEmpName(emp.getEmpName());
				form.setFiscalYear(String.valueOf(fiscalYear));
				CheckupDto dto = new CheckupService().find(emp.getEmpNo(), fiscalYear);
				if (dto != null) {
					form.setCheckupDate(DateUtil.format(dto.getCheckupDate()));
					form.setHeight(dto.getHeight().toPlainString());
					form.setWeight(dto.getWeight().toPlainString());
					form.setBpHigh(String.valueOf(dto.getBpHigh()));
					form.setBpLow(String.valueOf(dto.getBpLow()));
					form.setHba1c(dto.getHba1c().toPlainString());
					form.setLdl(String.valueOf(dto.getLdl()));
					form.setVersion(String.valueOf(dto.getVersion()));
				}
			}
			request.setAttribute("form", form);
			forward(request, response, "checkup/input.jsp");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
