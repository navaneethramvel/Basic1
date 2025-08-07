package seleniumTest;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	System.setProperty("webdriver.chrome.driver", "C:\\Path\\To\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		//driver.get("https://www.selenium.dev/downloads/");
		String BaseUrl  = "https://www.economist.com/";
		driver.get(BaseUrl);
		String PageTitle = driver.getTitle();
		System.out.println(PageTitle);
		System.out.println(PageTitle.length());
		
		String PageUrl = driver.getCurrentUrl();
		System.out.println(PageUrl.trim());
		System.out.println(BaseUrl);
		
		if ( BaseUrl.equals(PageUrl))
			System.out.println("Same URL");
		else
			System.out.println("Different Url");
		
		String PageSource =  driver.getPageSource();
		System.out.println(PageSource.length());
		
		driver.quit();
	}

}
