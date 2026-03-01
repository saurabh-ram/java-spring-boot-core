package com.saurabh.spring.springjdbc.passenger.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.saurabh.spring.springjdbc.passenger.dao.PassengerDao;
import com.saurabh.spring.springjdbc.passenger.dao.rowmapper.PassengerRowMapper;
import com.saurabh.spring.springjdbc.passenger.dto.Passenger;

@Component("passengerDaoBean")
public class PassengerDaoImpl implements PassengerDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public int create(Passenger passenger) {
		String sql = "INSERT INTO PASSENGER VALUES(?,?,?);";
		int result = jdbcTemplate.update(sql, passenger.getId(), passenger.getFirstName(), passenger.getLastName());
		return result;
	}

	@Override
	public int update(Passenger passenger) {
		String sql = "UPDATE PASSENGER SET FIRSTNAME = ?, LASTNAME = ? WHERE ID = ?;";
		int result = jdbcTemplate.update(sql, passenger.getFirstName(), passenger.getLastName(), passenger.getId());
		return result;
	}

	@Override
	public int delete(int id) {
		String sql = "DELETE FROM PASSENGER WHERE ID = ?;";
		int result = jdbcTemplate.update(sql, id);
		return result;
	}

	@Override
	public Passenger read(int id) {
		String sql = "SELECT * FROM PASSENGER WHERE ID = ?;";
		PassengerRowMapper rowMapper = new PassengerRowMapper();
		Passenger passenger = jdbcTemplate.queryForObject(sql, rowMapper, id);
		return passenger;
	}

	@Override
	public List<Passenger> read() {
		String sql = "SELECT * FROM PASSENGER;";
		PassengerRowMapper rowMapper = new PassengerRowMapper();
		List<Passenger> result = jdbcTemplate.query(sql, rowMapper);
		return result;
	}

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

}
