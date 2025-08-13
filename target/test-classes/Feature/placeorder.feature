Feature: Place order functionality

  @Sanity @Anand @id:1 @FirstRelease
  Scenario: To verify user able to place order with valid data scenario out
    Given I am on place order page
    When I add order details "Anjalai","Potato" and 1
    And I click on place order button
    Then I validate success message

   # Examples: 
    #  | name    | vegetable    | quantity |
    #  | Anjalai | Potato       |        1 |
    
      
   @Sanity @Anand @id:2 @FirstRelease
  Scenario: To verify user able to navigate to view orders page from place order page
    Given I am on place order page
    When I click on view orders button
    Then I validate view orders page displayed

   @Sanity @Anand @id:3 @FirstRelease
  Scenario: To verify user able to see spinning banner and stock vegetables displayed in place order page
    Given I am on place order page
    When I hover on spinning banner
    And I see the banner should stop on hover
    Then I validate displayed vegetables list on the banner
    