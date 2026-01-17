package day22_locatorsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://demo.nopcommerce.com/");

		/*
		 * //name WebElement searchBox=driver.findElement(By.name("q"));
		 * searchBox.sendKeys("Laptop");
		 */

		// single step by name
		// driver.findElement(By.name("q")).sendKeys("Laptop");

		// linkText & partialLinkText
		// driver.findElement(By.linkText("Contact us")).click(); //linkText
		// driver.findElement(By.partialLinkText("Cont")).click(); //partial link test

		/*
		 * // By className WebElement logo=
		 * driver.findElement(By.className("header-logo")); boolean status
		 * =logo.isDisplayed();
		 */

		// single step By className
		// boolean status = driver.findElement(By.className("header-logo")).isDisplayed();
		// System.out.println("display status :"+status);
		// List <WebElement> headerLinks=driver.findElements(By.className("header"));
		// System.out.println(headerLinks.size()); //returns list of same className

		// tagName
		// List <WebElement> links = driver.findElements(By.tagName("a"));
		// System.out.println(links.size());

		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println(images.size());

		// finElement() Vs findElements()

		// WebElement ele=driver.findElement(By.id("xyz")); //NoSuchElementException

		// List<WebElement> ele=driver.findElements(By.id("xyz"));
		// System.out.println(ele.size());

	}

}
