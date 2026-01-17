package day35_HandleMouseEvents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://artoftesting.com/samplesiteforselenium");
		driver.manage().window().maximize();
		
		WebElement manual=driver.findElement(By.xpath("//li[@id='menu-item-97']"));
		WebElement apitesttut=driver.findElement(By.xpath("//li[@id='menu-item-1011']"));
		
		Actions act= new Actions(driver);
		act.moveToElement(manual).moveToElement(apitesttut).click().build().perform();
		
		if(driver.findElement(By.xpath("//h1[contains(text(), 'API Testing Tutorial')]")).isDisplayed())
		{
			System.out.println("Test passed: Successfully moved from manual to api testing tutorial");
		}
		else
		{
			System.out.println("Test failed");
		}
	}

}
