Feature: Android Notification
  Background:
    Given User is on Home Launcher

  Scenario: Verify Connected Wifi
    When User Open Android Notification
    Then Long press on icon Wifi
    When Tap a Wifi in the Wifi list
    Then Check if Wifi connected
    Then Forget Wifi
