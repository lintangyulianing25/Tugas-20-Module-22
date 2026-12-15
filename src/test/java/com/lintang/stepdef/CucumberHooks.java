package com.lintang.stepdef;

import com.lintang.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import static java.sql.DriverManager.getDriver;

public class CucumberHooks extends BaseTest {

    @Before
    public void beforeTest() {
        getDriver();
//        driver = WebDriverManager.chromedriver().create();
    }

    @After
    public void afterTest() {
        driver.close();
    }
}
