package org.TestRunner;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"/home/ubuntu/Desktop/Cucumber/src/test/java/org/Features"},
		glue= {"/home/ubuntu/Desktop/Cucumber/src/test/java/org/Stepdefination"},
	tags="@login",
		plugin= {"pretty","json: reports/login.json"}
	
		)

public class TestRunnerclass {
	
}
