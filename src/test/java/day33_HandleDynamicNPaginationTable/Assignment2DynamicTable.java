package day33_HandleDynamicNPaginationTable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2DynamicTable {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://practice.expandtesting.com/dynamic-table");
		driver.manage().window().maximize();
		
		int rows= driver.findElements(By.xpath("//table[@class='table table-striped']//tr")).size();
		
		String cpuload=null;
		
		for(int r=1; r<=rows; r++)
		{
			WebElement name= driver.findElement(By.xpath("//table[@class='table table-striped']//tr["+r+"]//td[1]"));
			if(name.getText().equals("Chrome"))
			{
				cpuload=name.findElement(By.xpath("following-sibling::*[contains(text(),'%')]")).getText();
				break;
			}
		}
		
		String value= driver.findElement(By.xpath("//p[@id='chrome-cpu']")).getText();
		
		if(value.contains(cpuload))
		{
			System.out.println("CPU load is equal");
		}
		else
		{
			System.out.println("CPU load is NOT equal");
		}

	}

}
