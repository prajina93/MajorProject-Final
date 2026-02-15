package Majordemo;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import Base.base;
import Pages.Apparel_andShoes;
import Pages.Login;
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
		r.enter_email("prajinathekkada@gmail.com");
		r.enter_password("1234567");
		r.enter_confirmpassword("1234567");
		r.click3();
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
	l.enter_email("prajinathekkada@gmail.com");
	l.enter_password("1234567");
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
	//Assert.assertTrue(sc.msg(),"message not visible after adding to cart");
	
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
	pdp.getAvailability();
	pdp.enter_quatity("2");
	pdp.click5();
	pdp.click6();
	
}
//fterTest
//blic void end() {
	//tent.flush();
	//iver.quit();
}

