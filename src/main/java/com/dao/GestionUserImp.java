package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GestionUserImp implements IGestionUser{
	
	Connection connection = ConnexionBD.getConnection();

	@Override
	public String verification(User u) {
		String username="";
		PreparedStatement ps;
		try {
			ps = connection.prepareStatement("select * from user where login=? and password=?");
			ps.setString(1, u.getLogin());
			ps.setString(2, u.getPassword());
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				username=rs.getString("username");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return username;
	}

	@Override
	public void registration(User u) {
		PreparedStatement ps;
		try {
			ps = connection.prepareStatement("insert into user(username,login,password) values(?,?,?)");
			ps.setString(1, u.getUsername());
			ps.setString(2, u.getLogin());
			ps.setString(3, u.getPassword());
			ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		
	}

}
