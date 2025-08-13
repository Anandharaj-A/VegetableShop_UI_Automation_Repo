package com.StepImplementations;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.POM.PlaceOrderPage;
import com.baseclass.BaseClass;
import com.pagemanager.PageManager;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BaseClass {
     
	//PlaceOrderPage pom;
	@Before
	public void beforeScenario() {
	    getDriver("chrome");
	}


	@After
	public void afterScenario(Scenario scenario) {
	    if (driver != null) {
	        try {
	            if (scenario.isFailed()) {
	                // Capture screenshot as bytes
	                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	                
	                // Attach screenshot to Cucumber report
	                scenario.attach(screenshot, "image/png", "Failed Screenshot - " + scenario.getName());
	            }
	        } catch (Exception e) {
	            System.err.println("Screenshot capture failed for scenario: " + scenario.getName());
	            e.printStackTrace();
	        } finally {
	            driver.close();
	            //driver = null;
	        }
	    }
	}



}
