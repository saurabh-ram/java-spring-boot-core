<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Create Product</title>
</head>
<body>
	<h1>Create Product</h1>
	<form action="products" method="post">
		<pre>
Name: <input type="text" name="name" />
Description: <input type="text" name="description" />
Price: <input type="text" name="price" />
Coupon Code: <input type="text" name="couponCode" />
<input type="submit" value="Save" />
		</pre>
	</form>
</body>
</html>