package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Prouct_detailingpage {
public WebDriver driver;

@FindBy(xpath = " //a[contains(text(),'Computers')]") WebElement computers;
@FindBy(xpath = "//a[contains(text(),'Desktops')] ") WebElement desktop;
@FindBy(xpath = "//img[@title='Show details for Build your own computer'] ") WebElement buildcmptr;
@FindBy(xpath = "//div[@class='full-description'] ") WebElement fulldiscripn;
@FindBy(xpath = "//span[text()='In stock'] ") WebElement instock;
@FindBy(xpath = "//input[@id='addtocart_16_EnteredQuantity'] ") WebElement quantity;
@FindBy(xpath = "//input[@id='add-to-cart-button-16'] ") WebElement addtocart;
@FindBy(xpath = "//input[@value='Add to compare list'] ") WebElement compare;
//@FindBy(xpath = "//input[@value='Email a friend'] ") WebElement email;


public Prouct_detailingpage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
public void click1() {
	Actions act=new Actions(driver);
	act.moveToElement(computers);
	act.build().perform();
}
public void click2() {
	//desktop.click();
	new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(desktop)).click();;
}
public void click3() {
	buildcmptr.click();
}
public void click4() {
fulldiscripn.click();
}
public boolean isInstockVisible() {
    return instock.isDisplayed();
}
public void enter_quatity(String qnty) {
	quantity.sendKeys(qnty);
}
public void click5() {
	addtocart.click();
}
public void click6() {
	compare.click();
}

}
