package com.saurabh.jsp.customtags;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

public class ResultHandler extends TagSupport {

	private static final long serialVersionUID = 1L;
	
	Connection connection;
	PreparedStatement ps;
	
	public ResultHandler() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection("jdbc:mysql://@localhost:3306/mydb", "root", "test");
			connection.prepareStatement("SELECT * FROM USER WHERE email=?;");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public int doStartTag() throws JspException {
		
		ServletRequest request = pageContext.getRequest();
		String email = request.getParameter("email");
		try {
			ps.setString(1, email);
			ResultSet resultSet = ps.executeQuery();
			JspWriter out = null;
			if (resultSet.next()) {
				out = pageContext.getOut();
				out.print("User Details are:<br/>First Name: ");
				out.print(resultSet.getString(1));
				out.print("<br/>Last Name: ");
				out.print(resultSet.getString(2));
			} else {
				out = pageContext.getOut();
				out.print("Invalid email entered");
			}
		} catch (SQLException | IOException e) {
			e.printStackTrace();
		}
		return SKIP_BODY;
	}
	
	@Override
	public void release() {
		try {
			ps.close();
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
