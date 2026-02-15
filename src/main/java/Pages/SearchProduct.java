package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SearchProduct {
WebDriver driver;

//click search-->enter name of the product-->submit-->select orderby price-->select sizeby 

//Define WebElements using PageFactory and @FindBy annotation
@FindBy(xpath="//input[@id='small-searchterms']")WebElement search;
@FindBy(xpath="//select[@id='products-orderby']")WebElement order;
@FindBy(xpath="//select[@id='products-pagesize']")WebElement size;

//Method to interact with the elements
//Actions
public SearchProduct(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	
}
public void search(String pro) {
	search.sendKeys(pro);
	search.submit();
}
public void orderby() {
	order.click();
	Select az=new Select(order);
	az.selectByContainsVisibleText("Price: High to Low");
}
public void sizeby() {
	size.click();
	Select az=new Select(size);
	az.selectByContainsVisibleText("4");
}
}