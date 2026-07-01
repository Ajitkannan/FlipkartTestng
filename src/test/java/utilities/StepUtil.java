package utilities;

import org.openqa.selenium.*;

public class StepUtil {

    public static void click(WebDriver driver, WebElement element, String stepName) {

        element.click();

        ScreenshotUtil.capture(driver, stepName);
    }

    public static void type(WebDriver driver, WebElement element, String value, String stepName) {

        element.sendKeys(value);

        ScreenshotUtil.capture(driver, stepName);
    }

    public static void openUrl(WebDriver driver, String url, String stepName) {

        driver.get(url);

        ScreenshotUtil.capture(driver, stepName);
    }
}