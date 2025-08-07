package seleniumTest;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils; 
public class AutomationTestSite {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		String BaseUrl = "https://automationexercise.com/";
		driver.get(BaseUrl);
		String getPageTitle = driver.getTitle();
		String pageTitle = "Automation Exercise";
		System.out.println(pageTitle);
		if(pageTitle.equals(getPageTitle))
			System.out.println("paged open sucessfully");
		else
			System.out.println("Unable to open page");
		
		driver.findElement(By.className("fa-lock")).click();
		driver.findElement(By.xpath("//input[@name='name'][@data-qa='signup-name']")).sendKeys("TNK");
		driver.findElement(By.xpath("//input[@name='email'][@data-qa='signup-email']")).sendKeys("TNK@gmail.com"); 
								
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit'][@class='btn btn-default'][@data-qa='signup-button']")).click();
		String getValidateText = driver.findElement(By.xpath("//div[@class='login-form']/h2[@class='title text-center']")).getText();
		System.out.println("signup page text : "+getValidateText);
		driver.findElement(By.id("id_gender1")).click();
		
		driver.quit();
		;
	}

}
