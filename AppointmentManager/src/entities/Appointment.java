package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Logger;

import helpers.DBConnection;


public class Appointment {

	private int patientsID;
	private int doctorsID;
	private String date;



	public int getPatientsID() {
		return patientsID;
	}



	public void setPatientsID(int patientsID) {
		this.patientsID = patientsID;
	}



	public int getDoctorsID() {
		return doctorsID;
	}



	public void setDoctorsID(int doctorsID) {
		this.doctorsID = doctorsID;
	}



	public String getDate() {
		return date;
	}



	public void setDate(String date) {
		this.date = date;
	}



	@Override
	public String toString() {
		return "Appointment [patientsID=" + patientsID + ", doctorsID=" + doctorsID + ", date=" + date + "]";
	}



	public void insertAppointment (Integer doctors_id , Integer patients_id, String date){
		
		final Logger log = Logger.getLogger(Patient.class.getName());


		Connection conn = new DBConnection().getJNDIConnection();
		PreparedStatement statement;
		
		try {
			if(!date.equals("")){
			statement = conn.prepareStatement("insert into appointment (date, patients_id, doctors_id) values"
					+ "(?, ?, ?)");
			statement.setString(1, date);
			statement.setInt(2, patients_id);
			statement.setInt(3, doctors_id);
			statement.executeUpdate();
			}
			else{
				throw new NullPointerException();
			}
		} catch (SQLException | NullPointerException e) {
			log.severe("Something went wrong in adding the new patient ... ");
		}
		finally{
			if(conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					log.severe("Connection not closed! Possible memory leak !");
				}
			}
		}
		
	}
	
	public void deleteAppointment (Integer doctors_id , Integer patients_id, String date){
		
		final Logger log = Logger.getLogger(Patient.class.getName());


		Connection conn = new DBConnection().getJNDIConnection();
		PreparedStatement statement;
	
		try {
			if(!date.equals("")){
			statement = conn.prepareStatement("delete from appointment where date = ? and patients_id = ? and doctors_id = ?");
			statement.setString(1, date);
			statement.setInt(2, patients_id);
			statement.setInt(3, doctors_id);
			statement.executeUpdate();
			}
			else{
				throw new NullPointerException();
			}
		} catch (SQLException | NullPointerException e) {
			log.severe("Something went wrong in adding the new patient ... ");
		}
		finally{
			if(conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					log.severe("Connection not closed! Possible memory leak !");
				}
			}
		}
		
	}
}
