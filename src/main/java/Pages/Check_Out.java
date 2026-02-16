package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Check_Out {
	WebDriver driver;
	WebDriverWait wait;
	//click img-->clck add to cart-->click shoping cart-->click checkout button-->click chechout as guest-->ente address details-->submit
	
	// Define WebElements using PageFactory and @FindBy annotation
@FindBy(xpath="//img[@src='https://demowebshop.tricentis.com/content/images/thumbs/0000224_141-inch-laptop_125.png']") WebElement img;
@FindBy(xpath="//input[@id='add-to-cart-button-31']")WebElement add;
@FindBy(xpath="//span[text()='Shopping cart']")WebElement shop;
@FindBy(xpath="//input[@value='Go to cart' and @class='button-1 cart-button']")WebElement go;
@FindBy(xpath="//input[@value='Checkout as Guest']") WebElement guest;
@FindBy(xpath="//input[@id='termsofservice' and @name='termsofservice']")WebElement services;
@FindBy(xpath="//button[@id='checkout']")WebElement checkout;
@FindBy(xpath="//input[@id='BillingNewAddress_FirstName']")WebElement fname;
@FindBy(xpath="//input[@id='BillingNewAddress_LastName']")WebElement lname;
 @FindBy(xpath="//input[@id='BillingNewAddress_Email']")WebElement mail;
 @FindBy(xpath="//input[@id='BillingNewAddress_Company']")WebElement com;
 @FindBy(xpath="//select[@id='BillingNewAddress_CountryId']")WebElement select; 
  @FindBy(xpath="//input[@id='BillingNewAddress_City']")WebElement city;
  @FindBy(xpath="//input[@id='BillingNewAddress_Address1']")WebElement add1;
  @FindBy(xpath="//input[@id='BillingNewAddress_Address2']")WebElement add2;
  @FindBy(xpath="//input[@id='BillingNewAddress_ZipPostalCode']")WebElement code;
  @FindBy(xpath="//input[@id='BillingNewAddress_PhoneNumber']")WebElement phn;
  @FindBy(xpath="//input[@id='BillingNewAddress_FaxNumber']")WebElement fax;
  @FindBy(xpath="//div[@id='billing-buttons-container']//child::input")WebElement cont;
  @FindBy(xpath="//input[@id='PickUpInStore']")WebElement pick;
  @FindBy(xpath="//div[@id='shipping-buttons-container']//child::input")WebElement conti;
  @FindBy(xpath="//input[@id='paymentmethod_0']")WebElement cash;
  @FindBy(xpath="//div[@id='payment-method-buttons-container']//child::input")WebElement sub;
  @FindBy(xpath="//div[@id='payment-info-buttons-container']//child::input")WebElement subm;
  @FindBy(xpath="//div[@id='confirm-order-buttons-container']//child::input")WebElement confirm;
  @FindBy(xpath="//div[@class='title']//child::strong")WebElement msg;

public Check_Out(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
}
//Method to interact with the elements


public void image() {
	img.click();
}
public void cart() {
	add.click();
}
public void cartlink() {
	
	shop.click();	
}
public void privacy() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(services));
	services.click();
	}
public void check() {
	checkout.click();
}

public void c_guest() {
	guest.click();
}
public void f_name(String name) {
	fname.sendKeys(name);
}
public void l_name(String name) {
	lname.sendKeys(name);
}
public void mailid(String id) {
	mail.sendKeys(id);
}
public void company(String c_name) {
	com.sendKeys(c_name);
}
public void country() {
	Select s=new Select(select);
	s.selectByVisibleText("India");
}
public void city(String name) {
	city.sendKeys(name);
}
public void address1(String add) {
	add1.sendKeys(add);
}
public void address2(String add) {
	add2.sendKeys(add);
}
public void postal(String p_code) {
	code.sendKeys(p_code);
}
public void phnum(String p) {
	phn.sendKeys(p);
}
public void fax_num(String num) {
	fax.sendKeys(num);
}
public void con_tinue() {
	cont.click();
}
public void pickup() {
	pick.click();
}
public void c() {
	conti.click();
}
public void cashondelivery() {
	cash.click();
}
public void submit() {
	sub.click();
	}
	public void submited() {
		subm.click();
}
public void confirmed() {
	confirm.click();
}
public String getmsg() {
	return msg.getText();
} 
public boolean isdisplayed() {
	return msg.isDisplayed();
}
}
