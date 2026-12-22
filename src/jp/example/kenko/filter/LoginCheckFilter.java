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
import jp.example.kenko.dto.UserDto;

/**
 * ログインと権限を確認するフィルタ。
 */
public class LoginCheckFilter implements Filter {

	@Override
	public void init(FilterConfig config) throws ServletException {
	}

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest) req;
		HttpServletResponse response = (HttpServletResponse) res;
		String path = request.getServletPath();

		if (path.equals("/login") || path.startsWith("/css/")) {
			chain.doFilter(request, response);
			return;
		}

		HttpSession session = request.getSession(false);
		UserDto user = session == null ? null : (UserDto) session.getAttribute(AppConst.SESSION_USER);
		if (user == null) {
			response.sendRedirect(request.getContextPath() + "/login");
			return;
		}
		// 面談記録は産業医だけが見られる
		if (path.startsWith("/interview/") && !AppConst.ROLE_DOCTOR.equals(user.getRoleKbn())) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN);
			return;
		}

		// 健康情報がブラウザや途中のサーバーに残らないようにする
		response.setHeader("Cache-Control", "no-store");
		chain.doFilter(request, response);
	}

	@Override
	public void destroy() {
	}
}
