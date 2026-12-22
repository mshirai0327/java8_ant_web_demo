package jp.example.kenko.servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BaseServlet;
import jp.example.kenko.dto.EmployeeDto;
import jp.example.kenko.dto.InterviewDto;
import jp.example.kenko.service.CodeService;
import jp.example.kenko.service.EmployeeService;
import jp.example.kenko.service.InterviewService;
import jp.example.kenko.util.DateUtil;

/**
 * 1人分の面談記録の表示と登録。
 */
public class InterviewRegisterServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getLogger(InterviewRegisterServlet.class.getName());

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			show(request, response, getParam(request, "empNo"));
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String empNo = getParam(request, "empNo");
			if (new EmployeeService().find(empNo) == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
			CodeService codeService = new CodeService();
			Date interviewDate = DateUtil.parse(getParam(request, "interviewDate"));
			String reasonKbn = getParam(request, "reasonKbn");
			String workKbn = getParam(request, "workKbn");
			String memo = getParam(request, "memo");

			// 入力チェック。ほかの画面では Service にあるが、ここではサーブレットに直接書いてある
			List<String> errors = new ArrayList<String>();
			if (interviewDate == null || interviewDate.after(new java.util.Date())) {
				errors.add("面談日を今日までの日付で入力してください");
			}
			if (!CodeService.contains(codeService.getCodes(AppConst.CODE_REASON), reasonKbn)) {
				errors.add("面談理由を選択してください");
			}
			if (!CodeService.contains(codeService.getCodes(AppConst.CODE_WORK), workKbn)) {
				errors.add("就業区分を選択してください");
			}
			if (memo.isEmpty() || memo.length() > 1000) {
				errors.add("所見を1000文字以内で入力してください");
			}
			if (!errors.isEmpty()) {
				request.setAttribute("errors", errors);
				show(request, response, empNo);
				return;
			}

			InterviewDto dto = new InterviewDto();
			dto.setEmpNo(empNo);
			dto.setInterviewDate(interviewDate);
			dto.setReasonKbn(reasonKbn);
			dto.setWorkKbn(workKbn);
			dto.setMemo(memo);
			String userId = getLoginUser(request).getUserId();
			new InterviewService().register(dto, userId);
			logger.info("面談記録を登録しました empNo=" + empNo + " userId=" + userId);
			setMessage(request, "面談記録を登録しました");
			redirect(request, response, "/interview/register?empNo=" + empNo);
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}

	private void show(HttpServletRequest request, HttpServletResponse response, String empNo)
			throws ServletException, IOException, SQLException {
		EmployeeDto emp = new EmployeeService().find(empNo);
		if (emp == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}
		CodeService codeService = new CodeService();
		request.setAttribute("employee", emp);
		request.setAttribute("reasons", codeService.getCodes(AppConst.CODE_REASON));
		request.setAttribute("works", codeService.getCodes(AppConst.CODE_WORK));
		request.setAttribute("history", new InterviewService().getHistory(empNo));
		forward(request, response, "interview/register.jsp");
	}
}
