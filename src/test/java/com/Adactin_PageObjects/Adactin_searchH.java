package com.Adactin_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Adactin_searchH {
	
//	 1) constructor
	
	public WebDriver driver;
	public Select sc;
	public Adactin_searchH(WebDriver dr) {
		this.driver=dr;
		PageFactory.initElements(dr, this);
	}

	
	
//	identify the Element
	@FindBy(id="location")
	WebElement LocationDrp;
	
	@FindBy(id="room_nos")
	WebElement noOfrooms;
	
	@FindBy(id="datepick_in")
	WebElement datecheckIn;
	
	@FindBy(xpath="//*[@id='datepick_out']")
	WebElement datecheckout;
	
	@FindBy(id="adult_room")
	WebElement AdultPRoom;
	
	@FindBy(id="Submit")
	WebElement searchbtn;
	
	
	
//	Actions
	public void setlocation() {
		sc = new Select(LocationDrp);
		sc.selectByIndex(3);
		
	}
	
	public void setnoOfrooms() {
		sc = new Select(noOfrooms);
		sc.selectByIndex(2);
		
	}
	
	public void setdatecheckIn() {
		datecheckIn.sendKeys("27/11/2025");
		
	}
	
	public void setdatecheckout() {
		datecheckout.sendKeys("29/11/2025");
		
	}
	
	public void setAdultPRoom() {
		sc = new Select(AdultPRoom);
		sc.selectByIndex(2);
		
	}
	
	public void clicksearchbtn() {
		searchbtn.click();
		
	}
	
}
