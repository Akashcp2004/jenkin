package com.demo.stepdefinitions;

import com.demo.pages.LoginPage;
import com.demo.utils.ExcelUtil;
import com.demo.hooks.Hooks;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    private WebDriver driver = Hooks.driver;
    private LoginPage loginPage;

    private String excelUsername;
    private String excelPassword;
    private String expectedResult;
    private String expectedFlashMessage;

    @Given("user launches the application")
    public void user_launches_the_application() {
        loginPage = new LoginPage(driver);
        loginPage.open("https://the-internet.herokuapp.com/login");
    }

    @When("user logs in using excel row {int}")
    public void user_logs_in_using_excel_row(Integer rowNumber) {

        ExcelUtil excel = new ExcelUtil("testdata/loginData.xlsx", "Sheet1");

        excelUsername = excel.getCellData(rowNumber, 0);
        excelPassword = excel.getCellData(rowNumber, 1);
        expectedResult = excel.getCellData(rowNumber, 2);
        expectedFlashMessage = excel.getCellData(rowNumber, 3);

        loginPage.enterUsername(excelUsername);
        loginPage.enterPassword(excelPassword);
        loginPage.clickLogin();
    }

    @Then("user should see expected result from excel")
    public void user_should_see_expected_result_from_excel() {

        String actualFlash = "";

        try {
            actualFlash = loginPage.getFlashMessage();
        } catch (Exception e) {
            Assert.fail("Flash message not found on screen for failure case!");
        }

        Assert.assertTrue(
            actualFlash.contains(expectedFlashMessage),
            "Expected: '" + expectedFlashMessage + "' but found: '" + actualFlash + "'"
        );
    }
    
}