package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.UUID;
import java.util.logging.Logger;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.dto.UserDto;
import jp.example.kenko.service.LoginService;

/**
 * ログイン。
 */
public class LoginServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(LoginServlet.class.getName());

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		if (session.getAttribute(AppConst.SESSION_TOKEN) == null) {
			session.setAttribute(AppConst.SESSION_TOKEN, UUID.randomUUID().toString());
		}
		forward(request, response, "login.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String userId = getParam(request, "userId");
			UserDto user = new LoginService().login(userId, getParam(request, "password"));
			if (user == null) {
				logger.warning("ログイン失敗 ip=" + request.getRemoteAddr());
				// どちらが違うのかは教えない
				request.setAttribute("error", "ユーザーIDまたはパスワードが違います");
				forward(request, response, "login.jsp");
				return;
			}
			// ログインの前後でセッション ID を変える（セッション固定攻撃の対策）
			request.changeSessionId();
			HttpSession session = request.getSession();
			session.setAttribute(AppConst.SESSION_USER, user);
			session.setAttribute(AppConst.SESSION_TOKEN, UUID.randomUUID().toString());
			logger.info("ログイン userId=" + user.getUserId());
			redirect(request, response, "/menu");
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
