package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions( features = "src\\test\\resources\\Feature",
glue = "com.StepImplementations" ,
tags = "@viewpage", 
plugin = {"pretty", "html:target/cucumber-reports.html",
		"json:target/cucumber.json",
        "rerun:target/rerun.txt"} )

public class Runner {

}
