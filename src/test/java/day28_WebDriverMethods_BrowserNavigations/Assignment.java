package day28_WebDriverMethods_BrowserNavigations;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("java");
		driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();
		
		List<WebElement> searchlinks =  driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//div/a"));
		System.out.println("Number of links :"+searchlinks.size());
		
		System.out.println("Printing and clicking links");
		for(WebElement links:searchlinks)
		{
			System.out.println(links.getText());
			links.click();
		}
		
		//After opening all pages, capture windowIDs
		Set<String> windowIDs=driver.getWindowHandles();
		System.out.println("switching to each browser windows and getting their titles");
		
		for(String winIDs:windowIDs)
		{
			String titles = driver.switchTo().window(winIDs).getTitle();
			System.out.println(titles);
		}
		
		//driver.quit();
	}

}
