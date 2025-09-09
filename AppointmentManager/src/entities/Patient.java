package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import helpers.DBConnection;


public class Patient extends Users {

	private final String amka;

	//Constructors

	/**
	 * 
	 * @param amka
	 */
	public Patient (String amka){
		super();
		this.amka = amka;
	}


	// Getter -- No Setter as we have declared amka as final ,
	// in order to be setted up only once

	/**
	 * 
	 * @return
	 */
	public String getAmka() {
		return amka;
	}

	@Override
	public String toString() {
		return "Patient{" +
				"amka='" + amka + '\'' +
				'}';
	}

	/**
	 * 
	 * @param patient
	 */
	public void registerPatient (String username, String password, String confirm, String name, String surname, String tel, String amka) {
		
		final Logger log = Logger.getLogger(Patient.class.getName());


		Connection conn = new DBConnection().getJNDIConnection();
		PreparedStatement statement;
		
		try {
			if(!password.equals("") && !confirm.equals("") && password.equals(confirm)){
			statement = conn.prepareStatement("insert into patients (username, password, name, surname, tel, amka) values"
					+ "(?, ?, ?, ?, ?, ?)");
			statement.setString(1, username);
			statement.setString(2, password);
			statement.setString(3, name);
			statement.setString(4, surname);
			statement.setString(5, tel);
			statement.setString(6, amka);
			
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


	/**
	 * 
	 * @param name
	 * @param surname
	 * @param specialty
	 */
	public List<Doctor> randevuzPerDoctor(String name, String surname, String specialty){


		final Logger log = Logger.getLogger(Patient.class.getName());


		Connection conn = new DBConnection().getJNDIConnection();
		ResultSet rs = null;


		PreparedStatement statement;
		try {
			
			if(name.equals("") && surname.equals("") && !specialty.equals("")){
				statement = conn.prepareStatement("select * from doctors where specialty = ?");
				statement.setString(1,specialty);
			}
			else if(name.equals("") && !surname.equals("") && specialty.equals("")){
				statement = conn.prepareStatement("select * from doctors where surname = ?");
				statement.setString(1,surname);
			}
			else if(name.equals("") && !surname.equals("") && !specialty.equals("")){
				statement = conn.prepareStatement("select * from doctors where specialty = ? and surname = ?");
				statement.setString(1,specialty);
				statement.setString(2,surname);
			}
			else if(!name.equals("") && surname.equals("") && specialty.equals("")){
				statement = conn.prepareStatement("select * from doctors where name = ?");
				statement.setString(1,name);
			}
			else if(!name.equals("") && surname.equals("") && !specialty.equals("")){
				statement = conn.prepareStatement("select * from doctors where specialty = ? and name = ?");
				statement.setString(1,specialty);
				statement.setString(2,name);
			}
			else if(!name.equals("") && !surname.equals("") && specialty.equals("")){
				statement = conn.prepareStatement("select * from doctors where name = ? and surname = ?");
				statement.setString(1,name);
				statement.setString(2,surname);
			}
			else{
				statement = conn.prepareStatement("select * from doctors where specialty = ? and surname = ? and name = ?");
				statement.setString(1,specialty);
				statement.setString(2,surname);
				statement.setString(3, name);
			}

			rs = statement.executeQuery();
			List <Doctor> doctorList = new ArrayList <Doctor> ();

			while(rs.next()){
				Doctor doctor = new Doctor(rs.getString("specialty"));
				doctor.setName(rs.getString("name"));
				doctor.setSurname(rs.getString("surname"));
				doctor.setId(rs.getInt("id"));
				doctorList.add(doctor);
				
				return doctorList;
			}

		} catch (SQLException e) {
			log.severe("Something went wrong in finding a doctor with specialty !");
		}
		finally{
			if (conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					log.severe("Connection not closed! Possible memory leak !");
				}
			}
			if(rs!=null){
				try {
					rs.close();
				} catch (SQLException e) {
					log.severe("ResultSet not closed! Possible memory leak !");
				}
			}
		}

		return null;


	}


	/**
	 * 
	 * @param specialty
	 */
	//	public List <Doctor> randevuzPerSpecialty (String specialty){
	////		DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
	////		Date date = new Date();
	////		System.out.println("Available dates for Doctors in "+specialty+" are :"+dateFormat.format(date)); 
	//		
	//final Logger log = Logger.getLogger(Patient.class.getName());
	//		
	//		
	//		Connection conn = new DBConnection().getJNDIConnection();
	//		ResultSet rs = null;
	//		
	//		 
	//			PreparedStatement statement;
	//			try {
	//				statement = conn.prepareStatement("select * from doctors where specialty = ?");
	//				statement.setString(1,specialty);
	//				rs = statement.executeQuery();
	//				List <Doctor> doctorList = new ArrayList <Doctor> ();
	//				
	//				while(rs.next()){
	//					Doctor doctor = new Doctor(rs.getString("specialty"));
	//					doctor.setName(rs.getString("name"));
	//					doctor.setSurname(rs.getString("surname"));
	//					doctorList.add(doctor);
	//					return doctorList;
	//				}
	//
	//			} catch (SQLException e) {
	//				log.severe("Something went wrong in finding a doctor with specialty !");
	//			}
	//			
	//			return null;
	//		
	//		
	//	}


	/**
	 * 
	 * @param id
	 */
	public void randevuzInspection (Integer id){
		System.out.println("There were no appointments for user " +id); 

	}

	/**
	 * 
	 * @param id
	 * @param today
	 */
	public List<Appointment> randevuzhistory (Integer id){

		final Logger log = Logger.getLogger(Patient.class.getName());


		Connection conn = new DBConnection().getJNDIConnection();
		ResultSet rs = null;


		PreparedStatement statement;
		try {
			statement = conn.prepareStatement("select * from appointment where patients_id = ?");
			statement.setInt(1,id);
			rs = statement.executeQuery();
			List <Appointment> appointmentList = new ArrayList <Appointment> ();
			Appointment appointment = new Appointment();
			while(rs.next()){
				appointment.setPatientsID(rs.getInt("patients_id"));
				appointment.setDoctorsID(rs.getInt("doctors_id"));
				appointment.setDate(rs.getString("date"));
				appointmentList.add(appointment);
				
			}
			return appointmentList;
		} catch (SQLException e) {
			log.severe("Something went wrong in finding the appointment history !");
		}
		finally{
			if (conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					log.severe("Connection not closed! Possible memory leak !");
				}
			}
			if(rs!=null){
				try {
					rs.close();
				} catch (SQLException e) {
					log.severe("ResultSet not closed! Possible memory leak !");
				}
			}
		}

		return null;

	}




	public Patient findByUsername (String username){

		final Logger log = Logger.getLogger(Patient.class.getName());


		Connection conn = new DBConnection().getJNDIConnection();
		ResultSet rs = null;


		PreparedStatement statement;
		try {
			statement = conn.prepareStatement("select * from patients where username = ?");
			statement.setString(1,username);
			rs = statement.executeQuery();
			if(rs.next()){
				Patient patient = new Patient(rs.getString("amka"));
				patient.setId(rs.getInt("id"));
				patient.setUsername(username);
				patient.setPassword(rs.getString("password"));
				patient.setName(rs.getString("name"));
				patient.setSurname(rs.getString("surname"));
				patient.setTel(rs.getString("tel"));
				return patient;
			}
			else{
				return null;
			}
		} catch (SQLException e) {
			log.severe("Something went wrong in finding the patient !");
		}
		finally{
			if (conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					log.severe("Connection not closed! Possible memory leak !");
				}
			}
			if(rs!=null){
				try {
					rs.close();
				} catch (SQLException e) {
					log.severe("ResultSet not closed! Possible memory leak !");
				}
			}
		}

		return null;
	}

