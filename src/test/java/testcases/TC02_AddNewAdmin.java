package testcases;

import java.sql.SQLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.AddAdminPage;
import testcomponents.BaseTest;


public class TC02_AddNewAdmin extends BaseTest {
	
	@Test
    public void newAdminTest() throws SQLException, InterruptedException {
		adminLogin();		
		AddAdminPage newAdmin = new AddAdminPage(driver);		
	    newAdmin.adminClick();
	    newAdmin.addBtnClick();
	    newAdmin.userRoleClick();
	    newAdmin.admindropClick();
	    newAdmin.enterEmployeeName();
	    newAdmin.selectEmpName();
	    newAdmin.adminEnabledStatus();
	    newAdmin.enterUsername(NewAdminUsername);
	    newAdmin.enterPassword(NewAdminpassword);
	    newAdmin.enterConfirmPassword(NewAdminpassword);
	    newAdmin.submitClick();
	    Assert.assertTrue(newAdmin.toastVal());
	   
	    
	    // check the admin details in dashboard
	    newAdmin.filterTableWait();
	    newAdmin.enterUsername(NewAdminUsername);
	    newAdmin.searchClick();	    
	    Assert.assertEquals(newAdmin.getResultsUser(),dbconn.getNewAdminUsername(NewAdminUsername) );
        Assert.assertEquals(newAdmin.getResultsStatus().toLowerCase(), dbconn.getAdminStatus(NewAdminUsername).toLowerCase());	    
	    

	}
}
