package day21_seleniumwebdriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

/*
Test case
-------
1) Launch browser (chrome)
2) Open URL  https://demo.opencart.com/
3) Validate title should be   "Your Store"
4) close browser

*/

public class FirstTestCase {

	public static void main(String[] args) {
		
		//1) Launch browser (chrome)
		WebDriver driver = new ChromeDriver();
		
		//2) Open URL  https://demo.nopcommerce.com/
		driver.get("https://demo.nopcommerce.com/");
		
		//3) Validate title should be   "Your Store"
		String act_Title=driver.getTitle();
		if(act_Title.equals("nopCommerce demo store. Home page title"))
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test failed");
		}
		
		//4) close browser
		driver.quit();
	}

}
