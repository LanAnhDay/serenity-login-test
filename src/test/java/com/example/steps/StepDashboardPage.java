package com.example.steps;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

public class StepDashboardPage extends PageObject {

    @Step("Course dashboard is displayed")
    public void verifyLoginSuccess() {
        withTimeoutOf(Duration.ofSeconds(5))
                .waitFor(ExpectedConditions.urlContains("course"));

        assertTrue(
                "Course is not displayed (URL is incorrect or not fully loaded)",
                getDriver().getCurrentUrl().contains("course")
        );
    }
}
