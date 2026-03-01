<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Hey</title>
</head>
<body>
<h1>Hey From Spring MVC!!</h1>

<%

	Integer id = (Integer) request.getAttribute("id");
	String name = (String) request.getAttribute("name");
	Integer sal = (Integer) request.getAttribute("salary");

	out.println("ID: " + id);
	out.println("Name: " + name);
	out.println("Salary: " + sal);

%>

<br/>

ID: <b>${id}</b><br/>
Name: <b>${name}</b><br/>
Salary: <b>${salary}</b>

</body>
</html>