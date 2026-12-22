package jp.example.kenko.common;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.dto.UserDto;

/**
 * すべてのサーブレットの親クラス。
 */
public abstract class BaseServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	/** リクエストパラメータを取り出す。ない場合は空文字。前後の空白は除く */
	protected String getParam(HttpServletRequest request, String name) {
		String value = request.getParameter(name);
		if (value == null) {
			return "";
		}
		return value.trim();
	}

	/** WEB-INF/jsp の下の JSP に処理を渡す */
	protected void forward(HttpServletRequest request, HttpServletResponse response, String jsp)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/jsp/" + jsp).forward(request, response);
	}

	/** アプリ内の URL にリダイレクトする */
	protected void redirect(HttpServletRequest request, HttpServletResponse response, String path)
			throws IOException {
		response.sendRedirect(request.getContextPath() + path);
	}

	protected UserDto getLoginUser(HttpServletRequest request) {
		return (UserDto) request.getSession().getAttribute(AppConst.SESSION_USER);
	}

	/** リダイレクト先の画面で1回だけ表示するメッセージ */
	protected void setMessage(HttpServletRequest request, String message) {
		request.getSession().setAttribute(AppConst.SESSION_MESSAGE, message);
	}
}
