package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import driverfactory.DriverFactory;
import pages.FlipkartSearchPage;

public class FlipkartSearchTest {

	WebDriver driver;

	@BeforeMethod
	public void setup() {

		driver = DriverFactory.getDriver();

		driver.get("https://www.flipkart.com");
	}

	@Test
	public void searchMobile() {

		FlipkartSearchPage searchPage = new FlipkartSearchPage(driver);

		searchPage.searchProduct("iPhone 16");
System.out.println("driver.getTitle()"+ driver.getTitle());
		//Assert.assertTrue(driver.getTitle().contains("IPhone"));
	}

	@AfterMethod
	public void tearDown() {

		DriverFactory.quitDriver();
	}
}