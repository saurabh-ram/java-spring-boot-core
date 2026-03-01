<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Create Coupon</title>
</head>
<body>
	<h1>Create Coupon</h1>
	<form action="coupons" method="post">
		<pre>
Coupon Code: <input type="text" name="couponCode" />
Discount: <input type="text" name="discount" />
Expiry Date: <input type="text" name="expiryDate" />
<input type="hidden" name="action" value="create" />
<input type="submit" value="Save" />
		</pre>
	</form>
</body>
</html>