package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registration {
	public WebDriver driver;

	@FindBy(xpath = "//a[text()='Register']") WebElement register;
    @FindBy(xpath = "//input[@id='gender-female']") WebElement female ;
    @FindBy(xpath = "//input[@id='FirstName'] ") WebElement firstname;
    @FindBy(xpath = "//input[@id='LastName'] ") WebElement lastname;
    @FindBy(xpath = "//input[@id='Email'] ") WebElement email;
    @FindBy(xpath = "//input[@id='Password'] ") WebElement password;
    @FindBy(xpath = " //input[@id='ConfirmPassword']") WebElement confirm;
    @FindBy(xpath = "//input[@id='register-button'] ") WebElement reg;
    @FindBy(xpath = "//div[@class='result']") WebElement successmessage;
	@FindBy(xpath = " //input[@value='Continue']") WebElement Continue;
    
    
    
    public  Registration(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click1() {
		register.click();
	}
	public void click2() {
		female.click();
	}
	public void enter_firstname(String first) {
		firstname.sendKeys(first);
	}
	public void enter_lastname(String last) {
		lastname.sendKeys(last);
	}
	public void enter_email(String Email) {
		email.sendKeys(Email);
	}
	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	public void enter_confirmpassword(String Confirm) {
		confirm.sendKeys(Confirm);
	}
	public void click3() {
		reg.click();
	}
	public String getsuccessmessage() {
	     return successmessage.getText();	
	}
	public void click4() {
		Continue.click();
}
}