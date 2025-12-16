package Annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations01 {
	
	
	@BeforeSuite
	public void m1() {
		System.out.println("M1 is Executed");
	}
	@BeforeMethod
	public void m2() {
		System.out.println("M2 is Executed");
	}
	@BeforeTest
	public void m3() {
		System.out.println("M3 is Executed");
	}
	@BeforeClass
	public void m4() {
		System.out.println("M4 is Executed");
	}
	@Test
	public void m5() {
		System.out.println("M5 is Executed");
	}
	@AfterSuite
	public void m6() {
		System.out.println("M6 is Executed");
	}
	@AfterMethod
	public void m7() {
		System.out.println("M7 is Executed");
	}
	@AfterClass
	public void m8() {
		System.out.println("M8 is Executed");
	}
	@AfterTest
	public void m9() {
		System.out.println("M9 is Executed");
	}
	
//	public void m1() {
//		System.out.println("M1 is Executed");
//	}

}
	
		

