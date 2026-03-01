package com.saurabh.cnp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.saurabh.cnp.model.Product;
import com.saurabh.cnp.util.ConnectionUtil;

public class ProductDAO {

	public void save(Product product) {
		Connection connection = ConnectionUtil.getConnection();
		try {
			PreparedStatement ps = connection.prepareStatement("INSERT INTO PRODUCT(name, description, price) VALUES (?, ?, ?);");
			ps.setString(1, product.getName());
			ps.setString(2, product.getDescription());
			ps.setBigDecimal(3, product.getPrice());
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
