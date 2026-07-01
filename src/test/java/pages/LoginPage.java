package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    
    
    By loginButtonHome =
            By.xpath("//a[contains(@title,'Login')]");

    By mobileNumber = 
    		 By.xpath("//*[@Class='c3Bd2c yXUQVt']");
   // By.xpath("//*[@Class='c3Bd2c yXUQVt']");
    //        By.xpath("//input[contains(@class,'r4vIwl')]");
  //*[@Class='c3Bd2c yXUQVt']

    By requestOtpButton =
            By.xpath("//button[contains(.,'Request OTP')]");

    // Actions

    public void clickLogin() {
        //driver.findElement(loginButtonHome);
     //   driver.findElement(loginButtonHome).click();
        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));
        WebElement element = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@role='button']")));
		element.click();        

        WebElement loginBtn =
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//a[contains(@title,'Login')]")));

        loginBtn.click();
    }

    public void enterMobileNumber(String mobile) {
        driver.findElement(mobileNumber).sendKeys(mobile);
    }

    public void clickRequestOtp() {
        driver.findElement(requestOtpButton).click();
    }

	
}