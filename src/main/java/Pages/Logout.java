package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout {
public WebDriver driver;


@FindBy(xpath = "//a[text()='Log out']") WebElement logout;

public  Logout(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public boolean isLogoutButtonDisplayed() {
	return logout.isDisplayed();
}
public void click() {
	logout.click();
}

}
