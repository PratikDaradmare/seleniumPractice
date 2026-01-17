package day36_HandleKeyboardEvents;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {
	
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.opencart.com/");
		
		//Selenium4.x
		driver.switchTo().newWindow(WindowType.TAB); //opens new tab
		driver.get("https://fb.com");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://orangehrm.com/");
		
	}

}
