package day48_mypractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://artoftesting.com/samplesiteforselenium");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement drpdwn =driver.findElement(By.id("testingDropdown"));
		Select dd = new Select(drpdwn);
		
		List<WebElement> ddsize= dd.getOptions();
		System.out.println("Options in dropdown "+ddsize.size());
		
		for(WebElement ddl:ddsize)
		{
			System.out.println(ddl.getText());
		}
		
		dd.selectByValue("Manual");
		Thread.sleep(5000);
		
	}

}
