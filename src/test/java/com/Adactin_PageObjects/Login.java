package com.Adactin_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
public class Login {

	public static WebDriver driver;

	public Login(WebDriver dr) {

		this.driver=dr;

		PageFactory.initElements(dr, this);

	}

	@FindBy(id="username")

	WebElement  EnterUname;

	@FindBy(id="password")

	WebElement Enterpassword;

	@FindBy(xpath="//*[@id='login']")

	WebElement loginbutton;


	public void setuname(String Uname) {

		EnterUname.sendKeys(Uname);

	}

	public void setpassword(String password) {

		Enterpassword.sendKeys(password);

	}

	public void clicklogin() {

		loginbutton.click();

	}

}

 