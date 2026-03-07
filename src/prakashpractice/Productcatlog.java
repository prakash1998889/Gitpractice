package prakashpractice;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productcatlog {
	String productName ="ADIDAS ORIGINAL";
	WebDriver driver;
	public Productcatlog(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);

}

@FindBy(css=".mb-3 ")
List<WebElement> products;
@FindBy(xpath="//button[text()=' Add To Cart']")
List<WebElement> Addcart;

public void Addcartlist() {
	for (int i=0;i<products.size();i++) {
		
	      String name=products.get(i).getText();
		if(name.contains(productName)) {
				
			Addcart.get(i).click();
				break;
			}	}
}
}