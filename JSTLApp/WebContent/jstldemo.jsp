<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jstl/core_rt"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Core Out Demo</title>
</head>
<body>
<core:out value="${10+7}"></core:out>
<core:set var="testScore" value="${80}" scope="session"></core:set>
<core:out value="${testScore}"></core:out>
<core:if test="${testScore >= 80}">
	<p>Your score is Awesome: <core:out value="${testScore}"></core:out></p>
</core:if>
<core:choose>
<core:when test="${testScore >= 80}">
	A Grade
</core:when>
<core:when test="${testScore >= 60 && testScore <80}">
	B Grade
</core:when>
<core:otherwise>
	C Grade
</core:otherwise>
</core:choose>
<core:forEach var="i" begin="1" end="3">
	<core:out value="${i}"></core:out>
</core:forEach>

<%
	List<String> scouts = new ArrayList<>();
	scouts.add("Eren");
	scouts.add("Mikasa");
	scouts.add("Armin");
	scouts.add("Erwin");
	scouts.add("Levi");
	request.setAttribute("scouts", scouts);
%>
<core:forEach var="scout" items="${scouts}">
	<core:out value="${scout}"></core:out>
</core:forEach>


<core:remove var="testScore"/>
After Removal the value is:<core:out value="${testScore}"></core:out>

<core:set var="accountBalance" value="123.456"></core:set>
<fmt:parseNumber var="i" type="number" value="${accountBalance}"></fmt:parseNumber>
<p>Amount is: <core:out value="${i}"></core:out></p>

<core:set var="accountBalance" value="7777.4567"></core:set>
<p>Formated Number 1: <fmt:formatNumber type="currency" value="${accountBalance}"></fmt:formatNumber></p>
<p>Formated Number 2: <fmt:formatNumber type="number" maxFractionDigits="2" value="${accountBalance}"></fmt:formatNumber></p>
<p>Formated Number 3: <fmt:formatNumber type="number" maxIntegerDigits="2" value="${accountBalance}"></fmt:formatNumber></p>
<p>Formated Number 4: <fmt:formatNumber type="percent" value="${accountBalance}"></fmt:formatNumber></p>
<p>Formated Number 5: <fmt:formatNumber type="number" pattern="####.##$" value="${accountBalance}"></fmt:formatNumber></p>

<core:set var="myDate" value="01-01-2024"></core:set>
<fmt:parseDate var="parsedDate" value="${myDate}" pattern="dd-mm-yyyy"/>
<p>Parsed Date: <core:out value=""></core:out></p>

</body>
</html>