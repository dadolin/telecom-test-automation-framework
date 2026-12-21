package com.seda.runners;

import io.cucumber.java.es.Cuando;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features",
        glue = "com.seda.stepdefs",
        plugin = {"pretty", "html:target/cucumber-reports/cucumber.html"},
        monochrome = true
)

public class CucumberRunner extends AbstractTestNGCucumberTests {
}
