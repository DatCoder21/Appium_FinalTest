package driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class DriverManager {

    private static AndroidDriver driver;

    public static void setDriver(AndroidDriver driverInstance) {
        driver = driverInstance;
    }

    public static AndroidDriver getDriver() {
        return driver;
    }
}
