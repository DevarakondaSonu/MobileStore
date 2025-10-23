package com.codegnan.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnections {
	
	static final String url = "jdbc:mysql://localhost:3306/jfs30";
	static final String user = "root";
	static final String pass = "root";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url,user,pass);
	} 
}