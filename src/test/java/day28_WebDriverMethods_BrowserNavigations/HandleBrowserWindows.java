package day28_WebDriverMethods_BrowserNavigations;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowIDs=driver.getWindowHandles();
		/*
		//Approach1 --> if upto 2 windows are there to handle
		List<String> windowList= new ArrayList(windowIDs);
		
		String parentID=windowList.get(0);
		String childId=windowList.get(1);
		
		//switch to child window
		driver.switchTo().window(childId);
		System.out.println(driver.getTitle());
		
		//switch to parent window
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		*/
		
		//Approach 2 --> if multiple windows are there then use for each loop
		for(String winIDs:windowIDs)
		{
			String title = driver.switchTo().window(winIDs).getTitle();
			if(title.equals("OrangeHRM"))
			{
				System.out.println(driver.getCurrentUrl());
			}
		}
	}

}
