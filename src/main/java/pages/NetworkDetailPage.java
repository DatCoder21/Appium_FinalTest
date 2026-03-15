package pages;

import org.openqa.selenium.By;

public class NetworkDetailPage extends BasePage {
    private By BNT_Trash = By.xpath("//android.widget.Button[@resource-id=\"com.android.settings:id/button1\"]");
    private By BNT_Back = By.xpath("//android.widget.ImageButton[@content-desc=\"Navigate up\"]");

    public void clickForget() {
        click(BNT_Trash);
    }

    public void clickBack() {
        click(BNT_Back);
    }
}
