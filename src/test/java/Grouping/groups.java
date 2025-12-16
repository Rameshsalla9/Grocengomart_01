package Grouping;

import org.testng.annotations.*;

public class groups {
	
	@Test(priority=1, groups= {"smoke","regression"})
	public void LoginWithUsername() {
		System.out.println("This is LoginWithUsername");
	}
	
	@Test(priority=2, groups= {"smoke"})
	public void LoginWithEmail() {
		System.out.println("This is LoginWithEmail");
	}
	@Test(priority=3, groups= {"regression"})
	public void LoginWithPhoneNo() {
	System.out.println("This is LoginWithPhoneNo");
	}
	
	@Test(priority=4, groups= {"smoke","regression"})
	public void LoginWithGoogle() {
		System.out.println("This is LoginWithGoogle");
	}
	
	@Test(priority=5, groups= {"smoke"})
	public void LoginWithFacebook() {
		System.out.println("This is LoginWithFacebook");
	}
}
