package com.nt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.conn.ConnectionFactory;

public class DoctorDAO {

	public int registerDoctor(String name, String email, String password, String specialization)
	{
		Connection con = ConnectionFactory.getCon();
		try {
			PreparedStatement ps = con.prepareStatement("insert into doctors values(?,?,?,?)");
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, password);
			ps.setString(4, specialization);
			
			int r  = ps.executeUpdate();
			return r;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
		
		
	}
}
