package day32_HandleStaticWebTable;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {
	
	public static void main(String[] args){
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//select[@name='fromPort']"));
		
		List<WebElement> options= driver.findElements(By.xpath("//select[@name='fromPort']//option"));
		System.out.println(options.size()); //7
		
		driver.findElement(By.xpath("//select[@name='fromPort']//option[@value='Boston']")).click();
		driver.findElement(By.xpath("//select[@name='toPort']//option[@value='New York']")).click();
		
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		
		int rows= driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size(); 
		System.out.println("No of rows :"+rows); //5
		
		int coloumn = driver.findElements(By.xpath("//table[@class='table']//tr/th")).size();
		System.out.println("No of coloumns :"+coloumn); //6
		
		// Capture prices then store in array
		String priceArray[]= new String[rows];
		
		for(int r=1; r<=rows; r++)
		{
			String price= driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
			priceArray[r-1]=price; //adding price into array
		}
		
		// Sort prices then find lower price value
		for(String arrValue:priceArray)
		{
			System.out.println(arrValue);
		}
		
		Arrays.sort(priceArray);
		String lowestPrice = priceArray[0];
		System.out.println("Lowest price :"+lowestPrice);
		
		// Find record in table having lower price
		
		for(int r=1;r<=rows;r++)
		{
			String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
		
			if(price.equals(lowestPrice))
				{
					driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[1]//input")).click();
					break;
				}
		}
		
		//9 - Fill the details then click on Purchase Flight button
		
		driver.findElement(By.id("inputName")).sendKeys("John");
		driver.findElement(By.id("address")).sendKeys("1403 American Beauty Ln");
		driver.findElement(By.id("city")).sendKeys("Columbus");
		driver.findElement(By.id("state")).sendKeys("OH");
		driver.findElement(By.id("zipCode")).sendKeys("43240");
		driver.findElement(By.id("creditCardNumber")).sendKeys("6789067345231267");
		driver.findElement(By.id("creditCardYear")).clear();
		driver.findElement(By.id("creditCardYear")).sendKeys("2023");
		driver.findElement(By.id("nameOnCard")).sendKeys("John Canedy");
		driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
		
		//10 - validation
		String msg=driver.findElement(By.xpath("//h1")).getText();
			
		if(msg.contains("Thank you for your purchase"))
		{
			System.out.println("Success !! Passed");
		}
		else
		{
			System.out.println("Failed");	
		}
			
		driver.quit();
	}
			
}
