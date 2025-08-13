package com.POM;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.baseclass.BaseClass;

public class PlaceOrderPage extends BaseClass {
	

	    public PlaceOrderPage() {
	        PageFactory.initElements(driver, this);
	    }
	
	public void placeOrderPageUrl() {
		setUp("http://localhost:8081/place_order");
	}
	
	public void fillOrderDetails(String name, String vegetable, int quantity) {
		
		WebElement element = driver.findElement(By.id("customerName"));
		element.sendKeys(name);
		//WebElement element1 = driver.findElement(By.id("vegetableName"));
		
		WebElement vegetableDropdown = driver.findElement(By.id("vegetableName"));

		// Create Select object
		Select select = new Select(vegetableDropdown);

		// Select by visible text
		select.selectByValue(vegetable);
		
		//element1.sendKeys(name);
		WebElement element2 = driver.findElement(By.id("quantity"));
		element2.sendKeys(String.valueOf(quantity));
		
	}
	
	public void clickPlaceOrderbutton() {
		WebElement element = driver.findElement(By.xpath("//*[@type='submit']"));
		element.click();
	}
	
	public void verfiySuccessMessage() throws InterruptedException {
		
		//Alert alert = driver.switchTo().alert();
		//String message = alert.getText();
		//System.out.println(message);
		//alert.accept();
		
		
		
		//driver.navigate().refresh();

		//driver.get(driver.getCurrentUrl());
		Thread.sleep(1000);

		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		//Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		

		// Now switch to alert
		//String message = alert.getText();
		//System.out.println("Popup message: " + message);
		//alert.accept();

		// Capture alert text
		//String message = alert.getText();
		//System.out.println("Popup message: " + message);

		// Click OK
		//alert.accept();
	}
	
	public void navigateToOrdersPage() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(@class,'view-orders-btn')]")));
		WebElement ele =driver.findElement(By.xpath("//*[contains(@class,'view-orders-btn')]"));
		ele.click();
		Thread.sleep(1000);
	}
	
	public void moveToBanner() throws InterruptedException {
		Thread.sleep(10000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement ele = driver.findElement(By.xpath("//*[contains(@class,'view-orders-btn')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		mouseHover("//*[contains(@id,'vegetableBanner')]");
	}
	
	public void verifyBannerStopped() {
		
		
	}
	
	
	public void verifyVegetablesDisplayed() {
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[contains(@class,'banner-content')]//span")));
		
		
		List<String> masterData = Arrays.asList("Tomato",
				 "Ladis Finger",
				 "Drumstick leaves",
				 "Fenugreek leaves",
				 "Potato",
				 "Carrot");
		
		List<WebElement> element = driver.findElements(By.xpath("//*[contains(@class,'banner-content')]//span"));
		
		List<String> grabbedData = new ArrayList<>();
		
		for(WebElement ele : element) {
			String text = ele.getText().trim();
			grabbedData.add(text);
		}
		System.out.println("Grabbed List :"+ grabbedData);
		List<String> cleanedList = grabbedData.stream().
				map(s->{ 
					int idx = s.indexOf(" ("); 
					
				    if(idx>0) {
				    	return s.substring(0,idx).trim();
				    }
				    else {
				    	return s.trim();
				    }
				
				
				}).filter(s-> s!=null&&!s.trim().isEmpty())
				.collect(Collectors.toList());
		
		
		System.out.println("Cleaned List :"+ cleanedList);
		for(String veg : cleanedList) {
			Assert.assertTrue(masterData.contains(veg));
		}
		//System.out.println("Grabbed List :"+ grabbedData);
		
	}
	
	
	

}
