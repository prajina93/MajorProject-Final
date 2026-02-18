package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class search_andCart {
public WebDriver driver;

@FindBy(xpath = "//input[@id='small-searchterms'] ") WebElement searchstore;
@FindBy(xpath = "//input[@value='Search'] ") WebElement search;
@FindBy(xpath = " //input[@value='Add to cart']") WebElement addtocart;
@FindBy(xpath = "//p[@class='content']") WebElement successMsg;

public  search_andCart(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void enter_product(String prdct) {
	//searchstore.sendKeys(prdct);
	new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(searchstore)).sendKeys(prdct);
}
public void click1() {
	search.click();
}
public void click2() {
	addtocart.click();
}
public String getSuccessMessageText() {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement successMsg=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='content']")));
return successMsg.getText();
}
}
