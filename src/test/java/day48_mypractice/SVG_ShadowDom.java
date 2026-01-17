package day48_mypractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVG_ShadowDom {
	public static void main(String[] args) {
		//handle SVG
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//div[@class='svg-container']//*[name()='svg']")).click();
		driver.quit();
		
		//Handle shadow dom
		driver=new ChromeDriver();
		
		driver.get("https://books-pwakit.appspot.com/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.cssSelector("input[id='input']")).sendKeys("welcome"); //it wont work bcz the webelement is inside shadow dom
		
		SearchContext shadow= driver.findElement(By.xpath("//book-app[@apptitle='BOOKS']")).getShadowRoot();
		shadow.findElement(By.cssSelector("input[id='input']")).sendKeys("welcome");
		
	}
}
