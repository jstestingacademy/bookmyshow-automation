Feature: Movie ticket booking

  Scenario Outline: Book movie ticket end to end
    Given user opens BookMyShow application
    When user selects city "<city>"
    And user selects movie "<movie>"
    And user selects show "<show>"
    And user selects seats "<seatCount>"
    Then booking summary should be displayed

    Examples:
      | city   | movie     | show   | seatCount |
      | Mumbai | Avatar 2  | 7:30PM | 2         |
