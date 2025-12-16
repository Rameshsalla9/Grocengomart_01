package Annotations;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class annotationbm {
	//@BeforeSuite
	//public void m1() {
		//System.out.println("This ths B.C");
	//}
	//@BeforeMethod
	//public void m2() {
	///	System.out.println("This ths Test1");
		@Test
		public void m511() {
			System.out.println("This ths Test2");
}
	@AfterMethod
	public void m3() {
		System.out.println("This ths Test2");
	}
	@BeforeMethod
	public void m4() {
		System.out.println("This ths A.C");
	}
	

}


