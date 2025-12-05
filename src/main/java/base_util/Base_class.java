package base_util;

import java.time.Duration;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.Log_in_page;



public class Base_class {
	public WebDriver driver;
	public Log_in_page log_in_page;

	@BeforeMethod
	public void set_up() {

		System.setProperty("webDriver.chrome.driver",
				"C:\\Users\\ferdu\\eclipse-workspace\\Enthrall_it_framework\\driver");
		driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

		driver.get("https://enthrallit.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		 log_in_page=new Log_in_page(driver);

	}

	@AfterMethod

	public void tear_up() {
		driver.quit();
	}

}
