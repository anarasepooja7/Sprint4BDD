package hooks;



import io.cucumber.java.Before;
import io.cucumber.java.After;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericslib.ReadDataFromPropertyFile;

public class Hooks {

    public static WebDriver driver;
    ReadDataFromPropertyFile propertyfile=new ReadDataFromPropertyFile();
    @Before
    public void setup() throws FileNotFoundException, IOException {
        driver = new ChromeDriver(); 
      
        driver.get(propertyfile.getData("url"));
	    driver.manage().window().maximize();
    }

//    @After
//    public void closeApp() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
}
