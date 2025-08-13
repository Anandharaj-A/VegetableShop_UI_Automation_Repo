package com.StepImplementations;

import com.pagemanager.PageManager;

import io.cucumber.java.en.*;

public class ViewOrdersSteps {
	
	PageManager pom = PageManager.getPageManager();
	
	@When("I am on view order page")
	public void amOnViewOrderPage() {
		pom.getViewordersPage().viewOrderPageUrl();
	}
	@When("I click on view orders button")
	public void clickViewOrderButton() throws InterruptedException {
		pom.getPlaceorderPage().navigateToOrdersPage();
	}
    @Then("I validate view orders page displayed")
    public void validateViewOrderPage() {
    	pom.getViewordersPage().verfiyViewPageDisplayed();
    }
    
    @Then("I enter username {string} to search")
    public void searchForOrder(String name) {
    	pom.getViewordersPage().searchOrderForCustomer(name);
    }
    @Then("I verify orders list displayed for the user")
    public void verifyOrderListDisplayed() {
    	pom.getViewordersPage().verifyOrdersDetailsDisplayed();
    }

}
