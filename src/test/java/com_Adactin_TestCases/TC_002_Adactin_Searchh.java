package com_Adactin_TestCases;

import org.testng.annotations.Test;

import com.Adactin_PageObjects.Adactin_searchH;

public class TC_002_Adactin_Searchh extends TC_001_LoginFunctionality{
//	public Adactin_Login al;
	public Adactin_searchH sh;
	@Test
	public void searchHotel() {
//		
//		al = new Adactin_Login(driver);
//		al.setUsername(rb.getString("Uname"));
//		al.setPassword(rb.getString("Pass"));
//		al.loginclick();
//		
		
		sh = new Adactin_searchH(driver);
		sh.setlocation();
//		System.out.println("Location has set");
		log.info("Location is fixed");
		sh.setnoOfrooms();
//		System.out.println("no of rooms are fixed");
		log.info("no of rooms are fixed");
		sh.setdatecheckIn();
//		System.out.println("check in date has fixed");
		log.info("check in date has fixed");
		sh.setdatecheckout();
//		System.out.println("check out date has fixed");
		log.info("check out date has fixed");
		sh.setAdultPRoom();
		System.out.println("adult per Room has fixed");
		log.info("adult per Room has fixed");
		sh.clicksearchbtn();
		log.info("Search button is clicked successfully!..");
	}

}



