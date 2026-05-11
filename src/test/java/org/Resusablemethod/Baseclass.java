package org.Resusablemethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

//import org.Stepdefination.hooks;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Baseclass {
	  
	 public static WebDriver driver;
  
	// static WebDriver driver;
		static Properties prop;
		
		public Baseclass() throws IOException {
			  prop = new Properties();
			  FileInputStream  f = new FileInputStream("/home/ubuntu/Desktop/site/config/configuration.properties");
		  prop.load(f);
		  }

	  
	  public static void init() {
		  String browsername = prop.getProperty("browser");
		  if(browsername.equals("chrome")) {
			  System.setProperty("webdriver.chrome.driver", "/home/ubuntu/Desktop/chromedriver");
		      driver = new ChromeDriver();
		  }
		  else {
			  System.out.println("no browser is there");
		  }
		  driver.manage().window().maximize();
		  driver.get(prop.getProperty("url"));
	  }
	  
	  
	  
	 
	  public static String screenshot(String name) throws IOException
	  {
		  File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		  FileUtils.copyFile(source, new File("/home/ubuntu/Desktop/site/screenshots/"+name+".png"));
	  return name;

	  }


	@AfterClass
	public void closebrowser()
	{
		
		driver.close();
		
	}
	}

