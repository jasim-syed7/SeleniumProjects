package gettingstarted;

import java.awt.Window;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumCommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
		
		//driver.findElement(By.name("search"));
		WebElement searchBoxField = driver.findElement(By.name("search"));
		searchBoxField.sendKeys("HP");
		WebElement searchEnter = driver.findElement(By.xpath("//i[@class='fa fa-search']"));
		searchEnter.click();
		
		WebElement hpProduct = driver.findElement(By.linkText("HP LP3065"));
		boolean dispayStatus = hpProduct.isDisplayed();
		if (dispayStatus) {
			System.out.println("HP product is found, hence Test is Passed..");
		} else {
			System.out.println("HP product is NOT found, hence Test has Failed..");
		}
		//driver.close();
		driver.close();

	}

}
