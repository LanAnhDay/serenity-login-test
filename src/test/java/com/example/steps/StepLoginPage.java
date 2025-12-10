package com.example.steps;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.Step;
import org.openqa.selenium.By;

public class StepLoginPage extends PageObject {

    private By navLoginButton = By.xpath("//button[contains(text(),'Đăng nhập')] | //a[contains(@href, '/login')]");
    private By usernameInput = By.xpath("//label[contains(text(),'Tên đăng nhập')]/following-sibling::input");
    private By passwordInput = By.xpath("//label[contains(text(),'Mật khẩu')]/following-sibling::div//input[@type='password']");
    private By loginButton = By.xpath("//button[@type='submit' and contains(text(),'Đăng nhập')]");
    private By errorMessage1    = By.xpath("//*[contains(text(),'Invalid') or contains(text(),'Vui lòng nhập đầy đủ thông tin.')]");
    private By errorMessage2   = By.xpath("//*[contains(text(),'Invalid') or contains(text(),'Thông tin đăng nhập không chính xác.')]");
    private By errorMessage3    = By.xpath("//*[contains(text(),'Invalid') or contains(text(),'Tên đăng nhập hoặc email không tồn tại.')]");

    @Step("Open Home page")
    public void openHomePage() {
        open();
        getDriver().manage().window().maximize();
    }

    @Step("Navigate to Login page from Home page")
    public void navigateToLoginPage() {
        find(navLoginButton).waitUntilClickable().click();
    }

    @Step("Enter username: {0}")
    public void inputUserName(String username) {
        find(usernameInput).clear();
        find(usernameInput).type(username);
    }

    @Step("Enter password")
    public void inputPassword(String password) {
        find(passwordInput).clear();
        find(passwordInput).type(password);
    }

    @Step("Click Login button")
    public void clickLogin() {
        find(loginButton).click();
    }

    @Step("Get error message for: {0}")
    public String getErrorMessage(String expectedMessage) {
        By targetLocator;
        if (expectedMessage.contains("Vui lòng nhập đầy đủ thông tin")) {
            targetLocator = errorMessage1;
        } else if (expectedMessage.contains("Thông tin đăng nhập không chính xác")) {
            targetLocator = errorMessage2;
        } else {
            targetLocator = errorMessage3;
        }
        return find(targetLocator).getText();
    }
}
