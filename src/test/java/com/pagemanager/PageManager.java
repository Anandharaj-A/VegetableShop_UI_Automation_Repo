package com.pagemanager;

import com.POM.PlaceOrderPage;
import com.POM.ViewOrdersPage;
import com.baseclass.BaseClass;

public class PageManager extends BaseClass {
	//lazy initialization - creating the object only when needed.
	
	//It checks if placeorderPage is null.
	//If null, it creates a new PlaceOrderPage instance and assigns it.
	//If already created, it simply returns the existing instance.
	
	//The object is not created immediately.
	//Creation happens only when requested or accessed.
	
	//*************Efficiency: Avoids creating multiple instances of page objects.
	
	private static PageManager pageManager;
	
	private PageManager() {
		
	};
	
	//Singleton Design Pattern means:
		//“Ensure that a class has only one instance throughout the application and provide a global access point to it.”
	
	public static synchronized PageManager getPageManager() {
		
		if(pageManager==null) {
			pageManager = new PageManager();
		}
		return pageManager;
	}
	
	
	private PlaceOrderPage placeorderPage;
	private ViewOrdersPage viewordersPage;
	
	
	public PlaceOrderPage getPlaceorderPage() {
		return (placeorderPage==null)? placeorderPage = new PlaceOrderPage():placeorderPage;
	}
	public ViewOrdersPage getViewordersPage() {
		return (viewordersPage==null)? viewordersPage = new ViewOrdersPage():viewordersPage;
	}
	
	
	

}
