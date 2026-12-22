<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title><c:out value="${title}"/> | 健康管理システム</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div id="header">
	<span class="system-name">健康管理システム</span>
	<c:if test="${not empty sessionScope.loginUser}">
	<ul class="nav">
		<li><a href="${pageContext.request.contextPath}/menu">メニュー</a></li>
		<li><a href="${pageContext.request.contextPath}/employee/list">従業員</a></li>
		<li><a href="${pageContext.request.contextPath}/checkup/list">健康診断</a></li>
		<c:if test="${sessionScope.loginUser.roleKbn == '2'}">
		<li><a href="${pageContext.request.contextPath}/interview/list">産業医面談</a></li>
		</c:if>
	</ul>
	<form class="logout" method="post" action="${pageContext.request.contextPath}/logout">
		<input type="hidden" name="token" value="${sessionScope.token}">
		<c:out value="${sessionScope.loginUser.userName}"/>
		<input type="submit" value="ログアウト">
	</form>
	</c:if>
</div>
<div id="content">
<h1><c:out value="${title}"/></h1>
<c:if test="${not empty sessionScope.message}">
<p class="message"><c:out value="${sessionScope.message}"/></p>
<c:remove var="message" scope="session"/>
</c:if>
<c:if test="${not empty errors}">
<ul class="errors">
	<c:forEach var="error" items="${errors}">
	<li><c:out value="${error}"/></li>
	</c:forEach>
</ul>
</c:if>
