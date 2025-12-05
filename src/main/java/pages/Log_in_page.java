package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Log_in_page {

	WebDriver driver;

	public Log_in_page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//a[@id='login-signup']")
	WebElement login_signup_btn;

	@FindBy(xpath = "//input[@name='username']")
	WebElement user_id;

	@FindBy(xpath = "//input[@id='password']")
	WebElement password;

	@FindBy(xpath = "//button[@id='loginBtn']")
	WebElement log_in_now_btn;

	public void login_web() throws InterruptedException {

		login_signup_btn.click();
		Thread.sleep(3000);

		user_id.sendKeys("heerachow@gmail.com");
		Thread.sleep(3000);

		password.sendKeys("Poranergohin9813$");
		Thread.sleep(3000);

		log_in_now_btn.click();

	}

}
