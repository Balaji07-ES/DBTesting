package testcomponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.OrangeHRMPage;
import utils.DBConnection;

public class BaseTest {
	protected WebDriver driver;
	protected String NewAdminUsername;
	protected String NewAdminpassword;
	String url;
	protected OrangeHRMPage homepage;
	protected String disabledUser;
	protected String disabledPass;
	public DBConnection dbconn = new DBConnection();
	WebDriver initialize() throws IOException{
		Properties properties = new Properties();
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+ "\\src\\main\\java\\resources\\GlobalData.properties");
		properties.load(file);
		String browser_name = properties.getProperty("browser");
		NewAdminUsername = properties.getProperty("username");
		NewAdminpassword = properties.getProperty("password");
		disabledUser=properties.getProperty("disableuser");
		disabledPass=properties.getProperty("disablepass");
		url = properties.getProperty("pageurl");
		if(browser_name.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();	
			WebDriverManager.chromedriver().setup();
		}
		
		else {
			
			driver = new FirefoxDriver();
			WebDriverManager.firefoxdriver().setup();
		}		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		return driver;		
		
	}
	
	@BeforeMethod
	public void pageLaunch() throws IOException {
		driver = initialize();
		homepage = new OrangeHRMPage(driver);
//		homepage.pageLoad(url);
		driver.get(url);
		
	}
	
	
	@AfterMethod
	public void pageClose() {
		driver.close();
	}
	
	protected void adminLogin() throws SQLException {
		String user = dbconn.getAdminUsername();
		String pass=  dbconn.getAdminPassword();
		homepage.enterUserName(user);
		homepage.enterPassword(pass);
		homepage.loginClick();
	}

}
