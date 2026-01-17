package day48_mypractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Click {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions opt= new ChromeOptions();
		opt.addArguments("--headless=new");
		WebDriver driver = new ChromeDriver(opt);
		
		driver.get("https://naveenautomationlabs.com/opencart/");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
				
		
		WebElement sbox=driver.findElement(By.xpath("//input[@name='search']"));
		sbox.sendKeys("iphone");
		WebElement btn= driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']"));
		btn.sendKeys(Keys.RETURN);
		//JavaScript Executor
//		JavascriptExecutor jse=(JavascriptExecutor)driver;
//		jse.executeScript("arguments[0].click()", btn);
		
		//Actions Class
//		Actions act= new Actions(driver);		
//		act.sendKeys(Keys.ENTER).build().perform();
		
		
		WebElement result= driver.findElement(By.xpath("//h1[normalize-space()='Search - iphone']"));
		result.isDisplayed();
		
		//System.out.println(mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='Search - iphone']"))));
		
		if(result.isDisplayed())
		{
			System.out.println("Test Case passed: Successfully searched iphone");
		}
		else
		{
			System.out.println("Test case failed.");
		}
		
		driver.quit();
		
	}

}
