<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="title" value="健診結果の確認"/>
<%@ include file="../common/header.jsp"%>
<p>この内容で保存します。よろしいですか？</p>
<table class="input">
	<tr><th>従業員</th><td><c:out value="${form.empNo}"/> <c:out value="${form.empName}"/></td></tr>
	<tr><th>年度</th><td><c:out value="${form.fiscalYear}"/>年度</td></tr>
	<tr><th>受診日</th><td><c:out value="${form.checkupDate}"/></td></tr>
	<tr><th>身長</th><td><c:out value="${form.height}"/> cm</td></tr>
	<tr><th>体重</th><td><c:out value="${form.weight}"/> kg</td></tr>
	<tr><th>BMI</th><td><c:out value="${bmi}"/></td></tr>
	<tr><th>血圧</th><td><c:out value="${form.bpHigh}"/> / <c:out value="${form.bpLow}"/> mmHg</td></tr>
	<tr><th>HbA1c</th><td><c:out value="${form.hba1c}"/> %</td></tr>
	<tr><th>LDL コレステロール</th><td><c:out value="${form.ldl}"/> mg/dL</td></tr>
	<tr><th>判定</th><td class="judge-${judgeKbn}"><c:out value="${judgeKbn}"/>: <c:out value="${judgeName}"/></td></tr>
</table>
<form method="post" action="complete">
	<input type="hidden" name="token" value="${sessionScope.token}">
	<p><input type="submit" value="保存"> <a href="input?back=1">入力に戻る</a></p>
</form>
<%@ include file="../common/footer.jsp"%>
