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
import jp.example.kenko.dto.CheckupForm;
import jp.example.kenko.service.CheckupService;

/**
 * 健診結果の登録・更新。確認画面でセッションに入れた内容を保存する。
 */
public class CheckupCompleteServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(CheckupCompleteServlet.class.getName());

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			HttpSession session = request.getSession();
			CheckupForm form = (CheckupForm) session.getAttribute(AppConst.SESSION_CHECKUP_FORM);
			if (form == null) {
				// 二重に送信された場合や、セッションが切れた場合
				redirect(request, response, "/checkup/list");
				return;
			}
			session.removeAttribute(AppConst.SESSION_CHECKUP_FORM);
			String userId = getLoginUser(request).getUserId();
			try {
				new CheckupService().save(form, userId);
				logger.info("健診結果を保存しました empNo=" + form.getEmpNo() + " userId=" + userId);
				setMessage(request, "健診結果を保存しました（" + form.getEmpNo() + "）");
			} catch (BusinessException e) {
				logger.warning("健診結果を保存できませんでした empNo=" + form.getEmpNo() + " userId=" + userId + " " + e.getMessage());
				setMessage(request, e.getMessage());
			}
			redirect(request, response, "/checkup/list?fiscalYear=" + form.getFiscalYear());
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
