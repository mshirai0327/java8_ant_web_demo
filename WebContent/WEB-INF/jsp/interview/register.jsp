<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<c:set var="title" value="面談記録"/>
<%@ include file="../common/header.jsp"%>
<p><c:out value="${employee.empNo}"/> <c:out value="${employee.empName}"/>（<c:out value="${employee.deptName}"/>）</p>
<form method="post" action="register" onsubmit="return confirm('登録した記録は変更できません。登録しますか？');">
	<input type="hidden" name="token" value="${sessionScope.token}">
	<input type="hidden" name="empNo" value="<c:out value="${employee.empNo}"/>">
	<table class="input">
		<tr><th>面談日</th><td><input type="date" name="interviewDate" value="<c:out value="${param.interviewDate}"/>"></td></tr>
		<tr>
			<th>面談理由</th>
			<td>
			<select name="reasonKbn">
				<option value="">選択してください</option>
				<c:forEach var="code" items="${reasons}">
				<option value="<c:out value="${code.value}"/>"<c:if test="${code.value == param.reasonKbn}"> selected</c:if>><c:out value="${code.name}"/></option>
				</c:forEach>
			</select>
			</td>
		</tr>
		<tr>
			<th>就業区分</th>
			<td>
			<select name="workKbn">
				<option value="">選択してください</option>
				<c:forEach var="code" items="${works}">
				<option value="<c:out value="${code.value}"/>"<c:if test="${code.value == param.workKbn}"> selected</c:if>><c:out value="${code.name}"/></option>
				</c:forEach>
			</select>
			</td>
		</tr>
		<tr><th>所見</th><td><textarea name="memo" rows="5" cols="60"><c:out value="${param.memo}"/></textarea></td></tr>
	</table>
	<p><input type="submit" value="登録"> <a href="list">対象者一覧へ戻る</a></p>
</form>
<h2>これまでの記録</h2>
<c:choose>
<c:when test="${empty history}"><p>記録はありません。</p></c:when>
<c:otherwise>
<table class="list">
	<tr><th>面談日</th><th>面談理由</th><th>就業区分</th><th>所見</th><th>登録者</th></tr>
	<c:forEach var="row" items="${history}">
	<tr>
		<td><fmt:formatDate value="${row.interviewDate}" pattern="yyyy-MM-dd"/></td>
		<td><c:out value="${row.reasonName}"/></td>
		<td><c:out value="${row.workName}"/></td>
		<td class="memo"><c:out value="${row.memo}"/></td>
		<td><c:out value="${row.createdBy}"/></td>
	</tr>
	</c:forEach>
</table>
</c:otherwise>
</c:choose>
<%@ include file="../common/footer.jsp"%>
