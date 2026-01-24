package testpages;

import org.testng.annotations.Test;

import baseUtil.BaseClass;

public class EnrollNowPageTest extends BaseClass {

	@Test
	public void enroll_now_with_automation_test() {

		enroll.login_website();
		enroll.navigate_to_automation_enroll();
		enroll.fillup_all_fields_of_enroll_form();
	}

	@Test
	public void validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");

		enroll.last_name_validation();
		enroll.last_name_validation();
		enroll.profession_validation();
		enroll.course_validation();
	}
	@Test
	public void first_name_validation_test() throws InterruptedException {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.last_name_validation();
	}

	

	@Test
	public void last_name_validation_test() throws InterruptedException {

		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
	    enroll.last_name_validation();

	}

	@Test
	public void i_am_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.profession_validation();

	}

	@Test
	public void course_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.course_validation();

	}

	@Test
	public void phone_number_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.phone_number_validation();

	}

	@Test
	public void email_address_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.email_validation();

	}

	@Test
	public void password_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.password_validation();

	}

	@Test
	public void gender_validation_test(){
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.gender_validation();

	}

	@Test
	public void choose_personal_image_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
	    enroll.choose_personal_image_validation();

	}

	@Test
	public void choose_photo_id_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.choose_photo_id_validation();

	}

	@Test
	public void date_of_birth_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.date_Of_birth_validation();

	}

	@Test
	public void home_address_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.home_address_line1_validation();
		enroll.home_address_line2_validation();

	}

	@Test
	public void city_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.city_validation();

	}

	@Test
	public void state_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.state_validation();

	}

	@Test
	public void zip_code_validation_test(){
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
	    enroll.zip_code_validation();

	}

	@Test
	public void immigration_status_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.immigration_status_validation();

	}

	@Test
	public void date_of_arrival_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.date_of_arrival_validation();

	}

	@Test
	public void emergency_contact_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.emergency_contact_validation();

	}

	@Test
	public void know_about_us_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.know_about_us_validation();

	}

	@Test
	public void higher_education_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
	    enroll.higher_education_validation();

	}

	@Test
	public void oringin_of_country_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.origin_of_country_validation();

	}

	@Test
	public void primary_language_validation_test()  {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
	    enroll.primary_language_validation();
	}

	@Test
	public void signature_validation_test()  {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
	    enroll.signature_validation();

	}

	@Test
	public void double_click_validation_test()  {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
	    enroll.use_of_double_click_action();

	}



	@Test
	public void right_click_back_cancel_validation_test()  {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.right_click_back_cancel_validation();

	}

	@Test
	public void right_click_back_ok_validation_test()  {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.right_click_back_ok_validation();

	}

	@Test
	public void right_click_cancel_ok_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
		enroll.right_click_cancel_ok_validation();

	}

	@Test
	public void right_click_cancel_2_validation_test() {
		driver.get("https://enthrallit.com/course/dashboard/enrolls/");
        enroll.right_clickcancel_2_validation();

	}

	}

