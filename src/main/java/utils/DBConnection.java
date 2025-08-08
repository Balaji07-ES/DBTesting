package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import java.util.List;


public class DBConnection {
		
	List<String> adminUser = new ArrayList<String>();
	List<String> adminPassword = new ArrayList<String>();
	List<String> adminFirstName = new ArrayList<String>();
	List<String> adminLastName = new ArrayList<String>();
	List<String> disabledAdmin = new ArrayList<String>();
	List<String> disabledAdminPass = new ArrayList<String>();
	 
	public  Statement db() throws SQLException {
		String dbURL = "jdbc:mysql://localhost:3306/orangedb";
		Connection connect = DriverManager.getConnection(dbURL, "root", "Bala@20507");
		 Statement s =  connect.createStatement();		 
		 return s;
	}
    
	
	private List<String> setAdminUser() throws SQLException  {		
		ResultSet result = db().executeQuery("select *from admindetails");	
		
		 while(result.next())
		 {
			 adminUser.add(result.getString("name"));
		 }		 
		 return adminUser;
	}	 
	
	private List<String> setAdminPass() throws SQLException  {		
		ResultSet result = db().executeQuery("select *from admindetails");	
		 while(result.next())
		 {
			 adminPassword.add(result.getString("password"));
		 }		 
		 return adminPassword;
	}
	
	private String setAdminFirstName(String user) throws SQLException  {		
		ResultSet result = db().executeQuery("select firstname from admindetails where name = '"+user+"'");
		String firstName = null;
		 while(result.next())
		 {
			firstName= result.getString("firstname");
		 }		 
		 return firstName;
	}
	
	private String setAdminLastName(String user) throws SQLException  {		
		ResultSet result = db().executeQuery("select lastname from admindetails where name = '"+user+"'");
		String lastName = null;
		 while(result.next())
		 {
			lastName= result.getString("lastname");
		 }		 
		 return lastName;
	}	
	
	private String setAdminStatus(String user) throws SQLException  {		
		ResultSet result = db().executeQuery("select status from admindetails where name = '"+user+"'");
		String status = null;
		 while(result.next())
		 {
			status= result.getString("status");
		 }		 
		 return status;
	}
	 
	private List<String> setDisabledAdmin() throws SQLException {
		ResultSet result = db().executeQuery("select * from admindetails where status = 'disabled'");
		 while(result.next())
		 {
			 disabledAdmin.add(result.getString("name"));
		 }		 		
		
		return disabledAdmin;
		
	}
	
	private List<String> setDisabledAdminPass() throws SQLException {
		ResultSet result = db().executeQuery("select * from admindetails where status = 'disabled'");
		 while(result.next())
		 {
			 disabledAdminPass.add(result.getString("password"));
		 }		 		
		
		return disabledAdminPass;
		
	}
	
	public String  getAdminUsername() throws SQLException {
		return setAdminUser().get(0);		
	}
	
	public String  getAdminPassword() throws SQLException {		
		return setAdminPass().get(0);
	}
	
	public String  getAdminFirstname(String user) throws SQLException {		
		return setAdminFirstName(user);
	}
	
	public String  getAdminLastname(String user) throws SQLException {		
		return setAdminLastName(user);
	}
	
	public String  getNewAdminUsername(String user) throws SQLException {	
		
		return setAdminUser().stream().filter(n->n.equals(user)).findFirst().orElse(null);
	}
	
	public String  getNewAdminPassword(String pass) throws SQLException {
		return setAdminPass().stream().filter(n->n.equals(pass)).findFirst().orElse(null);
	}
	
	public String getAdminStatus(String user) throws SQLException {
		return setAdminStatus(user);
	}
	
	public String getDisabledAdmin(String user) throws SQLException {
		return setDisabledAdmin().stream().filter(n->n.equals(user)).findFirst().orElse(null);
	}
	
	public String getDisabledAdminPas() throws SQLException {
		return setDisabledAdminPass().get(0);
	}
	
	
	
	
}
