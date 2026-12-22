<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="title" value="従業員の確認"/>
<%@ include file="../common/header.jsp"%>
<p>この内容で保存します。よろしいですか？</p>
<table class="input">
	<tr><th>従業員番号</th><td><c:out value="${form.empNo}"/></td></tr>
	<tr><th>氏名</th><td><c:out value="${form.empName}"/></td></tr>
	<tr><th>氏名カナ</th><td><c:out value="${form.empKana}"/></td></tr>
	<tr><th>性別</th><td><c:out value="${genderName}"/></td></tr>
	<tr><th>生年月日</th><td><c:out value="${form.birthDate}"/></td></tr>
	<tr><th>部署</th><td><c:out value="${deptName}"/></td></tr>
	<tr><th>入社日</th><td><c:out value="${form.hireDate}"/></td></tr>
	<tr><th>退職日</th><td><c:out value="${form.retireDate}"/></td></tr>
</table>
<form method="post" action="complete">
	<input type="hidden" name="token" value="${sessionScope.token}">
	<p><input type="submit" value="保存"> <a href="input?back=1">入力に戻る</a></p>
</form>
<%@ include file="../common/footer.jsp"%>
