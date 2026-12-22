<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="title" value="${form['new'] ? '従業員の登録' : '従業員の変更'}"/>
<%@ include file="../common/header.jsp"%>
<form method="post" action="confirm">
	<input type="hidden" name="token" value="${sessionScope.token}">
	<input type="hidden" name="version" value="<c:out value="${form.version}"/>">
	<table class="input">
		<tr>
			<th>従業員番号</th>
			<td>
			<c:choose>
				<c:when test="${form['new']}"><input type="text" name="empNo" value="<c:out value="${form.empNo}"/>" maxlength="6"> 6桁の数字</c:when>
				<c:otherwise><c:out value="${form.empNo}"/><input type="hidden" name="empNo" value="<c:out value="${form.empNo}"/>"></c:otherwise>
			</c:choose>
			</td>
		</tr>
		<tr><th>氏名</th><td><input type="text" name="empName" value="<c:out value="${form.empName}"/>" maxlength="50"></td></tr>
		<tr><th>氏名カナ</th><td><input type="text" name="empKana" value="<c:out value="${form.empKana}"/>" maxlength="50"></td></tr>
		<tr>
			<th>性別</th>
			<td>
			<c:forEach var="code" items="${genders}">
				<label><input type="radio" name="genderKbn" value="<c:out value="${code.value}"/>"<c:if test="${code.value == form.genderKbn}"> checked</c:if>> <c:out value="${code.name}"/></label>
			</c:forEach>
			</td>
		</tr>
		<tr><th>生年月日</th><td><input type="date" name="birthDate" value="<c:out value="${form.birthDate}"/>"></td></tr>
		<tr>
			<th>部署</th>
			<td>
			<select name="deptCd">
				<option value="">選択してください</option>
				<c:forEach var="code" items="${departments}">
				<option value="<c:out value="${code.value}"/>"<c:if test="${code.value == form.deptCd}"> selected</c:if>><c:out value="${code.name}"/></option>
				</c:forEach>
			</select>
			</td>
		</tr>
		<tr><th>入社日</th><td><input type="date" name="hireDate" value="<c:out value="${form.hireDate}"/>"></td></tr>
		<tr><th>退職日</th><td><input type="date" name="retireDate" value="<c:out value="${form.retireDate}"/>"> 在籍中は空にする</td></tr>
	</table>
	<p><input type="submit" value="確認"> <a href="list">一覧へ戻る</a></p>
</form>
<%@ include file="../common/footer.jsp"%>
