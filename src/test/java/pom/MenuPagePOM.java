package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuPagePOM {

	@FindBy(id="menu")
	public WebElement menu;
	
	
	@FindBy(id="v-pills-profile-tab")
	public WebElement item1;
	
	@FindBy(id="v-pills-messages-tab")
	public WebElement item2;
	
	public MenuPagePOM(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void menuclick() {
		menu.click();
	}
	public void item1Click() {
		item1.click();
	}
	
	public void item2Click() {
		item2.click();
	}
	
}
