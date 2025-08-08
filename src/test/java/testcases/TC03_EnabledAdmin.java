package testcases;

import java.sql.SQLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import testcomponents.BaseTest;

public class TC03_EnabledAdmin extends BaseTest{
	
	@Test
	public void disabledAdminTest() throws SQLException {
		String user = dbconn.getDisabledAdmin(disabledUser);		
		homepage.enterUserName(disabledUser);
		homepage.enterPassword(disabledPass);
		homepage.loginClick();
		Assert.assertTrue(homepage.disabledError());
		Assert.assertEquals(disabledUser, user);		
	}

}
