package com.example.definitions;

import com.example.steps.StepDashboardPage;
import com.example.steps.StepLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;

public class LoginPageDefinitions {
    @Steps
    StepLoginPage loginSteps;

    @Steps
    StepDashboardPage dashboardSteps;

    @Given("User navigates to Login page from Home page")
    public void userNavigatesToLoginPage() {
        loginSteps.openHomePage();
        loginSteps.navigateToLoginPage();
    }

    @When("User logs in with username {string} and password {string}")
    public void userLogsIn(String username, String password) {
        loginSteps.inputUserName(username);
        loginSteps.inputPassword(password);
        loginSteps.clickLogin();
    }

    @Then("Course page should be displayed")
    public void verifyCoursePageDisplayed() {
        dashboardSteps.verifyLoginSuccess();
    }

    @Then("Error message {string} should be displayed")
    public void verifyErrorMessage(String expected) {
        Assert.assertEquals(expected, loginSteps.getErrorMessage(expected));
    }
}
