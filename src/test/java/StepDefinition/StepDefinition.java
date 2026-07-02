package StepDefinition;

import java.util.List;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition
{
	WebDriver driver=new ChromeDriver();
	@Before
	public void beforeTest()
	{
		System.out.println("This is before test");
	}
	@After
	public void afterTest()
	{
		System.out.println("This is after test");
	}
	
	@Before("@sanity")
	public void beforeSanity()
	{
		System.out.println("This is before sanity");
	}
	
	@After("@sanity")
	public void afterSanity()
	{
		System.out.println("This is after sanity");
	}
	
	@Before("@smoke")
	public void beforeSmoke()
	{
		System.out.println("This is before smoke");
	}
	
	@After("@smoke")
	public void afterSmoke()
	{
		System.out.println("This is after smoke");
	}
	
	@Given("user opens the browser url of facebook")
	public void user_opens_the_browser_url_of_facebook() 
	{
		System.out.println("Website opened");
	}

	@Given("user enters the username")
	public void user_enters_the_username() 
	{
	    System.out.println("Username entered");
	}

	@Given("user enters the password")
	public void user_enters_the_password() 
	{
		System.out.println("Password entered");
	}

	@When("user clicks on login button of facebook")
	public void user_clicks_on_login_button_of_facebook() 
	{
		System.out.println("Clicked on Login button");
	}

	@Then("user lands into the Homepage of the application")
	public void user_lands_into_the_homepage_of_the_application() 
	{
	    System.out.println("Landed on homepage");
	}
	
	@When("the entered credentials are wrong")
	public void the_entered_credentials_are_wrong() 
	{
		System.out.println("Entered credentials are wrong");
	}

	@Then("an error message will be displayed on the loginpage")
	public void an_error_message_will_be_displayed_on_the_loginpage() 
	{
	    System.out.println("Error thrown on webpage");
	}
	
	@Given("user enters the username as {string}")
	public void user_enters_the_username_as(String username) 
	{
	    System.out.println("Parameterized username entered");
	}

	@Given("user enters the password as {string}")
	public void user_enters_the_password_as(String password) 
	{
		System.out.println("Parameterized password entered");
	}
	
	@Given("user opens the browser url of amazon")
	public void user_opens_the_browser_url_of_amazon()
	{
	    System.out.println("Amazon login page opened");
	}

	@Given("user enters the username for amazon as {string}")
	public void user_enters_the_username_for_amazon_as(String username) 
	{
	    System.out.println("Username Entered");
	}

	@Given("user enters the password for amazon as {string}")
	public void user_enters_the_password_for_amazon_as(String password)
	{
	    System.out.println("Password Entered");
	}

	@When("user clicks on login button of amazon")
	public void user_clicks_on_login_button_of_amazon()
	{
	    System.out.println("Login button Clicked");
	}

	@Then("user will be navigated to amazon homepage")
	public void user_will_be_navigated_to_amazon_homepage()
	{
	    System.out.println("Navigated to homepage");
	}

	@Then("user enters product as {string} in search box")
	public void user_enters_product_as_in_search_box(String string)
	{
	    System.out.println("Product searched");
	}

	@Then("user hits enter button")
	public void user_hits_enter_button() 
	{
	    System.out.println("Enter Clicked");
	}

	@Then("all list of {string} will be displayed")
	public void all_list_of_will_be_displayed(String string)
	{
	    System.out.println("Products displayed");
	}
	
	@Then("user searched reebok shoe and add that to cart")
	public void user_searched_reebok_shoe_and_add_that_to_cart()
	{
		System.out.println("User searched shoe");
	}

	@Then("user searched titan watch and add that to cart")
	public void user_searched_titan_watch_and_add_that_to_cart()
	{
		System.out.println("User searched watch");
	}

	@Then("user searched apple iphone and add that to cart")
	public void user_searched_apple_iphone_and_add_that_to_cart() 
	{
		System.out.println("User searched iphone");
	}

	@Then("user searched puma tshirt and add that to cart")
	public void user_searched_puma_tshirt_and_add_that_to_cart() 
	{
	    System.out.println("User searched tshirt");
	}

	@Then("user removes one product and now count of product is {int}")
	public void user_removes_one_product_and_now_count_of_product_is(Integer int1)
	{
	    System.out.println("Validate count as 2");
	}

	@Then("user removes one more product and now count of product is {int}")
	public void user_removes_one_more_product_and_now_count_of_product_is(Integer int1) 
	{
	    System.out.println("Validate cound as 1");
	}
	
	@Given("user logins into guru99 demo page")
	public void user_logins_into_guru99_demo_page() 
	{
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
	}

	@Given("user enters the below details")
	public void user_enters_the_below_details(io.cucumber.datatable.DataTable userData) 
	{
		List<List<String>> li=userData.asLists(String.class);
	    driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys(li.get(1).get(0));
	    driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys(li.get(1).get(1));
	    driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys(li.get(1).get(2));
	    driver.findElement(By.xpath("//input[@type='email']")).sendKeys(li.get(1).get(3));
	    driver.findElement(By.xpath("//input[@type='tel']")).sendKeys(li.get(1).get(4));
	}

}
