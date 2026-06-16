package Testngpackage;

import org.testng.annotations.Test;

public class dependsonMethods {

	@Test 
	public void login() {
		System.out.println("I am login");
	}
	
	@Test (dependsOnMethods="login")
	public void dashboard() {
		System.out.println("I will work after login method");
	}
}
