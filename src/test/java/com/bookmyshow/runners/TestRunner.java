package com.bookmyshow.runners;

import org.testng.annotations.DataProvider;

import com.bookmyshow.utils.ExcelUtils;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefinitions","hooks"},
        plugin = {"pretty","html:target/cucumber.html"}
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
    @DataProvider(name = "bookingData")
    public Object[][] getBookingData() {
        return ExcelUtils.getData(
            "src/test/resources/testdata/testdata.xlsx",
            "Booking"
        );
    }
}
