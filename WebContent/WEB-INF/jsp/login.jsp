<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="title" value="ログイン"/>
<%@ include file="common/header.jsp"%>
<c:if test="${not empty error}">
<ul class="errors"><li><c:out value="${error}"/></li></ul>
</c:if>
<form method="post" action="${pageContext.request.contextPath}/login">
	<input type="hidden" name="token" value="${sessionScope.token}">
	<table class="input">
		<tr><th><label for="userId">ユーザーID</label></th><td><input type="text" id="userId" name="userId" maxlength="20" autofocus></td></tr>
		<tr><th><label for="password">パスワード</label></th><td><input type="password" id="password" name="password"></td></tr>
	</table>
	<p><input type="submit" value="ログイン"></p>
</form>
<%@ include file="common/footer.jsp"%>
