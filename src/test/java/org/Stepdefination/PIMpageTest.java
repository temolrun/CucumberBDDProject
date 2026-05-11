package org.Stepdefination;

import java.io.IOException;
import java.util.Properties;

import org.Resusablemethod.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PIMpageTest  extends Baseclass{

	public PIMpageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	static WebDriver driver;
	static Properties prop;
	@Given("user is in homepage and moved on PIM button")
	public void user_is_in_homepage_and_moved_on_PIM_button() throws IOException, InterruptedException {
		//driver.findElement(By.id("txtUsername")).sendKeys("admin123");
		WebElement username = driver.findElement(By.id(("txtUsername")));
		  username.sendKeys(prop.getProperty("username"));
		  WebElement pass = driver.findElement(By.id(("txtPassword")));
		  pass.sendKeys("admin123");
		  WebElement loginbutton = driver.findElement(By.name(("Submit")));
		  loginbutton.click();
		  WebElement pim = driver.findElement(By.xpath("//b[contains(text(),'PIM')]"));
		  Actions act = new Actions(driver);
		  act.moveToElement(pim).build().perform();
		  WebElement addemp = driver.findElement(By.linkText("Add Employee"));
		  addemp.click();
		  Thread.sleep(100);
		  if(driver.getCurrentUrl().contains("addEmployee")) {
			  System.out.println("addemployee page is displayed");
			  screenshot("addemployeepage");
		  }
		  else
		  {
			  System.out.println("add employee page is not displayed");
		  }
		  screenshot("PIM page");
	}

	@When("clicked on add employee and user entered details and click on save button")
	public void clicked_on_add_employee_and_user_entered_details_and_click_on_save_button() throws IOException{
		 WebElement firstname1 = driver.findElement(By.id("firstName"));
		  firstname1.sendKeys(prop.getProperty("firstname"));
		  WebElement lastname1 = driver.findElement(By.id("lastName"));
		  lastname1.sendKeys("lastname");
		  WebElement empid = driver.findElement(By.id("employeeId"));
		  empid.clear();
		  empid.sendKeys("2345634");
		  screenshot("employeedata given");
		  WebElement saveb = driver.findElement(By.id("btnSave"));
		  saveb.click();
		  screenshot("add employee");
}

	@Then("personal details page should be displayed")
	public void personal_detials_page_should_be_displayed() throws IOException
	{
		 //screenshot("personaldetails");
		  if(driver.getCurrentUrl().contains("PersonalDetails")) {
			  System.out.println("addemployee page is displayed");
			  screenshot("personaldetails");
		  }
		  else
		  {
			  System.out.println("add employee page is not displayed");
		  }
	}
}