package com.saurabh.jdbc.batch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BatchDAO {
	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection("jdbc:mysql://@localhost:3306/mydb", "root", "password");
				Statement statement = connection.createStatement();
				) {
			statement.addBatch("INSERT INTO ACCOUNT VALUES (5, 'Arlert', 'Armin', 1000);");
			statement.addBatch("INSERT INTO ACCOUNT VALUES (6, 'Smith', 'Erwin', 1000);");
			int[] result = statement.executeBatch();
			for (int i = 0; i < result.length; i++) {
				System.out.println(result[i]);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
