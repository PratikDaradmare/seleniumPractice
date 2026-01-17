package day48_mypractice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleWindows {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://artoftesting.com/samplesiteforselenium");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement QAcom=driver.findElement(By.xpath("//li[@id='menu-item-8510' and @class='menu-item menu-item-type-custom menu-item-object-custom menu-item-8510']"));
		
		Actions myact = new Actions(driver);
		
		myact.keyDown(Keys.CONTROL).click(QAcom).keyUp(Keys.CONTROL).build().perform();
		
		Set<String> windowsID= driver.getWindowHandles();
		
		List<String> tabIDs= new ArrayList<String>(windowsID);
		
		String parentID = tabIDs.get(0);
		String childID = tabIDs.get(1);
		
		driver.switchTo().window(childID);
		driver.close();
	}
}
