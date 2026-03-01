<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

<title>Registration Page</title>

<script src="https://code.jquery.com/jquery-3.4.1.min.js"></script>
<script> 
	$(document).ready(function(){
		var idX = $("#id").val();
		console.log("jQuery is loaded and ready.", idX);
		$("#id").change(function(){
/* 		$("#id").on('blur', function(){ */
			$.ajax({
				url:'/validateEmail',
				method:'POST',
				data:{ id: idX },
				success:function(responseText) {
					$("#errorMsg").text(responseText);
					if(responseText!=""){
						$("#id").focus();
					}
				}
			});
		});
	});

</script>

</head>
<body>
<h1>User Registration Page</h1>
<form action="registerUser" method="post">
	<pre>
Id: <input type="text" name="id" id="id"><span id="errorMsg" style="color: red;"></span>
<br/>Name: <input type="text" name="name">
<br/>Email: <input type="text" name="email">
<br/><input type="submit" name="register" value="Register">
	</pre>
</form>
<br/> ${result}
</body>
</html>