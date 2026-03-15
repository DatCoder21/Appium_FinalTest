package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WifiPage extends BasePage {
    private By BTN_OnOff = By.xpath("//android.widget.Switch[@resource-id=\"com.android.settings:id/switchWidget\"]");
    private By AndroidWifi = By.xpath("//android.widget.LinearLayout[@content-desc=\"AndroidWifi,Connected,Wifi signal full.,Open network\"]");
    private By BTN_BanhRang = By.xpath("(//android.widget.ImageView[@content-desc=\"Settings\"])[2]");
    private By wifiList = By.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"AndroidWifi\"]");
    private By wifiOpt = By.xpath("//android.widget.LinearLayout[@content-desc=\"AndroidWifi,Wifi signal full.,Open network\"]/android.widget.RelativeLayout");
    private final By wifiToggle = By.xpath("//android.widget.Switch[@resource-id=\"com.android.settings:id/switchWidget\"]");
    private final By BTN_Switch = By.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.android.settings:id/recycler_view\"]/android.widget.LinearLayout[4]");

    public boolean showWifiList() {
        return isDisplayed(wifiList);
    }

//    // Wifi List
//    private By wifiList(String wifiName) {
//        return By.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text='"
//                + wifiName + "']");
//    }
//
//    public boolean isWifiListDisPlay (String wifiName) {
//        List<WebElement> elements = driver.findElements(wifiList(wifiName));
//        return !elements.isEmpty() && elements.get(0).isDisplayed();
//    }

    public void tapWifi() {
        if(isWifiOn()) click(BTN_Switch);
    }

    public void tapWifiToConnect(){
        click(wifiOpt);
    }

    public boolean isWifiOff() {
        return driver.findElement(wifiToggle)
                .getAttribute("checked")
                .equals("false");
    }

    public boolean isWifiOn() {
        return driver.findElement(wifiToggle)
                .getAttribute("checked")
                .equals("true");
    }



    public void forgetWifi() {
        if (isWifiOn()) {
            click(BTN_BanhRang);
        }
    }


}


//public void clickSwitchBTN() {
//    driver.findElement(BTN_Switch).click();
//}

