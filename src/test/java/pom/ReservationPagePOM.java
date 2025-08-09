package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ReservationPagePOM {
    
	@FindBy(xpath="//a[text()='Reservation']")
	private WebElement rbutton;
	 @FindBy(id="name")
	 private WebElement nameP;
	 
	 
	 @FindBy(id="email")
	 private WebElement emailP;
	 
	 @FindBy(id="phone")
	 private WebElement mobNumber;
	 
	 
	 @FindBy(id="date")
	 private WebElement Date;
	 
	 @FindBy(id="time")
	 private WebElement Time;
	 
	 @FindBy(id="person")
	 private WebElement person;
	 
	 @FindBy(id="submit")
	 private WebElement bookTable;
	 
	 
	 public ReservationPagePOM(WebDriver driver) {
		 PageFactory.initElements( driver,this);
	 }
	 
	 public void rbtn() {
		 rbutton.click();
	 }
	 public void nameP(String name1) {
		 nameP.sendKeys(name1);
	 }
	 
	 public void emailP(String email1) {
		 emailP.sendKeys(email1);
	 }
	 
	 public void phone(String phone1) {
		 mobNumber.sendKeys(phone1);
	 }
	 
	 public void date(String date1) {
		 Date.sendKeys(date1);
	 }
	 
	 public void time(String  time1) {
		 Time.sendKeys(time1);
	 }
	 
	 public void selectP(String text) {
		 Select s=new Select(person);
		 s.selectByVisibleText(text);
	 }
	 public void bookTable() {
		 bookTable.click();
	 }
}
