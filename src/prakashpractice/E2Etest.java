package prakashpractice;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class E2Etest {
	public static void main(String[] args) {
		String productName ="ADIDAS ORIGINAL";
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		Landingpage Homepage = new Landingpage(driver);
		Homepage.OpenWebsite();
		Homepage.loginaApplication("prakashb2409@gmail.com","Prakash@16");
        System.out.println(driver.findElement(By.cssSelector(".toast-container")));	
	List<WebElement> products=driver.findElements(By.cssSelector(".mb-3 "));
	for (int i=0;i<products.size();i++) {
		
      String name=products.get(i).getText();
	if(name.contains(productName)) {
			
	driver.findElements(By.xpath("//button[text()=' Add To Cart']")).get(i).click();
			break;
		}	}
      WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated((By.id("toast-container"))));
	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	driver.findElement(By.cssSelector("[routerlink='/dashboard/cart']")).click();
	
	driver.findElement(By.xpath("//button[text()='Checkout']")).click();
	driver.findElement(By.xpath("//div[text()='CVV Code ']/following-sibling::input")).sendKeys("165");
	driver.findElement(By.xpath("//div[text()='Name on Card ']/following-sibling::input")).sendKeys("Prakash");
	driver.findElement(By.xpath("//div[text()='Apply Coupon ']/following-sibling::input")).sendKeys("PRK");
	Actions Autodropdown=new Actions(driver);
	Autodropdown.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"india").build().perform();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
	driver.findElement(By.cssSelector(".action__submit")).click();
	
	}
}
