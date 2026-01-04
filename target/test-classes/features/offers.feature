Feature: Apply offers

  Scenario Outline: Apply promo codes
    Given user is on booking summary page
    When user applies promo code "<promo>"
    Then discount should be applied "<status>"

    Examples:
      | promo      | status  |
      | BMS100     | success |
      | INVALID10  | failure |
