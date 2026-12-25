Feature: Log in and browse search results

  @smoke
  Scenario: A user logs in and sees hotels and holidays
    Given the user is on the login screen
    When the user logs in with valid details
    Then the All tab is selected
    And both a hotel and a holiday are listed

  @smoke
  Scenario: Tabs filter the search results
    Given the user has logged in
    When the user opens the Hotels tab
    Then the first listing is the expected hotel
    When the user opens the Holidays tab
    Then the first listing is the expected holiday
    When the user opens the All tab
    Then both a hotel and a holiday are listed

  @regression
  Scenario: A listing shows its booking details
    Given the user has logged in
    When the user opens the Hotels tab
    Then the first listing shows name, destination, rating, board type and price

  @regression
  Scenario: Mandatory fields block the login
    Given the user is on the login screen
    When the user submits the form
    Then all three fields show the required error
    When the user enters a username and password
    And the user submits the form
    Then only the date of birth shows the required error

  @smoke
  Scenario: The password can be shown and hidden again
    Given the user is on the login screen
    When the user enters a password
    Then the password is masked
    When the user taps the password visibility button
    Then the password is visible
    When the user taps the password visibility button
    Then the password is masked
