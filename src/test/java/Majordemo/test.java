package Majordemo;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import Base.base;
import Pages.Apparel_andShoes;
import Pages.Login;
import Pages.Logout;
import Pages.Prouct_detailingpage;
import Pages.Registration;
import Pages.search_andCart;


public class test extends base {
	@Test(priority=0)
	public void test1() {
		//Registration page test
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		Test=extent.createTest("Registration page veification");
		Registration r=new Registration(driver);
		r.click1();
		r.click2();
		r.enter_firstname("Prajina");
		r.enter_lastname("T N");
		r.enter_email("prajinathekkadavan01@gmail.com");
		r.enter_password("1234567");
		r.enter_confirmpassword("1234567");
		r.click3();
		String actualmessage=r.getsuccessmessage();
		String expectedmessage="Your registration completed";
		Assert.assertEquals(actualmessage, expectedmessage);
		r.click4();
	}
	
@Test(priority=1)
public void test2() {
	//Login page test
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	Test=extent.createTest("Login page");
	Login l=new Login(driver);
	l.click();
	l.click1();
	l.enter_email("prajinathekkadavan01@gmail.com");
	l.enter_password("1234567");
	Assert.assertTrue(l.isLoginButtonDisplayed(),"Login button is displayed on the page");
	l.click2();
}
@Test(priority=2)
public void test3() {
	//search and cart page
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	Test=extent.createTest("search and cart");
	search_andCart sc=new search_andCart(driver);
	sc.enter_product("fiction");
	sc.click1();
	sc.click2();
	String actualmessage=sc.getSuccessMessageText();
	//String expectedmessage="The product has been added to your shopping cart";
	Assert.assertEquals(actualmessage, "The product has been added to your shopping cart");

	
}
@Test(priority=3)
public void test4() {
	//Apparel and shoes page
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	Test=extent.createTest("Apparel and shoe");
	Apparel_andShoes as=new Apparel_andShoes(driver);
	as.click1();
	as.click2();
	as.click3();
	as.click4();
	as.click5();
	Assert.assertTrue(as.isCompareButtonDisplayed(),"Compare button is displayed on the page");
	as.click6();
}
@Test(priority=4)
public void test5() {
	//Product detailing page
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	Test=extent.createTest("Product detailing page");
	Prouct_detailingpage pdp=new Prouct_detailingpage(driver);
	pdp.click1();
	pdp.click2();
	pdp.click3();
	pdp.click4();
	//pdp.getAvailability();
	boolean availability=pdp.isInstockVisible();
	Assert.assertTrue(availability, "The product is in stock");
	pdp.enter_quatity("2");
	pdp.click5();
	pdp.click6();
	
}
@Test(priority=5)
public void test6() {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	Test=extent.createTest("Logout page");	
	Logout lg=new Logout(driver);
	Assert.assertTrue(lg.isLogoutButtonDisplayed(),"Logout button is displayed on the page");
	lg.click();
}
//fterTest
//blic void end() {
	//tent.flush();
	//iver.quit();
}

