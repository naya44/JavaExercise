package helpers;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Logger;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public final class DBConnection {

	 public Connection getJNDIConnection(){
		 final Logger log = Logger.getLogger(DBConnection.class.getName());
		 
		 
		    Connection result = null;
		    try {
		      Context initialContext = new InitialContext();
		      DataSource datasource = (DataSource)initialContext.lookup("java:comp/env/jdbc/mydb");
		      if (datasource != null) {
		        result = datasource.getConnection();
		        log.info("Connection acquired... Success!!!  ");
		      }
		      else {
		    	  log.severe("No Datasource found !!! ");
		      }
		    }
		    catch ( NamingException ex ) {
		    	log.severe("Naming Problem ... " + ex);
		    }
		    catch(SQLException ex){
		    	log.severe("SQL Problem ... " + ex);
		    }
		    return result;
		  }
	
}
