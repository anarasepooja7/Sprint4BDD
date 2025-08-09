package testrunner;

import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@Test
@CucumberOptions(
		features="C:\\Users\\RS\\eclipse-workspace\\OrderFoodDeliveryBDD\\src\\test\\resources\\ContactUs.feature",
		glue={"StepDefinitions","hooks"})
public class ContactUsRunner extends AbstractTestNGCucumberTests  {

}
