package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
public WebDriver driver;

@FindBy(xpath = "//a[text()='Log out']") WebElement logout;
@FindBy(xpath = "//a[text()='Log in'] ") WebElement login;
@FindBy(xpath = "//input[@id='Email'] ") WebElement email;
@FindBy(xpath = "//input[@id='Password'] ") WebElement password;
@FindBy(xpath = "//input[@value='Log in'] ") WebElement loginbtn;


public  Login(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void click() {
	logout.click();
}
public void click1() {
	login.click();
}
public void enter_email(String Email) {
	email.sendKeys(Email);
}
public void enter_password(String pass) {
	password.sendKeys(pass);
}
public boolean isLoginButtonDisplayed() {
	return loginbtn.isDisplayed();
}
public void click2() {
	loginbtn.click();
}
}
