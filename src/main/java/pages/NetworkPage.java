package pages;

import org.openqa.selenium.By;

public class NetworkPage extends BasePage{
    private By BNT_Wifi = By.xpath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.android.settings:id/recycler_view\"]/android.widget.LinearLayout[1]/android.widget.RelativeLayout");

    public void clickWifiOtp(){
        click(BNT_Wifi);
    }

}
