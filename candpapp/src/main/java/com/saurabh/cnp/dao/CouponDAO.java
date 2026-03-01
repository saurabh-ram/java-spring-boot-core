package com.saurabh.cnp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.saurabh.cnp.model.Coupon;
import com.saurabh.cnp.util.ConnectionUtil;

public class CouponDAO {

	public void save(Coupon coupon) {
		try {
			Connection connection = ConnectionUtil.getConnection();
			PreparedStatement ps = connection.prepareStatement("INSERT INTO COUPON(code, discount, exp_date) VALUES (?, ?, ?);");
			ps.setString(1, coupon.getCode());
			ps.setBigDecimal(2, coupon.getDiscount());
			ps.setString(3, coupon.getExpDate());
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public Coupon findByCode(String code) {
		Coupon coupon = new Coupon();
		try {
			Connection connection = ConnectionUtil.getConnection();
			PreparedStatement ps = connection.prepareStatement("SELECT * FROM COUPON WHERE code = ?;");
			ps.setString(1, code);
			ResultSet resultSet = ps.executeQuery();
			while (resultSet.next()) {
				coupon.setId(resultSet.getInt(1));
				coupon.setCode(resultSet.getString(2));
				coupon.setDiscount(resultSet.getBigDecimal(3));
				coupon.setExpDate(resultSet.getString(4));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return coupon;
	}
}
