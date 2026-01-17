package day34_HandleDatePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		// switch to inner frame
		driver.switchTo().frame(0);
		
		// Method 1: Using send keys
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("08/15/2025"); //mm/dd/yyyy
		
		// Method 2: Using date picker
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		String year="2025";
		String month="May";
		String date="10";
		
		selectPastDate(driver, year, month, date);
		
	}
	
	static void selectFutureDate(WebDriver driver, String year, String month, String date) {
		while(true)
		{
			String currentMonth= driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear= driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
			if(currentYear.equals(year) && currentMonth.equals(month))
			{
				break;
			}
		
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		
		// Selecting a date
		List<WebElement> alldates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		
		for(WebElement dt:alldates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
	}
	
	static void selectPastDate(WebDriver driver, String year, String month, String date) {
		while(true)
		{
			String currentMonth= driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear= driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
			if(currentYear.equals(year) && currentMonth.equals(month))
			{
				break;
			}
		
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}
		
		// Selecting a date
		List<WebElement> alldates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		
		for(WebElement dt:alldates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
	}

}
