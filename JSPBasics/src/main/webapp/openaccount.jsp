<%@ page import="java.sql.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%!
	Connection con;
	PreparedStatement ps;
	
	public void jspInit() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://@localhost:3306/mydb", "root", "password");
			ps = con.prepareStatement("INSERT INTO ACCOUNT VALUES(?, ?, ?, ?);");
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public void jspDestroy() {
		try {
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
%>

<%

	int accNo = Integer.parseInt(request.getParameter("accno"));
	String lastName = request.getParameter("lastname");
	String firstName = request.getParameter("firstname");
	int bal = Integer.parseInt(request.getParameter("bal"));
	
	ps.setInt(1, accNo);
	ps.setString(2, lastName);
	ps.setString(3, firstName);
	ps.setInt(4, bal);
	
	ps.executeUpdate();

%>

<%@ include file="openaccount.html" %>
