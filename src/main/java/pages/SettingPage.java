package pages;

import keywords.GestureActions;
import org.openqa.selenium.By;

public class SettingPage extends BasePage{
    private By searchBox = By.xpath("//android.widget.LinearLayout[@resource-id=\"com.android.settings:id/search_action_bar\"]");
    private By BTN_Wifi = By.xpath("(//android.widget.RelativeLayout[@resource-id=\"com.android.settings:id/text_frame\"])[2]");

    GestureActions gestureActions = new GestureActions(driver);

    public boolean checkOnSetting(){
        return isDisplayed(searchBox);
    }

    public void clickInternetOpt(){
        click(BTN_Wifi);
    }

}
