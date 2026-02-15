package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	WebDriver driver;
	
	//click login-->enter username and password-->click login-->click logout
	
	// Define WebElements using PageFactory and @FindBy annotation
	@FindBy(xpath="//a[text()='Log in']")WebElement login ;
	@FindBy(xpath="//input[@id='Email']")WebElement mail ;
	@FindBy(xpath="//input[@id='Password']")WebElement psd;
	@FindBy(xpath="//input[@class='button-1 login-button']")WebElement log_in;
	@FindBy(xpath="//a[text()='Log out']") WebElement logout;
	
	
	
public Login(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver,this);
}

//Method to interact with the elements
//Actions
public void login() {
	login.click();
}
public void mail(String gmail) {
	mail.sendKeys(gmail);
}
public void pswrd( String psd1) {
	psd.sendKeys(psd1);
}
public void submit() {
	log_in.click();
}
public void lo_click() {
	logout.click();
}
}
