Feature: Turn off and on WiFi
  Scenario: Verify WiFi toggle
    Given User is on Home Launcher
    When Open Settings
    Then Check user open Settings
    And User open WiFi page
    Then User turn off WiFi
    And WiFi Status Is Off
    Then User turn on WiFi
    And WiFi Status Is On
