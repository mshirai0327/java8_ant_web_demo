<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<c:set var="title" value="面談の対象者"/>
<%@ include file="../common/header.jsp"%>
<p>${fiscalYear}年度の健診で D 判定の従業員です。</p>
<c:choose>
<c:when test="${empty targets}"><p>対象者はいません。</p></c:when>
<c:otherwise>
<table class="list">
	<tr><th>従業員番号</th><th>氏名</th><th>部署</th><th>受診日</th><th>最後の面談日</th></tr>
	<c:forEach var="row" items="${targets}">
	<tr>
		<td><a href="register?empNo=<c:out value="${row.empNo}"/>"><c:out value="${row.empNo}"/></a></td>
		<td><c:out value="${row.empName}"/></td>
		<td><c:out value="${row.deptName}"/></td>
		<td><fmt:formatDate value="${row.checkupDate}" pattern="yyyy-MM-dd"/></td>
		<td><fmt:formatDate value="${row.lastInterviewDate}" pattern="yyyy-MM-dd"/></td>
	</tr>
	</c:forEach>
</table>
</c:otherwise>
</c:choose>
<form method="get" action="register" class="search">
	<label>対象者以外の従業員番号 <input type="text" name="empNo" maxlength="6"></label>
	<input type="submit" value="開く">
</form>
<%@ include file="../common/footer.jsp"%>
