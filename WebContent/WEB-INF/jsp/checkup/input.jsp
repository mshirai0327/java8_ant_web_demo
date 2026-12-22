<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="title" value="${form['new'] ? '健診結果の登録' : '健診結果の変更'}"/>
<%@ include file="../common/header.jsp"%>
<form method="post" action="confirm">
	<input type="hidden" name="token" value="${sessionScope.token}">
	<input type="hidden" name="empNo" value="<c:out value="${form.empNo}"/>">
	<input type="hidden" name="fiscalYear" value="<c:out value="${form.fiscalYear}"/>">
	<input type="hidden" name="version" value="<c:out value="${form.version}"/>">
	<table class="input">
		<tr><th>従業員</th><td><c:out value="${form.empNo}"/> <c:out value="${form.empName}"/></td></tr>
		<tr><th>年度</th><td><c:out value="${form.fiscalYear}"/>年度</td></tr>
		<tr><th>受診日</th><td><input type="date" name="checkupDate" value="<c:out value="${form.checkupDate}"/>"></td></tr>
		<tr><th>身長</th><td><input type="text" class="number" name="height" value="<c:out value="${form.height}"/>"> cm</td></tr>
		<tr><th>体重</th><td><input type="text" class="number" name="weight" value="<c:out value="${form.weight}"/>"> kg</td></tr>
		<tr><th>血圧（上）</th><td><input type="text" class="number" name="bpHigh" value="<c:out value="${form.bpHigh}"/>"> mmHg</td></tr>
		<tr><th>血圧（下）</th><td><input type="text" class="number" name="bpLow" value="<c:out value="${form.bpLow}"/>"> mmHg</td></tr>
		<tr><th>HbA1c</th><td><input type="text" class="number" name="hba1c" value="<c:out value="${form.hba1c}"/>"> %</td></tr>
		<tr><th>LDL コレステロール</th><td><input type="text" class="number" name="ldl" value="<c:out value="${form.ldl}"/>"> mg/dL</td></tr>
	</table>
	<p><input type="submit" value="確認"> <a href="list?fiscalYear=<c:out value="${form.fiscalYear}"/>">一覧へ戻る</a></p>
</form>
<%@ include file="../common/footer.jsp"%>
