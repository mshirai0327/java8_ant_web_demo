<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="jp.example.kenko.dto.CodeDto"%>
<%@ page import="jp.example.kenko.dto.EmployeeDto"%>
<%@ page import="jp.example.kenko.util.DateUtil"%>
<%@ page import="jp.example.kenko.util.StringUtil"%>
<%
	// この画面は JSTL を使わず、スクリプトレットで書いてある（書き方の違いを見比べるため）
	pageContext.setAttribute("title", "従業員一覧");
	@SuppressWarnings("unchecked")
	List<EmployeeDto> employees = (List<EmployeeDto>) request.getAttribute("employees");
	@SuppressWarnings("unchecked")
	List<CodeDto> departments = (List<CodeDto>) request.getAttribute("departments");
	String deptCd = (String) request.getAttribute("deptCd");
	boolean includeRetired = (Boolean) request.getAttribute("includeRetired");
%>
<%@ include file="../common/header.jsp"%>
<form method="get" action="list" class="search">
	<label>氏名・カナ・番号 <input type="text" name="keyword" value="<%=StringUtil.escapeHtml(request.getAttribute("keyword"))%>"></label>
	<label>部署
	<select name="deptCd">
		<option value="">すべて</option>
<%
	for (CodeDto dept : departments) {
%>
		<option value="<%=StringUtil.escapeHtml(dept.getValue())%>"<%=dept.getValue().equals(deptCd) ? " selected" : ""%>><%=StringUtil.escapeHtml(dept.getName())%></option>
<%
	}
%>
	</select></label>
	<label><input type="checkbox" name="includeRetired" value="1"<%=includeRetired ? " checked" : ""%>> 退職者も含める</label>
	<input type="submit" value="検索">
</form>
<p><a href="input">新規登録</a></p>
<%
	if (employees.isEmpty()) {
%>
<p>該当する従業員はいません。</p>
<%
	} else {
%>
<p><%=employees.size()%>件</p>
<table class="list">
	<tr><th>従業員番号</th><th>氏名</th><th>カナ</th><th>部署</th><th>入社日</th><th>退職日</th></tr>
<%
		for (EmployeeDto emp : employees) {
%>
	<tr>
		<td><a href="input?empNo=<%=StringUtil.escapeHtml(emp.getEmpNo())%>"><%=StringUtil.escapeHtml(emp.getEmpNo())%></a></td>
		<td><%=StringUtil.escapeHtml(emp.getEmpName())%></td>
		<td><%=StringUtil.escapeHtml(emp.getEmpKana())%></td>
		<td><%=StringUtil.escapeHtml(emp.getDeptName())%></td>
		<td><%=DateUtil.format(emp.getHireDate())%></td>
		<td><%=DateUtil.format(emp.getRetireDate())%></td>
	</tr>
<%
		}
%>
</table>
<%
	}
%>
<%@ include file="../common/footer.jsp"%>
