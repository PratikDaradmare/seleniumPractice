package day48_mypractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleCheckbox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> chkbx=driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		System.out.println(chkbx.size());
		
		for(int i=0; i<chkbx.size(); i++)
		{
			chkbx.get(i).click();
		}
		
		
		//Practice select tag dropdown
		
		WebElement seldrpdwn=driver.findElement(By.xpath("//select[@id='Skills']"));
		Select drpdwn= new Select(seldrpdwn);
		
		drpdwn.selectByValue("Engineering");
		
		driver.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\DADU\\OneDrive\\Desktop\\x.txt");
		Thread.sleep(5000);
		driver.quit();
		
	}
	
}
