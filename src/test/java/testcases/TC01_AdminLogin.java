package testcases;

import java.sql.SQLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import testcomponents.BaseTest;


public class TC01_AdminLogin extends BaseTest{    
	
	@Test
	public void adminLoginTest() throws SQLException {
		String username = dbconn.getAdminUsername();
		String password=  dbconn.getAdminPassword();
		String firstName = dbconn.getAdminFirstname(username);
		String lastName = dbconn.getAdminLastname(username);
		homepage.enterUserName(username);
		homepage.enterPassword(password);
		homepage.loginClick();
		Assert.assertEquals(firstName,homepage.getFirstname());
		Assert.assertEquals(lastName,homepage.getLastname());		
	}
}
