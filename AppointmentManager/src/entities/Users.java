package entities;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

import helpers.DBConnection;

public class Users {

	// declare variables as private in order not to be visible outside he class
	//We can access them through getter - setters

	private int id;
	private String username;
	private String password;
	private String name;
	private String surname;
	private String tel;
	private static int usersCounter;


	//default Constructor

	public Users(){
		super();
		new Appointment();
		usersCounter++;
	}


	//Getters - Setters

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	/**
	 * 
	 * @return
	 */
	public String getUsername() {
		return username;
	}



	/**
	 * 
	 * @param username
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * 
	 * @return
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * 
	 * @param password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * 
	 * @return
	 */
	public String getName() {
		return name;
	}

	/**
	 * 
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * 
	 * @return
	 */
	public String getSurname() {
		return surname;
	}

	/**
	 * 
	 * @param surname
	 */
	public void setSurname(String surname) {
		this.surname = surname;
	}

	/**
	 * 
	 * @return
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * 
	 * @param tel
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * 
	 * @return
	 */
	public static int getUsersCounter() {
		return usersCounter;
	}

	/**
	 * 
	 * @param usersCounter
	 */
	public static void setUsersCounter(int usersCounter) {
		Users.usersCounter = usersCounter;
	}


	// toString method for logging or  debugging purposes


	@Override
	public String toString() {
		return "Users{" +
				"username='" + username + '\'' +
				", password='" + password + '\'' +
				", name='" + name + '\'' +
				", surname='" + surname + '\'' +
				", tel='" + tel + '\'' +
				'}';
	}

	//methods for login and logout


	/**
	 * @param username
	 * @param password
	 */
	public Integer userLogin (String username, String password){
		
		final Logger log = Logger.getLogger(Users.class.getName());
		
		
		Connection conn = new DBConnection().getJNDIConnection();
		ResultSet rs = null;
		
		try { 
			PreparedStatement statement = conn.prepareStatement("select * from patients where username = ?");
			statement.setString(1,username);
			
			rs = statement.executeQuery();
			
			if(rs.next() && rs.getString("password").equals(password)){
			return 1;
			}
			else{
				 statement = conn.prepareStatement("select * from doctors where username = ?");
				statement.setString(1,username);
				
				 rs = statement.executeQuery();
				
				if(rs.next() && rs.getString("password").equals(password)){
				return 2;
				}
				else{
					statement = conn.prepareStatement("select * from administrators where username = ?");
					statement.setString(1,username);
					
					 rs = statement.executeQuery();
					
					if(rs.next() && rs.getString("password").equals(password)){
					return 3;
				}
			}
			}
			
		} catch (SQLException e) {
			log.severe("SQL Problem occured in Login method !!");
		}
		finally{
			if(rs!=null){
				try {
					rs.close();
				} catch (SQLException e) {
					
				}
			}
			if(conn!=null){
				try {
					conn.close();
				} catch (SQLException e) {

				}
			}
		}
		
		return 0 ;
//		System.out.println("User "+username+ "has just signed in !!");
	}

	/**
	 * 
	 * @param username
	 */
	public void userLogout (String username){
		System.out.println("User "+username+" has just signed out !!");
	}
}
