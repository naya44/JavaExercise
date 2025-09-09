package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.logging.Logger;

import helpers.DBConnection;


public class Doctor extends Users {

	private String specialty;

	/**
	 * 
	 * @param specialty
	 */
	public Doctor(String specialty) {
		super();
		this.specialty = specialty;
	}

	/**
	 * 
	 * @return
	 */
	public String getSpecialty() {
		return specialty;
	}

	/**
	 * 
	 * @param specialty
	 */
	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	@Override
	public String toString() {
		return "Doctor{" +
				"specialty='" + specialty + '\'' +
				'}';
	}

	/**
	 * 
	 * @param date
	 */
	public void freeAppointment (Date date){
		System.out.println("There is no appointment for date "+ date.toString());
	}


	/**
	 * 
	 * @param doctor
	 */
	public void getAllRandevuz (Doctor doctor){
		System.out.println("These are all the appointment for Doctor "+ doctor.getName());
	}
	
	
	public Doctor findByUsername (String username){
		
		final Logger log = Logger.getLogger(Doctor.class.getName());
				
				
				Connection conn = new DBConnection().getJNDIConnection();
				ResultSet rs = null;
				
				 
					PreparedStatement statement;
					try {
						statement = conn.prepareStatement("select * from doctors where username = ?");
						statement.setString(1,username);
						rs = statement.executeQuery();
						if(rs.next()){
							Doctor doctor = new Doctor(rs.getString("specialty"));
							doctor.setId(rs.getInt("id"));
							doctor.setUsername(username);
							doctor.setPassword(rs.getString("password"));
							doctor.setName(rs.getString("name"));
							doctor.setSurname(rs.getString("surname"));
							doctor.setTel(rs.getString("tel"));
							return doctor;
						}
						else{
							return null;
						}
					} catch (SQLException e) {
						log.severe("Something went wrong in finding the doctor !");
					}
					
					return null;
			}
	
public Doctor findByID (Integer id){
		
		final Logger log = Logger.getLogger(Doctor.class.getName());
				
				
				Connection conn = new DBConnection().getJNDIConnection();
				ResultSet rs = null;
				
				 
					PreparedStatement statement;
					try {
						statement = conn.prepareStatement("select * from doctors where id = ?");
						statement.setInt(1,id);
						rs = statement.executeQuery();
						if(rs.next()){
							Doctor doctor = new Doctor(rs.getString("specialty"));
							doctor.setId(rs.getInt("id"));
							doctor.setUsername(rs.getString("username"));
							doctor.setPassword(rs.getString("password"));
							doctor.setName(rs.getString("name"));
							doctor.setSurname(rs.getString("surname"));
							doctor.setTel(rs.getString("tel"));
							return doctor;
						}
						else{
							return null;
						}
					} catch (SQLException e) {
						log.severe("Something went wrong in finding the doctor !");
					}
					
					return null;
			}
}
