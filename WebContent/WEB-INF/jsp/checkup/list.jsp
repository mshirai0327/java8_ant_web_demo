<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<c:set var="title" value="健診結果一覧"/>
<%@ include file="../common/header.jsp"%>
<form method="get" action="list" class="search">
	<label>年度
	<select name="fiscalYear">
		<c:forEach var="i" begin="0" end="4">
		<option value="${currentFiscalYear - i}"<c:if test="${currentFiscalYear - i == fiscalYear}"> selected</c:if>>${currentFiscalYear - i}年度</option>
		</c:forEach>
	</select></label>
	<label>部署
	<select name="deptCd">
		<option value="">すべて</option>
		<c:forEach var="code" items="${departments}">
		<option value="<c:out value="${code.value}"/>"<c:if test="${code.value == deptCd}"> selected</c:if>><c:out value="${code.name}"/></option>
		</c:forEach>
	</select></label>
	<label>判定
	<select name="judgeKbn">
		<option value="">すべて</option>
		<c:forEach var="code" items="${judges}">
		<option value="<c:out value="${code.value}"/>"<c:if test="${code.value == judgeKbn}"> selected</c:if>><c:out value="${code.value}"/>: <c:out value="${code.name}"/></option>
		</c:forEach>
		<option value="-"<c:if test="${judgeKbn == '-'}"> selected</c:if>>未受診</option>
	</select></label>
	<input type="submit" value="検索">
	<input type="submit" value="CSV 出力" formaction="csv">
</form>
<c:choose>
<c:when test="${empty rows}"><p>該当する従業員はいません。</p></c:when>
<c:otherwise>
<p>${rows.size()}件</p>
<table class="list">
	<tr><th>従業員番号</th><th>氏名</th><th>部署</th><th>受診日</th><th>判定</th><th></th></tr>
	<c:forEach var="row" items="${rows}">
	<c:url var="inputUrl" value="/checkup/input"><c:param name="empNo" value="${row.empNo}"/><c:param name="fiscalYear" value="${fiscalYear}"/></c:url>
	<tr>
		<td><c:out value="${row.empNo}"/></td>
		<td><c:out value="${row.empName}"/></td>
		<td><c:out value="${row.deptName}"/></td>
		<c:choose>
			<c:when test="${empty row.judgeKbn}"><td></td><td>未受診</td><td><a href="${inputUrl}">登録</a></td></c:when>
			<c:otherwise>
			<td><fmt:formatDate value="${row.checkupDate}" pattern="yyyy-MM-dd"/></td>
			<td class="judge-${row.judgeKbn}"><c:out value="${row.judgeKbn}"/>: <c:out value="${row.judgeName}"/></td>
			<td><a href="${inputUrl}">変更</a></td>
			</c:otherwise>
		</c:choose>
	</tr>
	</c:forEach>
</table>
</c:otherwise>
</c:choose>
<%@ include file="../common/footer.jsp"%>
