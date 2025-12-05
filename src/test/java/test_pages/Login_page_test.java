package test_pages;

import org.testng.annotations.Test;

import base_util.Base_class;

public class Login_page_test extends Base_class {
	
	@Test
	public void login_page_test() throws InterruptedException{
		log_in_page.login_web();
		
	}

}
