package com.ashokit.connection;

import java.sql.Connection;

public class ConnectionFactoryTest {
		public static void main(String[] args) {
			try (Connection con = ConnectionFactory.getConnection()) {
				System.out.println("Connection Established");
			}
			catch (Exception e) {
				System.out.println("Connection not established: " + e.getMessage());
				e.printStackTrace();
			}
		}
}
