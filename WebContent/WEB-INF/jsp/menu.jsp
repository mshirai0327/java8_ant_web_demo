<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="title" value="メニュー"/>
<%@ include file="common/header.jsp"%>
<table class="list">
	<tr><th>業務</th><th>内容</th></tr>
	<tr><td><a href="employee/list">従業員</a></td><td>従業員の検索・登録・変更</td></tr>
	<tr><td><a href="checkup/list">健康診断</a></td><td>健診結果の登録と判定、未受診者の確認、CSV 出力</td></tr>
	<c:if test="${sessionScope.loginUser.roleKbn == '2'}">
	<tr><td><a href="interview/list">産業医面談</a></td><td>面談の対象者の確認と、面談記録の登録（産業医のみ）</td></tr>
	</c:if>
</table>
<%@ include file="common/footer.jsp"%>
