Feature: Login

  Scenario: Login using valid email and password
    Given user is on login page
    And user input username with ""
    And user inut password with ""
    When user click login button
    Then user is on homepage