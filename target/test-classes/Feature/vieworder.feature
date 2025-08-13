#Background: List of steps run before each of the scenarios
@tag
Feature: View Order Page Fucntionality

  @viewpage @Anand @id:1 @SecondRelease
  Scenario Outline: To verify user able to view their orders with many users
    Given I am on view order page
    When I enter username "<name>" to search
    Then I verify orders list displayed for the user

    Examples: 
      | name    |
      | Anand   |
      | Anjalai |
      | Mahath  |

  @Sanity @Anand @id:2 @FirstRelease @Smoke
  Scenario: To verify user able to view orders in view orders page
    Given I am on view order page
    #When I click on view orders button
    And I enter username "Anand" to search
    #And I validate view orders page displayed
    Then I verify orders list displayed for the user
