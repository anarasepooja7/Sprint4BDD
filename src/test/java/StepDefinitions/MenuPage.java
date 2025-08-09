package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.MenuPagePOM;
public class MenuPage {

    public WebDriver driver;
    public MenuPagePOM mp;
    @Given("Launch the manupage browser")
    public void launch_the_manupage_browser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        mp = new MenuPagePOM(driver);
    }
    @Given("user go to browser")
    public void user_go_to_browser() {
        driver.get("https://webapps.tekstac.com/SeleniumApp2/OrderFood/index.html");
    }

    @When("click on menupage button")
    public void click_on_menupage_button() {
        mp.menuclick();
    }

    @Then("click on item1")
    public void click_on_item1() {
        mp.item1Click();
    }
    @Then("Click on item2")
    public void click_on_item2() {
        mp.item2Click();
    }
}
