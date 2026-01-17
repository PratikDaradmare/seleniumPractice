package day48_mypractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseEvents {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Actions act= new Actions(driver);
		
		//Drag and Drop
		WebElement drag1=driver.findElement(By.id("myImage"));
		WebElement drop1=driver.findElement(By.id("targetDiv"));
		
		act.dragAndDrop(drag1, drop1).perform();
		
		driver.quit();
		
		
		driver=new ChromeDriver();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Actions act1= new Actions(driver);
		
		WebElement auto= driver.findElement(By.xpath("//li[@id='menu-item-98']//a[@href='#'][normalize-space()='Automation']"));
		WebElement seltut=driver.findElement(By.xpath("//li[@id='menu-item-1005']//a[normalize-space()='Selenium Tutorial']"));
		
		act1.moveToElement(auto).moveToElement(seltut).click().build().perform();
		
		driver.quit();
		
	}

}
