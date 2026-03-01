package com.saurabh.jdbc.metadata;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class MetadataDAO {
	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection("jdbc:mysql://@localhost:3306/mydb", "root", "password");
				Statement statement = connection.createStatement();
				) {
			ResultSet rs = statement.executeQuery("SELECT * FROM ACCOUNT;");
			ResultSetMetaData resultSetMetaData = rs.getMetaData();
			int columnCount = resultSetMetaData.getColumnCount();
			for (int i = 1; i <= columnCount; i++) {
//				System.out.println(resultSetMetaData.getCatalogName(i));
//				System.out.println(resultSetMetaData.getColumnClassName(i));
//				System.out.println(resultSetMetaData.getColumnDisplaySize(i));
//				System.out.println(resultSetMetaData.getColumnLabel(i));
				System.out.println(resultSetMetaData.getColumnName(i));
//				System.out.println(resultSetMetaData.getColumnType(i));
				System.out.println(resultSetMetaData.getColumnTypeName(i));
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}