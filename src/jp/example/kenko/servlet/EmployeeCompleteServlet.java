package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Logger;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.common.BusinessException;
import jp.example.kenko.dto.EmployeeForm;
import jp.example.kenko.service.EmployeeService;

/**
 * 従業員の登録・更新。確認画面でセッションに入れた内容を保存する。
 */
public class EmployeeCompleteServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(EmployeeCompleteServlet.class.getName());

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			HttpSession session = request.getSession();
			EmployeeForm form = (EmployeeForm) session.getAttribute(AppConst.SESSION_EMPLOYEE_FORM);
			if (form == null) {
				// 二重に送信された場合や、セッションが切れた場合
				redirect(request, response, "/employee/list");
				return;
			}
			session.removeAttribute(AppConst.SESSION_EMPLOYEE_FORM);
			String userId = getLoginUser(request).getUserId();
			try {
				new EmployeeService().save(form, userId);
				logger.info("従業員を保存しました empNo=" + form.getEmpNo() + " userId=" + userId);
				setMessage(request, "従業員を保存しました（" + form.getEmpNo() + "）");
			} catch (BusinessException e) {
				logger.warning("従業員を保存できませんでした empNo=" + form.getEmpNo() + " userId=" + userId + " " + e.getMessage());
				setMessage(request, e.getMessage());
			}
			redirect(request, response, "/employee/list");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
