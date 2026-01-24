package testpages;

import org.testng.annotations.Test;

import baseUtil.BaseClass;

public class DashboardPageTest extends BaseClass {
	
	@Test
	 public void dashboard_test() {
		
		dash.login_website();
		dash.navigate_to_automation_enroll();
		
	}
	
	@Test
	public void enrollnow_test() {
		dash.navigate_to_automation_enroll();
	}

	
}
