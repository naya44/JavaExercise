package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Logger;

import helpers.DBConnection;

public class Admin extends Users {


	public Admin() {
		super();
	}

	/**
	 * 
	 * @param doctor
	 */
	public void addDoctors (Doctor doctor){
		System.out.println("Doctor "+doctor.getName()+" has beed added to the system successfully.");
	}
	
	public Admin findByUsername (String username){
		
		final Logger log = Logger.getLogger(Admin.class.getName());
				
				
				Connection conn = new DBConnection().getJNDIConnection();
				ResultSet rs = null;
				
				 
					PreparedStatement statement;
					try {
						statement = conn.prepareStatement("select * from administrators where username = ?");
						statement.setString(1,username);
						rs = statement.executeQuery();
						if(rs.next()){
							Admin admin = new Admin();
							admin.setUsername(username);
							admin.setPassword(rs.getString("password"));
							admin.setName(rs.getString("name"));
							admin.setSurname(rs.getString("surname"));
							admin.setTel(rs.getString("tel"));
							return admin;
						}
						else{
							return null;
						}
					} catch (SQLException e) {
						log.severe("Something went wrong in finding the patient !");
					}
					
					return null;
			}
}
