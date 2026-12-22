package jp.example.kenko.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.example.kenko.common.AppConst;

/**
 * POST のとき、画面に埋め込んだトークンを確認するフィルタ（CSRF 対策）。
 * POST するフォームには、必ず hidden で token を入れること。
 */
public class TokenCheckFilter implements Filter {

	@Override
	public void init(FilterConfig config) throws ServletException {
	}

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest) req;
		HttpServletResponse response = (HttpServletResponse) res;

		if ("POST".equals(request.getMethod())) {
			HttpSession session = request.getSession(false);
			Object token = session == null ? null : session.getAttribute(AppConst.SESSION_TOKEN);
			if (token == null || !token.equals(request.getParameter("token"))) {
				if (request.getServletPath().equals("/login")) {
					// ログイン画面を開いたままセッションが切れた場合。もう一度表示する
					response.sendRedirect(request.getContextPath() + "/login");
				} else {
					response.sendError(HttpServletResponse.SC_FORBIDDEN);
				}
				return;
			}
		}
		chain.doFilter(request, response);
	}

	@Override
	public void destroy() {
	}
}
