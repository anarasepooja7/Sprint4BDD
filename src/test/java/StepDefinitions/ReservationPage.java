package StepDefinitions;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import genericslib.ReadDataFromPropertyFile;
import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.ReservationPagePOM;

public class ReservationPage {
	WebDriver driver;
	 
	 public ReservationPage() {
	        this.driver = Hooks.driver; 
	    }
	public ReservationPagePOM rp;
	
	ReadDataFromPropertyFile propertyfile=new ReadDataFromPropertyFile();
	@Given("go to reservation page")
	public void go_to_reservation_page() throws FileNotFoundException, IOException {
	    driver.get(propertyfile.getData("url"));
	    driver.manage().window().maximize();
	      rp=new ReservationPagePOM(driver);
	}

	@When("user click on reservation button")
	public void user_click_on_reservation_button() {
	    rp.rbtn();
	}
	
	@When("user enters his name")
	public void user_enters_his_name() throws FileNotFoundException, IOException {
		 rp.nameP(propertyfile.getData("name"));
	}
	
	@When("user enters email")
	public void user_enters_email() throws FileNotFoundException, IOException {
	    rp.emailP(propertyfile.getData("email"));
	}

	@When("user enters number")
	public void user_enters_number() throws FileNotFoundException, IOException {
	   rp.phone(propertyfile.getData("mobNo"));
	}

	@When("user enters time")
	public void user_enters_time() throws FileNotFoundException, IOException {
	    rp.time(propertyfile.getData("time"));
	}

	@When("user enters date")
	public void user_enters_date() throws FileNotFoundException, IOException {
	   rp.date(propertyfile.getData("date"));
	}

	@When("select persons")
	public void select_persons() throws FileNotFoundException, IOException {
	  rp.selectP(propertyfile.getData("persons"));
	}

	@Then("click on book table")
	public void click_on_book_table() {
	   rp.bookTable();
	}



}
