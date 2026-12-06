Feature: Account Creation and Account Login

  @CreateAccount
  Scenario: Verify that user is able to create an account in Mayors website
    Given User is on landing page
    When User click on My Account
    And User clicks on create an account button
    And User gives necessary details
    | Kaustubh |
    | Sharma   |
    | sharma.kaustubh.1818@gmail.com |
    | Kaus@1100                     |
    Then User clicks on Create Account button

  @LoginUser
  Scenario: Verify that user is able to login with valid credentials
    Given User is on landing page
    When User click on My Account
    And User passed valid email "sharma.kaustubh.1818+testing@gmail.com" and password "Kaus@1234"
    Then User logs in to the website

  @LoginUser @ProductSearch
  Scenario Outline: Verify that user is able to login with valid credentials and search for different watches
    Given User is on landing page
    When User click on My Account
    And User passed valid email "sharma.kaustubh.1818+testing@gmail.com" and password "Kaus@1234"
    And User logs in to the website
    And User click on search bar and type "<Watch>"
    Examples:
    | Watch |
    | Casio |
    | Chanel |

