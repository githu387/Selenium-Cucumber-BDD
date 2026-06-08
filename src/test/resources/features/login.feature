Feature: Login Functionality

Scenario: Verify valid login

Given user launches application
When user enters valid username and password
Then user should login successfully

Scenario: Verify with invalid login
Given user launches application
When user enters invalid username and password
Then user should get validation massage


Scenario: Verify login with invalid username and valid password
Given user launches application
When user enters invalid username and valid password
Then user should get invalid username massage

Scenario: Verify login with valid username and invalid password
Given user launches application
When user enters valid username and invalid password
Then user should get invalid password massage

Scenario: Verify login with blank username and password
Given user launches application
When user keep blank username and password field
Then user should get invalid username and password massage



