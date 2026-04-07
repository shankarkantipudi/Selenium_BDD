Feature: Login to Orange HRM website

  Scenario Outline: Check login is successful with valid credentials
    Given Browser is open
    And user is on login page
    When user enters "<username>" and "<password>"
    And user clicks on login button
    Then user should be on Homepage

    Examples:
      | username | password |
    | Admin         |   admin123       |

