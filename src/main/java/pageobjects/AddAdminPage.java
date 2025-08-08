package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusablecomponents.BasePage;

public class AddAdminPage extends BasePage {
	WebDriver driver;

	public AddAdminPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		adminClick();		
	}
	
	@FindBy(css = ".bi-plus")
	WebElement addbtn;
	
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
	WebElement userRole;
	
	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
	WebElement status;
	
	
	By dropdown = By.xpath("//div[@role='listbox']");
	
	@FindBy(xpath = "//span[text()='Admin']")
	WebElement admin;
	
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	WebElement employeeName;
	
	@FindBy (xpath = "//span[text()='James  Butler']")
	WebElement selectemp;
	
	@FindBy (xpath = "//span[normalize-space()='Enabled']")
	WebElement adminEnabled;
	

	@FindBy (xpath = "//span[normalize-space()='Disabled']")
	WebElement adminDisabled;
	
	
	
	@FindBy (xpath = "//label[text()='Username']/following::input[1]")
	WebElement username;
	
	@FindBy (xpath = "(//input[@type='password'])[1]")
	WebElement password;
	
	@FindBy (xpath = "(//input[@type='password'])[2]")
	WebElement confirmPassword;
	
	@FindBy (css = "button[type='submit']")
	WebElement submitBtn;
	
	@FindBy(xpath = "//div[@class='oxd-toast oxd-toast--success oxd-toast-container--toast']")
	WebElement successToast;
	
	@FindBy(xpath = "//button[normalize-space()='Search']")
	WebElement searchbtn;
	
	@FindBy(css = ".oxd-table-body")
	WebElement finalResults;
	
	@FindBy(xpath = "//div[@class='oxd-table-card']//div[2]/div")
	WebElement resultUsername;
	
	@FindBy(xpath = "//div[@class='oxd-table-card']//div[5]/div")
	WebElement resultStatus;
	
	@FindBy(css= ".oxd-table-filter")
	WebElement filterTable;
	
	@FindBy (css = "div[role='button']")
	WebElement toastClose;
	
	
	public void adminClick() {
		admin.click();
	}
	
	public void addBtnClick() {
		addbtn.click();
	}
	
	public void userRoleClick() {
		
		userRole.click();
	}
	
	public void admindropClick() {
		driver.findElement(dropdown);
		dropdown.findElement(admin).click();
	}
	
	public void enterEmployeeName() {
		employeeName.sendKeys("James");
	}
	
	public void selectEmpName() {
		waitElement(selectemp);
		selectemp.click();
	}
	
	public void adminEnabledStatus() {
		status.click();
		adminEnabled.click();
//		adminDisabled.click();
	}
	
	public void adminDisabledStatus() {
		status.click();
//		adminEnabled.click();
		adminDisabled.click();
	}
	
	public void enterUsername(String user) {
		username.sendKeys(user);
	}
	
	public void enterPassword(String pass) {
		waitElement(password);
		password.sendKeys(pass);
	}
	
	public void enterConfirmPassword(String pass) {
		confirmPassword.sendKeys(pass);
	}
	
	public void submitClick() {
		submitBtn.click();
	}
	
	public boolean toastVal() {
		waitElement(successToast);
		return successToast.isDisplayed();
	}
	
	public void filterTableWait() {
		toastClose.click();
		waitElement(filterTable);
	}
	
	public void searchClick() throws InterruptedException {
		Thread.sleep(2000);
		searchbtn.click();
	}
	
	public String getResultsUser() {
	   ((JavascriptExecutor)driver).executeScript("window.scrollTo(0, document.body.scrollHeight)"); 
		waitElement(finalResults);
		return resultUsername.getText();
	}
	
	public String getResultsStatus() {
		waitElement(finalResults);
		return  resultStatus.getText();
		
	}

}
