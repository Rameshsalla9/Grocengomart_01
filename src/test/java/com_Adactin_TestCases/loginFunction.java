package com_Adactin_TestCases;

import org.testng.annotations.Test;


import com.Adactin_PageObjects.Login;

import com_Adactin_BaseClass.base_class;
 
public class loginFunction extends base_class{
	public Login lg;
	@Test
	public void loginTests() {
		lg = new Login(driver);
		lg.setuname(rb.getString("Uname"));
		log.info("this is success");
		lg.setpassword(rb.getString("password"));
		log.info("this is successfull");
		lg.clicklogin();
		log.info("this is successfull");
	}
}