	public Patient findByID (Integer id){

		final Logger log = Logger.getLogger(Patient.class.getName());


		Connection conn = new DBConnection().getJNDIConnection();
		ResultSet rs = null;


		PreparedStatement statement;
		try {
			statement = conn.prepareStatement("select * from patients where id = ?");
			statement.setInt(1,id);
			rs = statement.executeQuery();
			if(rs.next()){
				Patient patient = new Patient(rs.getString("amka"));
				patient.setId(rs.getInt("id"));
				patient.setUsername(rs.getString("username"));
				patient.setPassword(rs.getString("password"));
				patient.setName(rs.getString("name"));
				patient.setSurname(rs.getString("surname"));
				patient.setTel(rs.getString("tel"));
				return patient;
			}
			else{
				return null;
			}
		} catch (SQLException e) {
			log.severe("Something went wrong in finding the doctor !");
		}
		finally{
			if (conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {
					log.severe("Connection not closed! Possible memory leak !");
				}
			}
			if(rs!=null){
				try {
					rs.close();
				} catch (SQLException e) {
					log.severe("ResultSet not closed! Possible memory leak !");
				}
			}
		}

		return null;
	}
	

	public void updatePersonalData (String id, String password, String confirm, String name, String surname, String tel){

		final Logger log = Logger.getLogger(Patient.class.getName());

		Connection conn = new DBConnection().getJNDIConnection();
		PreparedStatement statement;
		
		try {
			if(!password.equals("") && !confirm.equals("") && password.equals(confirm)){
				statement = conn.prepareStatement("update patients set password = ?, name = ?, surname = ?, tel = ? where id = ?");
				statement.setString(1,password);
				statement.setString(2,name);
				statement.setString(3,surname);
				statement.setString(4,tel);
				statement.setInt(5,Integer.parseInt(id));

				statement.executeUpdate();
			}
			else{
				statement = conn.prepareStatement("update patients set name = ?, surname = ?, tel = ? where id = ?");
				statement.setString(1,name);
				statement.setString(2,surname);
				statement.setString(3,tel);
				statement.setInt(4,Integer.parseInt(id));

				statement.executeUpdate();
			}


		} catch (SQLException e) {
			log.severe("Something went wrong in updating personal Data !");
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
