package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import pages.NetworkPage;
import pages.SettingPage;
import pages.WifiPage;

public class Ex02_WifiStatusSteps {
    SettingPage settingPage = new SettingPage();
    NetworkPage networkPage = new NetworkPage();
    WifiPage wifiPage = new WifiPage();
    HomePage homePage = new HomePage();

    @Given("User is on Home Launcher")
    public void openPhone() {
        homePage.checkOnHomeLauncher();
    }

    @When("Open Settings")
    public void openSettingScreen() {
        homePage.openSetting();
    }

    @When("Check user open Settings")
    public void verifySettingScreen() {
        Assert.assertTrue(settingPage.checkOnSetting());
    }

    @Then("User open WiFi page")
    public void goToSettings() {
        settingPage.clickInternetOpt();
        networkPage.clickWifiOtp();
    }

    @Then("User turn off WiFi")
    public void switchToTurnOffWifi() {
        wifiPage.tapWifi();
    }

    @Then("WiFi Status Is Off")
    public void checkStatusTurnOffWifi() {
        Assert.assertTrue(wifiPage.isWifiOff());
    }


    @Then("User turn on WiFi")
    public void switchToTurnOnWifi() {
        wifiPage.tapWifi();
        Assert.assertFalse(wifiPage.isWifiOn());
    }

    @Then("WiFi Status Is On")
    public void checkStatusTurnOnWifi() {
        Assert.assertFalse(wifiPage.isWifiOn());
    }

}
