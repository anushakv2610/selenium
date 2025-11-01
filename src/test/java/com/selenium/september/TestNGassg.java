package com.selenium.september;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGassg {
	@BeforeSuite //1
	void beforesuite() {
		System.out.println("before suite");
	}
	@BeforeTest//2
	void beforetest() {
		System.out.println(" before test");
	}
	@BeforeClass //3
	void beforeclass() {
		System.out.println(" before class");
	}
	@BeforeMethod //4 //7
	void beforemethod() {
		System.out.println(" before method");
	}
	@Test//5
	void test1() {
		System.out.println(" test annotation");
	}
	@AfterMethod//6 //9
	void AfterMethod() {
		System.out.println(" after method");
	}
	@Test//8
	void test2() {
		System.out.println("test anotation 2");
	}
	@AfterClass//10
	void Afterclass() {
		System.out.println(" after class");
	}
	@AfterTest//11
	void Aftertest() {
		System.out.println(" after test");
	}
	@AfterSuite//last
	void Aftersuite() {
		System.out.println(" after suite");
	}



}
