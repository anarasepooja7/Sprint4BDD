package StepDefinitions;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import hooks.Hooks;
import io.cucumber.java.en.Then;
	import io.cucumber.java.en.When;

	public class ContactUsPage {
		 WebDriver driver;
		 
		 public ContactUsPage() {
		        this.driver = Hooks.driver; 
		    }
		 
		@When("User click on ContactUs button")
		public void user_click_on_contact_us_button() {
			
			driver.findElement(By.id("contactus")).click();
		}
		@Then("user enters name")
		public void user_enters_name() {
		    driver.findElement(By.name("Name")).sendKeys("Pooja");;
		}
		@Then("user enters subject")
		public void user_enters_subject() {
		    driver.findElement(By.name("Subject")).sendKeys("Maths");
		}
		@Then("user enters enail")
		public void user_enters_enail() {
		   driver.findElement(By.name("Email")).sendKeys("pooja7@gmail.com");;
		}

		@Then("user enters message")
		public void user_enters_message() {
		    driver.findElement(By.name("Message")).sendKeys("Wonderful");;
		}
		@Then("click on Contactsubmit button")
		public void click_on_contactsubmit_button() {
		    driver.findElement(By.xpath("//button[text()='Submit']")).click();
		}

	}


