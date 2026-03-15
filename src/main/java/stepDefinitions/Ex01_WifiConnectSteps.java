package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.*;

public class Ex01_WifiConnectSteps {
    SettingPage settingPage = new SettingPage();
    NetworkDetailPage networkDetailPage = new NetworkDetailPage();
    WifiPage wifiPage = new WifiPage();
    HomePage homePage = new HomePage();

    @Given("User opens phone")
    public void openPhone() {
        homePage.checkOnHomeLauncher();
    }

    @When("User Open Android Notification")
    public void verifyAndroidNotificationScreen() throws InterruptedException {
        homePage.swipeToNotification();
    }

    @Then("Long press on icon Wifi")
    public void longPressWifiIcon() {
        homePage.longPress();
    }


    @Then("Tap a Wifi in the Wifi list")
    public void tapWifiOpt() {
        wifiPage.tapWifiToConnect();
    }

    @When("Check if Wifi connected")
    public void verifyWifiConnected() {
        Assert.assertTrue(wifiPage.showWifiList());
    }


    @Then("Forget Wifi")
    public void forgetWifi() {
        wifiPage.forgetWifi();
        networkDetailPage.clickForget();
    }

}
