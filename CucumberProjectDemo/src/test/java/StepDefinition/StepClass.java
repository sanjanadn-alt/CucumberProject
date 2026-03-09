package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepClass {
	WebDriver driver;
	
	@Given("the user is on login page")
	public void the_user_is_on_login_page() {

	driver = new ChromeDriver();
	driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
	driver.manage().window().maximize();
	
	}

	@When("user enters valid userid and password")
	public void user_enters_valid_userid_and_password() {

	driver.findElement(By.id("login1")).sendKeys("userOne");
	driver.findElement(By.id("password")).sendKeys("passwordOne");
	
	}

	@When("clicks on login button")
	public void clicks_on_login_button() {

	driver.findElement(By.name("proceed")).click();
	
	}

	@Then("user should be navigated to the home page")
	public void user_should_be_navigated_to_the_home_page() {

	System.out.println(driver.getTitle().contains("Login"));
	driver.quit();
	
	}

	
	
}
