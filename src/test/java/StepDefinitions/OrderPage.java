package StepDefinitions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrderPage {
	public WebDriver driver;
	@Given("Launch the orderfood app")
	public void launch_the_orderfood_app() {
	   driver=new ChromeDriver();
	   driver.manage().window().maximize();
	}

	@Given("go to orderfood app")
	public void go_to_orderfood_app() {
	   driver.get("https://webapps.tekstac.com/SeleniumApp2/OrderFood/index.html");
	}

	@When("user click on order button")
	public void user_click_on_order_button() {
	   driver.findElement(By.id("order")).click();
	}

	@Then("user select Food item")
	public void user_select_food_item() {
	   WebElement ele=driver.findElement(By.id("food_item"));
	   
	   Select s=new Select(ele);
	   s.selectByVisibleText("Spring Roll");
	}

	@Then("user select want special item")
	public void user_select_want_special_item() {
		 WebElement ele=driver.findElement(By.id("special_item"));
		   
		   Select s=new Select(ele);
		   s.selectByIndex(0);
	}

	@Then("user select delivery type")
	public void user_select_delivery_type() {
		WebElement ele=driver.findElement(By.id("delivery_type"));
		   
		   Select s=new Select(ele);
		   s.selectByVisibleText("Self-PickUp"); 
	}

	@Then("user select delivery area")
	public void user_select_delivery_area() {
		WebElement ele=driver.findElement(By.id("delivery_area"));
		   
		   Select s=new Select(ele);
		   s.selectByVisibleText("Nungambakkam");
	}

	@Then("user enter quantity")
	public void user_enter_quantity() {
	    driver.findElement(By.id("food_quantity")).sendKeys("2");
	}

	@Then("click on submit button")
	public void click_on_submit_button() {
	   driver.findElement(By.id("submitBtn")).click();
	}

	@Then("close the browser.")
	public void close_the_browser() {
	   driver.close();
	}

}



