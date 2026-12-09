package com.ashokit.connection;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionFactory {
	private static HikariDataSource ds = null;

	// Builds the pool once, reading db.properties from the classpath (src/main/resources)
	private static synchronized HikariDataSource getDataSource() throws Exception {
		if (ds == null) {
			Properties p = new Properties();
			try (InputStream is = ConnectionFactory.class.getClassLoader().getResourceAsStream("db.properties")) {
				if (is == null) {
					throw new IllegalStateException("db.properties not found on the classpath");
				}
				p.load(is);
			}

			HikariConfig hk = new HikariConfig();
			hk.setJdbcUrl(p.getProperty("db.url"));
			hk.setUsername(p.getProperty("db.username"));
			hk.setPassword(p.getProperty("db.password"));
			hk.setDriverClassName(p.getProperty("db.driver"));

			ds = new HikariDataSource(hk);
		}
		return ds;
	}

	public static Connection getConnection() throws SQLException {
		try {
			return getDataSource().getConnection();
		} catch (SQLException e) {
			throw e;
		} catch (Exception e) {
			throw new SQLException("Unable to initialise the connection pool", e);
		}
	}
}
