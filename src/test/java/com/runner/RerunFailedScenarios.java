package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions( features = "@target/rerun.txt", 
glue = "com.StepImplementations",
plugin = {"pretty", "html:target/cucumber-rerun-report.html"} )


public class RerunFailedScenarios {

}
