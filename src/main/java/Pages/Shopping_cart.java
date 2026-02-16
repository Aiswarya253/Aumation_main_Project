package Pages;


import java.util.List;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Shopping_cart {
WebDriver driver;
WebDriverWait wait;
//click image-->click add to cart-->click close icon-->tick checkbox-->click update cart button-->verify empty cart message 

//Define WebElements using PageFactory and @FindBy annotation
@FindBy(xpath="//img[@src='https://demowebshop.tricentis.com/content/images/thumbs/0000224_141-inch-laptop_125.png']")WebElement img;
@FindBy(xpath="//input[@id='add-to-cart-button-31']")WebElement add;
@FindBy(xpath="//span[@class='close']")WebElement close;
@FindBy(xpath="//span[text()='Shopping cart']")WebElement shop;
@FindBy(xpath="//input[@name='removefromcart']") WebElement removeFromCartCheckbox;
@FindBy(xpath="//div[@class='order-summary-content']")WebElement empty;
@FindBy(xpath="//input[ @name='updatecart']") WebElement updateCartButton;

public Shopping_cart(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}

//Method to interact with the elements
//Actions
public void click() {
	img.click();
}
public void addtocart() {
	add.click();
}
public void close_al() {
	close.click();
}
public void cart() {
	shop.click();
}
public void tickRemoveItemCheckbox() {
    if (!removeFromCartCheckbox.isSelected()) {
        removeFromCartCheckbox.click();
    }
}
public void clickUpdateCartButton() {
    updateCartButton.click();
}
public String getcartmessage() {
	return empty.getText();
}
public Boolean cartmessageisdisplayed() {
	return empty.isDisplayed();
} 
}
