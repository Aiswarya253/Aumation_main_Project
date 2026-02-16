package Test;



import java.time.Duration;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import Base.Base;
import Pages.Check_Out;
import Pages.Home_page;
import Pages.Login;
import Pages.Registration;
import Pages.SearchProduct;
import Pages.Shopping_cart;

public class Test extends Base{
	
	
//Registration test
	@org.testng.annotations.Test(priority=1,enabled=false)
	public void test1() throws InterruptedException {
		test=extent.createTest("Registration Page ");		//Initializes a new test case in the report
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	//implicit wait
		Registration R=new Registration(driver);		// Create an object of the Page Object class and pass the driver
		R.reg();
		R.click();
		R.firstname("Anu");
		R.lastname("A");
		R.mailid("appuz01010000000@gmail.com");
		R.psd("Anu@123");
		R.confirmpswd("Anu@123");
		R.continues();
		Thread.sleep(2000);
		R.logout();
		//Assert.assertTrue(R.succ_msg());
		//String Actual=R.getmgs();
		//String exp="Your registration completed";
		//Assert.assertEquals(Actual, exp,"Messages are not match");
	}
	
	//login test
	
	@org.testng.annotations.Test(priority=2,enabled=false) 
	public void test2() {
		test=extent.createTest("Login Page ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Login L=new Login(driver);
		L.login();
		L.mail("appuz@gmail.com");
		L.pswrd("Anu@123");
		L.submit();
		L.lo_click();
	}
	
	//Cart Test
	
	@org.testng.annotations.Test(priority=3,enabled=false)
	public void test3() throws InterruptedException {
		test=extent.createTest("Cart Page ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Shopping_cart add=new Shopping_cart(driver);
		add.click();
		add.addtocart();
		add.close_al();
		add.cart();
		add.tickRemoveItemCheckbox();
		add.clickUpdateCartButton();
		Assert.assertTrue(add.cartmessageisdisplayed());
		String actual=add.getcartmessage();
		String exp="Your Shopping Cart is empty!";
		Assert.assertEquals(actual, exp,"message not matched");
		
	}
	
	//Search page Test
	
	@org.testng.annotations.Test(priority=4,enabled=false)
	public void test4() {
		test=extent.createTest("Search Page ");
		SearchProduct S=new SearchProduct(driver);
		S.search("computer");
		S.orderby();
		S.sizeby();
	}
	
	//Checkout test
	
	@org.testng.annotations.Test(priority=5,enabled=true)
	public void test5() {
		test=extent.createTest("Checkout Page ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Check_Out C=new Check_Out(driver);
		C.image();
		C.cart();
		C.cartlink();
		C.privacy();
		C.check();
		C.c_guest();
		C.f_name("Aishu");
		C.l_name("A");
		C.mailid("aishu@gmail.com");
		C.company("Techmindz");
		C.country();
		C.city("Palakkad");
		C.address1("Palakkad");
		C.address2("Chittur");
		C.postal("548963");
		C.phnum("2548596357");
		C.fax_num("+91854756");
		C.con_tinue();
		C.pickup();
		C.c();
		C.cashondelivery();
		C.submit();
		C.submited();
		C.confirmed();
		String actual=C.getmsg();
		String exp="Your order has been successfully processed!";
		
	Assert.assertEquals(actual, exp,"Message does not match");
	Assert.assertTrue(C.isdisplayed(), "not displayed");
	}
	@org.testng.annotations.Test(priority=0,enabled=false)
	public void test6() {
		test=extent.createTest("Home Page ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Home_page H=new Home_page(driver);	
		
		//logo verification
		boolean actual=H.logodisplayed();		
		Assert.assertTrue(actual,"the main logo is not displyed");
		
		//title verification
		String actu=H.title();	
		Assert.assertEquals(actu,"Demo Web Shop");
		
		//URL VERIFICATION
		String act=H.getcurrenturl();	
		String exp="https://demowebshop.tricentis.com/";
		Assert.assertEquals(act, exp,"URLS does not match");//compare urls using hard assertion
		
		//verify Navigation links 
		//H.cellphn();
		H.Reg_link();
		H.log_link();
		H.cart_link();
		H.list_link();
	
		

		
	}
}
