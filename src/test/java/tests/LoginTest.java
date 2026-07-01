package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import driverfactory.DriverFactory;
import pages.LoginPage;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = DriverFactory.getDriver();

        driver.get("https://www.flipkart.com");
    }

    @Test
    public void verifyLoginPage() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.clickLogin();

        loginPage.enterMobileNumber("9876543210");

        loginPage.clickRequestOtp();

        System.out.println(
                "OTP request initiated successfully");
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}