package com.POM;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.baseclass.BaseClass;

public class ViewOrdersPage extends BaseClass {
	
	public ViewOrdersPage() {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id = "customerNameInput")
	WebElement customerNameInput;
	
	@FindBy(xpath = "//*[contains(text(),'Search Orders')]")
	WebElement searchOrder;
	
	@FindBy(id="ordersContainer")
	WebElement ordersContainer;
	
	@FindBy(xpath= "//*[contains(@id,'ordersContainer')]//tr//th")
	List<WebElement> headers; 


	public List<WebElement> getHeaders() {
		return headers;
	}

	public WebElement getSearchOrder() {
		return searchOrder;
	}

	public WebElement getCustomerNameInput() {
		return customerNameInput;
	}


	public WebElement getOrdersContainer() {
		return ordersContainer;
	}

	
	////Actual Method /////////
	///
	///
	public void viewOrderPageUrl() {
		setUp("http://localhost:8081/view_orders");
	}

	

	public void verfiyViewPageDisplayed() {
		
		WebElement input = driver.findElement(By.id("customerNameInput"));
		Assert.assertTrue(input.isDisplayed(),"Input box is displayed");
		String title = driver.getTitle();
		Assert.assertEquals("My Orders", title);
	}
	
	public void searchOrderForCustomer(String name) {
		
		WebElement input = driver.findElement(By.id("customerNameInput"));
		input.sendKeys(name);
		WebElement search = driver.findElement(By.xpath("//*[contains(text(),'Search Orders')]"));
		search.click();
		
	}
	
	public void verifyOrdersDetailsDisplayed() {
		
		List<WebElement> headerList = driver.findElements(By.xpath("//*[contains(@id,'ordersContainer')]//tr//th"));
		
		List<String> headerText = new ArrayList<>();
		
		for(WebElement element : headerList) {
			String text = element.getText().trim().replace("\u00A0", " ");
			headerText.add(text);
		}
		
		System.out.println("Header Text:"+headerText);
		Boolean flag = true;
		List<String> masterList = Arrays.asList("Order ID","Vegetable","Quantity (kg)","Total Amount (₹)","Order Time");
		
		for(String header : masterList) {
			
			if(!headerText.contains(header)) {
				flag = false;
			}
		}
		Assert.assertEquals(true, flag);
		Assert.assertTrue(getOrdersContainer().isDisplayed());
	}
	

}
