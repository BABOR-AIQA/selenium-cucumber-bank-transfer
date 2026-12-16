Feature: Internal Account Transfers

  Scenario: Transfer funds from checking to savings
    Given the user is on the transfer funds page
    When they execute a transfer of "100" from "Checking" to "Savings"
    Then the "Savings" account balance should increase by "100"
