<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="title" value="エラー"/>
<%@ include file="header.jsp"%>
<c:set var="status" value="${requestScope['javax.servlet.error.status_code']}"/>
<p>
<c:choose>
	<c:when test="${status == 404}">ページまたはデータが見つかりません。</c:when>
	<c:when test="${status == 403}">この操作はできません。権限がないか、画面の有効期限が切れています。</c:when>
	<c:otherwise>システムエラーが発生しました。管理者に連絡してください。</c:otherwise>
</c:choose>
</p>
<p><a href="${pageContext.request.contextPath}/menu">メニューへ戻る</a></p>
<%@ include file="footer.jsp"%>
