package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Apparel_andShoes {
public WebDriver driver;

@FindBy(xpath = " //a[contains(text(),'Apparel & Shoes')]") WebElement apparelnshoe;
@FindBy(xpath = "//select[@id='products-orderby'] ") WebElement sortby;
@FindBy(xpath = "//select[@id='products-pagesize'] ") WebElement display;
@FindBy(xpath = "//option[text()='List']") WebElement views;
@FindBy(linkText="Blue Jeans" ) WebElement bluejean;
@FindBy(xpath = "//input[@value='Add to compare list'] ") WebElement comparelist;


public Apparel_andShoes(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void click1() {
	apparelnshoe.click();
}
public void click2() {
	sortby.click();
}
public void click3() {
	display.click();
}
public void click4() {
	views.click();
}
public void click5() {
	bluejean.click();
}
public boolean isCompareButtonDisplayed() {
	return comparelist.isDisplayed();
}
public void click6() {
	comparelist.click();
}
}
