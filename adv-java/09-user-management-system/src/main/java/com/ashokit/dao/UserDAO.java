package com.ashokit.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import com.ashokit.connection.ConnectionFactory;
import com.ashokit.model.User;

public class UserDAO {
		public boolean registerUser(User user) throws Exception{
			 String SQL = "Insert into users(name,email,phone,gender,password)"+"values(?,?,?,?,?)";
			 
			 try(Connection con=ConnectionFactory.getConnection();
			     PreparedStatement ps = con.prepareStatement(SQL)){
				 
				 ps.setString(1, user.getName());
				 ps.setString(2, user.getEmail());
				 ps.setString(3, user.getPhone());
				 ps.setString(4, user.getGender());
				 // Store only the BCrypt hash, never the plain-text password
				 ps.setString(5, BCrypt.hashpw(user.getPassword(), BCrypt.gensalt()));
				 int result = ps.executeUpdate();
				
				 return result>0;
			 }
		}
			 
			 public boolean loginUser(User user) throws Exception {
				String SQL = "Select id, name, password from users where email=?";

				try(Connection con = ConnectionFactory.getConnection();
					PreparedStatement ps = con.prepareStatement(SQL)){
					ps.setString(1,user.getEmail());
						try(ResultSet rs = ps.executeQuery()){

							if(rs.next()) {
								String storedHash = rs.getString("password");
								// checkpw throws if the stored value is not a BCrypt hash (e.g. old plain-text rows)
								boolean matches;
								try {
									matches = storedHash != null && BCrypt.checkpw(user.getPassword(), storedHash);
								} catch (IllegalArgumentException e) {
									matches = false;
								}
								if(matches) {
									user.setId(rs.getInt("id"));
									user.setName(rs.getString("name"));
									return true;
								}
							}
							return false;
						}
					
				
				}
			}
			 
			 
		public List<User> displayUsers() throws Exception{
			
			List<User> us = new ArrayList<>();
			String SQL = "select * from users";
			try(Connection con = ConnectionFactory.getConnection();
				PreparedStatement pt = con.prepareStatement(SQL);
				ResultSet rs = pt.executeQuery()){
				
				
				while(rs.next()) {
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				String password = rs.getString(6);
				String phone = rs.getString(4);
				String gender = rs.getString(5);
				User u = new User();
				
				u.setId(id);
				u.setName(name);
				u.setEmail(email);
				u.setPassword(password);
				u.setPhone(phone);
				u.setGender(gender);
				
				us.add(u);
			
				}
				return us;
			}	
			 		
		}
}
