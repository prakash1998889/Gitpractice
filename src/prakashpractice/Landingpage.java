package prakashpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landingpage {
	WebDriver driver;
	public Landingpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement username;
	@FindBy(id="userPassword")
	WebElement userPassword;
	@FindBy(id="login")
   WebElement clickonloginbutton;

public void loginaApplication(String Email,String Password) {
	username.sendKeys(Email);
	userPassword.sendKeys(Password);
	clickonloginbutton.click();
}
public void OpenWebsite() {
	driver.get("https://rahulshettyacademy.com/client");

}
}