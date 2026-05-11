package org.Stepdefination;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.Resusablemethod.Baseclass;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginpageTest extends Baseclass{
	//package com.stackroute.automation.cucumber;
static WebDriver driver;
	

	// Step - Definition - This should have the implementation of the Scenarios mentioned in
	// the Feature file
	//public class LoginStepDefinition {
		
		private Baseclass base;
		
		public LoginpageTest(Baseclass base) throws IOException {
		super();
		this.base = base;
		// TODO Auto-generated constructor stub
	}

		@Given("the user in Orangehrms login page")
		public void the_userinloginpage() throws IOException {
			init();
			screenshot("loginpage");
		}

		@When("an invalid username is entered")
		public void innvalidusernameisentered() {
			driver.findElement(By.id("txtUsername")).sendKeys("apple");
		}

		@When("the password is entered")
		public void passwordisentered() {
			driver.findElement(By.id("txtPassword")).sendKeys("admin123");
		}
			
			@When("the login button is clicked")
		public void the_loginbuttonisclicked() {
			driver.findElement(By.id("btnLogin")).click();
		}

		@Then("Invalid credentials message should be displayed")
		public void invalidcredentialsmessageshouldbedisplayed() {
		   WebElement errormsg = driver.findElement(By.id("spanMessage"));
		   assertEquals(errormsg.getText(),"Invalid credentials");
		}

		@Given("the user already in login page")
		public void useralreadyinlogin_page() {
			driver.findElement(By.id("txtUsername")).clear();
		}

		
		@When("n valid username is entered")
		public void validusernameisentered() {
			driver.findElement(By.id("txtUsername")).sendKeys("Admin");	}

		@When("the valid password is entered")
		public void validpasswordisentered() {
			driver.findElement(By.id("txtUsername")).sendKeys("admin123");
		}

		@When("the login button is clicked")
		public void loginbuttonisclicked(){
			driver.findElement(By.name("Submit")).click();
		}
		@Then("home page should be displayed")
		public void homepageshouldbedisplayed() throws IOException {
			   WebElement wmsg= driver.findElement(By.linkText("Welcome Admin"));
			  Assert.assertTrue(wmsg.isDisplayed());
			  screenshot("homepage");
			  //
			   //closebrowser();
		}

}
	
	
	