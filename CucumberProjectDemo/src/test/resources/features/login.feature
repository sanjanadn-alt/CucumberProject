
Feature: Login functionality

	Scenario: Successful login functionality
		Given the user is on login page
		When user enters valid userid and password
		And clicks on login button
		Then user should be navigated to the home page


	Scenario: Failed login with invalid credentials
		Given the user is on login page
		When user enters valid userid and password
		And clicks on login button
		Then the user is on login page
