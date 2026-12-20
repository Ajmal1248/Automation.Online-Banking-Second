@Function @Smoke @Regression
Feature: Account function test
Background:
Given Open browser
And Go to application
When Need Login with valid credential
And Go to Account page

#Account Table
@Positive @TC_No
Scenario Outline: As a user of smartech Online banking, validate account table

Then Table display or not
And Validate test data match with "<Account Number>","<Account Type>","<Balance>"
Examples:
	|Account Number |Account Type|Balance|
	|1234567890|Sarower Ahmmed (Personal)| $10,000.00|
	|0987654321|SmartTech Bussiness Acount|$3500.00|
@Negative @TC_No
Scenario Outline: As a user of smartech Online banking, validate account table

Then Table display or not
And Validate test data not match with "<Account Number>","<Account Type>","<Balance>"
Examples:
	|Account Number |Account Type|Balance|
	|12345890|Adam  (Personal)| $13,000.00|
	|09874321|Jhon Bussiness Acount|$6000.00|

#Detail staement
@Positive @TC_No
Scenario Outline:As a user of smartech Online banking, validate Detail statements

Then Detail staement display or not
Then Validate data match with "<Income>","<Expenses>"
Examples:
|Income|Expenses|
|2000|330|

@Negative @TC_No
Scenario Outline:As a user of smartech Online banking, validate Detail statements

Then Detail staement display or not
Then Validate data not match with "<Income>","<Expenses>"
Examples:
|Income|Expenses|
|4000|930|

# Monthly Statements

@Positive @TC_no
Scenario Outline: Verify that the user can view monthly statements with correct balances

Then Verify that monthly statements are displayed
And Verify the monthly statement details for "<Month>", "<Year>", and "<Amount>"

Examples:
    | Month | Year | Amount |
    | June  | 2023 | 2000   |
    | May   | 2023 | 1500   |
    | April | 2023 | 1000   |


@Negative @TC_no
Scenario Outline: Verify that the system identifies incorrect monthly statement balances

Then Verify that monthly statements are displayed
And Verify that the monthly statement details do not match "<Month>", "<Year>", and "<Amount>"

Examples:
    | Month   | Year | Amount |
    | June    | 2023 | 1000   |
    | March   | 2023 | 1400   |
    | January | 2023 | 1100   |


# Yearly Statements

@Positive @TC_no
Scenario Outline: Verify that the user can view yearly statements with correct balances

Then Verify that yearly statements are displayed
And Verify the yearly statement details for "<Year>" and "<Amount>"

Examples:
    | Year | Amount |
    | 2023 | 2000   |
    | 2022 | 1000   |
    | 2021 | 500    |


@Negative @TC_no
Scenario Outline: Verify that the system identifies incorrect yearly statement balances

Then Verify that yearly statements are displayed
And Verify that the yearly statement details do not match "<Year>" and "<Amount>"

Examples:
    | Year | Amount |
    | 2024 | 3000   |
    | 2023 | 2000   |
    | 2022 | 600    |