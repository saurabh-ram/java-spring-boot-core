package com.saurabh.jdbc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AccountDAO {

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection("jdbc:mysql://@localhost:3306/mydb", "root", "password");
				Statement statement = connection.createStatement();
				ResultSet rs = statement.executeQuery("SELECT * FROM ACCOUNT;");
				) {
			System.out.println(connection);
//			int result = statement.executeUpdate("INSERT INTO ACCOUNT VALUES (1, 'Xoxo', 'Sunnyray', 100000);");
//			System.out.println(result + " row(s) got inserted");
//			int result = statement.executeUpdate("UPDATE ACCOUNT SET BAL = 1000000 WHERE ACCNO = 1;");
//			System.out.println(result + " row(s) got updated");
//			int result = statement.executeUpdate("DELETE FROM ACCOUNT WHERE ACCNO = 1;");
//			System.out.println(result + " row(s) got deleted");
			while (rs.next()) {
				System.out.println(rs.getString(2));
				System.out.println(rs.getString(3));
				System.out.println(rs.getInt(4));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
