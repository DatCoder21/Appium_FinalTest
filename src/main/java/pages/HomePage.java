package pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import keywords.GestureActions;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    GestureActions gestureActions = new GestureActions(driver);
    private By settingApp = By.xpath("//android.widget.TextView[@content-desc=\"Predicted app: Settings\"]");

    public void checkOnHomeLauncher() {
        driver.pressKey(new KeyEvent(AndroidKey.HOME));
    }

    public void swipeToNotification() throws InterruptedException {
        gestureActions.swipeByPercent(0.5, 0, 0.5, 1, 1000);
        Thread.sleep(1000);
    }

    public void longPress() {
        gestureActions.longPressByPercent(0.2, 0.1, 1000);
    }

    public void openSetting() {
        click(settingApp);
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    public void backUntilElementVisible(By locator, AndroidDriver driver) {
        while (true) {
            try {
                if (driver.findElement(locator).isDisplayed()) {
                    return;
                }
            } catch (Exception ignored) {
            }
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
        }
    }
}