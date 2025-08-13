package com.StepImplementations;

import com.POM.PlaceOrderPage;
import com.baseclass.BaseClass;
import com.pagemanager.PageManager;

import io.cucumber.java.en.*;

public class PlaceOrderSteps extends BaseClass{
	//PageManager pom = new PageManager();
	PageManager pom = PageManager.getPageManager();
	
	//PlaceOrderPage pom1 = pom.getPlaceorderPage();
	
	@Given ("I am on place order page")
	public void amOnPlaceOrderPage() {
		pom.getPlaceorderPage().placeOrderPageUrl();
	}
    @When ("I add order details {string},{string} and {int}")
    public void addOrderDetails(String name, String vegetable, int quantity){
    	
    	pom.getPlaceorderPage().fillOrderDetails(name, vegetable, quantity);
    }
    	
    @When ("I click on place order button")
    
    public void clickPlaceOrderBtn() {
    	
    	pom.getPlaceorderPage().clickPlaceOrderbutton();
    }
    @Then ("I validate success message")
    public void validateSuccessMessage() throws InterruptedException {
    	pom.getPlaceorderPage().verfiySuccessMessage();
    	//pom.getPlaceorderPage().navigateToOrdersPage();
    }
    
    @Then("I hover on spinning banner")
    public void hoverToBanner() throws InterruptedException {
    	pom.getPlaceorderPage().moveToBanner();
    	
    }
    @Then("I see the banner should stop on hover")
    public void verfiyBannerStopOnHover() {
    	
    }
    @Then("I validate displayed vegetables list on the banner")
    public void verifyDisplayedVegetables() {
    	
    	pom.getPlaceorderPage().verifyVegetablesDisplayed();
    }

	
	
	
	
	

}
