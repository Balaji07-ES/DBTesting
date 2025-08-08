package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusablecomponents.BasePage;

public class OrangeHRMPage extends BasePage {
  WebDriver driver;
  
  public OrangeHRMPage(WebDriver driver) {
	  super(driver);
	  this.driver=driver;	 
	  PageFactory.initElements(driver, this);
	}
  
  @FindBy(xpath = "//input[@name='username']")
  WebElement userInput;
  
  @FindBy(xpath = "//input[@name='password']")
  WebElement passInput;
  
  @FindBy(xpath = "//button[normalize-space()='Login']")
  WebElement loginBtn;
  
  @FindBy (css = ".oxd-alert.oxd-alert--error")
  WebElement disabledError;
  
  public void enterUserName(String username) {
	  userInput.sendKeys(username);
  }
  
  public void enterPassword(String password) {
	  passInput.sendKeys(password);
  }
  
  public void loginClick() {
	  loginBtn.click();
  }
  
  public boolean disabledError() {
	return  disabledError.isDisplayed();
  }
  

}
