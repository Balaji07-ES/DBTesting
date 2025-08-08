package reusablecomponents;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class BasePage {
	
	WebDriver driver;

	public BasePage(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(how = How.CSS, using = " .oxd-userdropdown-name")
	WebElement profile;
	
	@FindBy (xpath = "//span[text()='Admin']")
	WebElement admin;
	
	
	public String getFirstname() {
		waitElement(profile);
		String fullname = profile.getText();
		String[] array =fullname.split(" ");
		return array[0];
	}
	
	public String getLastname() {
		waitElement(profile);
		String fullname = profile.getText();
		String[] array =fullname.split(" ");
		return array[1];
	}
	
	public void waitElement(WebElement element) {		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	protected void adminClick() {
		admin.click();
	}
	public void closeElement(WebElement element) {		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

}
