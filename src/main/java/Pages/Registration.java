package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registration {
WebDriver driver;
WebDriverWait wait;

//click Register-->Entry register details-->Click submit-->Click logout

//Define WebElements using PageFactory and @FindBy annotation

@FindBy(xpath="//a[text()='Register']")WebElement register;
@FindBy(xpath="//input[@id='gender-female']") WebElement gen;
@FindBy(xpath="//input[@id='FirstName']")WebElement fname;
@FindBy(xpath="//input[@id='LastName']")WebElement lname;
@FindBy(xpath="//input[@id='Email']")WebElement email;
@FindBy(xpath="//input[@id='Password']")WebElement psswrd;
@FindBy(xpath="//input[@id='ConfirmPassword']")WebElement confirm;
@FindBy(xpath="//input[@id='register-button']") WebElement con;
@FindBy(xpath="//a[text()='Log out']") WebElement l_out;
@FindBy(xpath="//div[@class='result']")WebElement msg;

public Registration(WebDriver driver) { //constructor
	this.driver = driver;
	PageFactory.initElements(driver,this);
	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

//Methods to interact with the elements


//click register
public void reg() {
	register.click();
}
public void click() {
	gen.click();
}


//Registration details
public void firstname(String name) {
	fname.sendKeys(name);
}
public void lastname(String lastname) {
	lname.sendKeys(lastname);
}
public void mailid(String emailid) {
	email.sendKeys(emailid);
}

public void psd(String pswrd) {
	psswrd.sendKeys(pswrd);
}
public void confirmpswd(String cpsd) {
	confirm.sendKeys(cpsd);
}

public void continues() {
	con.click();
}
public void logout() {
	l_out.click();
}
//public String getmgs() {
	//wait.until(ExpectedConditions.textToBePresentInElement(msg,"Your registration completed"));
	//return msg.getText();
//}
//public boolean succ_msg() {
	//wait.until(ExpectedConditions.textToBePresentInElement(msg,"Your registration completed"));
	//return msg.isDisplayed();
//}

}
