<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Display Users</title>
</head>
<body>

<table border="black" bordercolor="black" width="500">
<thead>
<tr>
<th>User ID</th>
<th>User Name</th>
<th>Email</th>
</tr>
</thead>
<tbody>
<c:forEach items="${users}" var="user">
<tr align="center">
<td>${user.id}</td>
<td>${user.name}</td>
<td>${user.email}</td>
</tr>
</tbody>
</c:forEach>
</table>

</body>
</html>