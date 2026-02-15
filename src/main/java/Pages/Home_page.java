package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_page {
WebDriver driver;

//Define WebElements using PageFactory and @FindBy annotation
@FindBy(xpath="//img[@src='/Themes/DefaultClean/Content/images/logo.png']")WebElement logo;
@FindBy(xpath="//input[@id='newsletter-subscribe-button']")WebElement sub;
@FindBy(xpath="//a[text()='Register']")WebElement reg;
@FindBy(xpath="//a[text()='Log in']")WebElement log ;
@FindBy(xpath="//span[text()='Shopping cart']")WebElement cart;
@FindBy(xpath="//a[text()='Wishlist']")WebElement wish;

public Home_page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

//Method to interact with the elements
public boolean logodisplayed() {
	return logo.isDisplayed();
}
public String title() {
	return driver.getTitle();
}
public String getcurrenturl() {
	return driver.getCurrentUrl();
}
public void Reg_link() {
	reg.click();
}
public void log_link() {
	log.click();
}
public void cart_link() {
	cart.click();
}
public void list_link() {
	wish.click();
}
}
