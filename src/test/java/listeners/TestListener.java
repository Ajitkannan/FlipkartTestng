package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import driverfactory.DriverFactory;
import utilities.ScreenshotUtil;

public class TestListener
        implements ITestListener {

    @Override

    public void onTestFailure(
            ITestResult result) {

        ScreenshotUtil.capture(
                DriverFactory.getDriver(),
                result.getName());
    }
}