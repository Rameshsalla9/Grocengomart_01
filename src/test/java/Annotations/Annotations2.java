package Annotations;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotations2 {
	
	@BeforeSuite
	public void m1() {
		System.out.println("This ths B.C");
	}
	@Test
	public void m2() {
		System.out.println("This ths Test1");
	}
	@Test
	public void m3() {
		System.out.println("This ths Test2");
	}
	@AfterSuite
	public void m4() {
		System.out.println("This ths A.C");
	}
	
	@Test
	public void m5() {
		System.out.println("This ths Test2");
	}

}

