Feature: Validating the E2E Login Page

  @Login
  Scenario Outline: Validate the Login Page
    And I click on the internal signin button
    When I enter the "<userName>"
    And I click on SignIn button
    And I enter the password as "<password>"
    And I click on the SignIn button

    Examples:
      | userName | password   |
      | 91120418 | 4eaTB3@VOy |


  @Login
  Scenario Outline: Validate the Login Page
    And I click on the external signin button
    When I enter the "<userName>"
    And I click on the next button in ext login
    And I enter the password for external "<password>"
    And I click on the verify button in ext login
    And I click on the Send me an email button
    Then I enter the code
    And I click on the verify button in ext login


    Examples:
      | userName | password   |
      | flagqasaik@yopmail.com | Test@12345 |

