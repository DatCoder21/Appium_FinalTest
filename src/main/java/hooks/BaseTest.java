package hooks;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;
import driver.DriverManager;
import java.time.Duration;

public class BaseTest {

    public static AndroidDriver driver;

    @Before
    public void setup() throws Exception {

        DesiredCapabilities dc = new DesiredCapabilities();

        dc.setCapability("appium:automationName", "UiAutomator2");
        dc.setCapability("platformName", "Android");
        dc.setCapability("appium:udid", "emulator-5554");

        dc.setCapability("appium:appPackage", "com.google.android.apps.nexuslauncher");
        dc.setCapability("appium:appActivity", "com.google.android.apps.nexuslauncher.NexusLauncherActivity");

        dc.setCapability("appium:noReset", true);
        dc.setCapability("appium:autoGrantPermissions", true);

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723/"),
                dc
        );
        DriverManager.setDriver(driver);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot)
                    DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }

        DriverManager.getDriver().quit();
    }
}