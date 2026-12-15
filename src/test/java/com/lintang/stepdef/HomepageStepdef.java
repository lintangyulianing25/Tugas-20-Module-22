package com.lintang.stepdef;

import com.lintang.BaseTest;
import com.lintang.page.HomePage;
import io.cucumber.java.en.Then;

public class HomepageStepdef extends BaseTest {

    HomePage homePage;

    @Then("user is on homepage")
    public void userIsOnHomepage() {
        HomePage homePage = new HomePage(driver);
        homePage.validateOnHomePage();
    }
}
