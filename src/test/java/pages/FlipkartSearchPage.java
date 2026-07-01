package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlipkartSearchPage {

    WebDriver driver;

    public FlipkartSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox =
            By.name("q");

    public void searchProduct(String product) {

        driver.findElement(searchBox)
                .sendKeys(product + "\n");
    }
}