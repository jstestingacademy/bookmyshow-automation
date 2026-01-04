Feature: Payment processing

  Scenario: Successful payment
    Given user is on payment page
    When user pays using "UPI"
    Then booking should be confirmed

  Scenario: Failed payment
    Given user is on payment page
    When payment fails
    Then seats should be released
