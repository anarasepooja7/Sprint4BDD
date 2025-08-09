Feature: Orderfood functionality

Background: 
Given Launch the orderfood app

Scenario:
Given go to orderfood app
When user click on order button
Then user select Food item
And user select want special item
And user select delivery type
And user select delivery area
And user enter quantity
Then click on submit button 
And close the browser.