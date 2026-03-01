package com.saurabh.spring.springcoreadvanced.propertyplaceholder;

public class MyDAO {

	private String dbServer;
	private String dbUrl;

	public MyDAO(String dbServer, String dbUrl) {
		super();
		this.dbServer = dbServer;
		this.dbUrl = dbUrl;
	}

	public String getDbServer() {
		return dbServer;
	}

	public void setDbServer(String dbServer) {
		this.dbServer = dbServer;
	}

	public String getDbUrl() {
		return dbUrl;
	}

	public void setDbUrl(String dbUrl) {
		this.dbUrl = dbUrl;
	}

	@Override
	public String toString() {
		return "MyDAO [dbServer=" + dbServer + ", dbUrl=" + dbUrl + "]";
	}

}
