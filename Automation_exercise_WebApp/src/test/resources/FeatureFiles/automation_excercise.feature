Feature: Automation exercise website platform's features

 Scenario: Complete user registration flow with account creation and deletion

	
  Given I am on home page
		When I click on Signup button
		Then I verify New User Signup is visible
		When I enter name 'John Rogan' and email address 'john.asdas@example.com'
		And I click Signup button
		Then I verify that ENTER ACCOUNT INFORMATION is visible
		When I fill details for New user account
      | Name          | John Rogan        |
      | Email         | john.asdas@example.com |
      | Password      | asdasdasd@ss123 	|
      | birthDay		  | 10      					|
      | birthMonth    | July       	      |
      | birthyear     | 1995              |      
      | First name    | John              |
      | Last name     | Rogan             |
      | Company       | Example Corp      |
      | Address       | 123 Main Street   |
      | Address2      | Apt 4B            |
      | Country       | United States     |
      | State         | New York          |
      | City          | New York          |
      | Zipcode       | 10001             |
      | Mobile Number | +12125551234      |
		And I click Create Account button
		Then I verify that ACCOUNT CREATED! is visible
		When I click Continue button
		Then I verify that Logged in as 'John Rogan' is visible
		When I click Delete Account button
		Then I verify that ACCOUNT DELETED! is visible and click Continue button


 Scenario: Login User with correct email and password
    Given I am on home page 
    When I click on Signup button
    Then I verify Login to account is visible
    When I enter correct 'shankd123@gmail.com' and 'Shanky@56'
    And I click login button
    Then I verify that Logged in as 'Shashank' is visible and logout


  Scenario: Login User with incorrect email and password
    Given I am on home page 
    When I click on Signup button
    Then I verify Login to account is visible
    When I enter incorrect 'shraddha123@gmail.com' and 'shradanky@56'
    And I click login button
    Then I verify error message is visible  
    

 Scenario: Register User with existing email
    Given I am on home page
    When I click on Signup button
    Then I verify New User Signup is visible
    When I enter 'Shashank' and 'shraddhadangi123@gmail.com'
    And I click Signup button
    Then I verify error Email Address already exist!
    

   Scenario: Verify All Products and product detail page
    Given I am on home page
    When I click on Products button
    Then I verify ALL PRODUCTS page is visible
    When I click on View Product of first product
    Then I have landed to product detail page
    And I verify product details
    
   Scenario: Verify Subscription in home page
  	Given I am on home page
    When I scroll down to footer on home page
    Then I verify text SUBSCRIPTION
    When I enter email address 'shraddha123@gmail.com' and click arrow button
    Then I verify success message is visible
    
   Scenario: Verify Subscription in Cart page
    Given I am on home page
    When I click Cart button
    And I scroll down to footer on Cart Page
    Then I verify text SUBSCRIPTION on Cart Page
    When I enter email address 'shraddha123@gmail.com' and click arrow button on Cart Page
    Then I verify success message is visible on Cart Page

  Scenario: Add Products in Cart
    Given I am on home page
    When I click on Products button
    And I hover over first product and click Add to cart
    And I click Continue Shopping button
    And I hover over second product and click Add to cart
    And I click View Cart button
    Then I verify details of products
    
    
  Scenario: Place Order: Register while Checkout
    Given I am on home page
    When I add products to cart
    And I click Cart button
    When I click Proceed To Checkout
    And I click Register button
    And I fill all details in Signup and create account
    	| Name          | Maya Jay			       |
      | Email         | maya.jay@example.com |
      | Password      | mayaJayP@ss123 		|
      | birthDay		  | 10      					|
      | birthMonth    | July       	      |
      | birthyear     | 1995              |      
      | First name    | John              |
      | Last name     | Doe               |
      | Company       | Example Corp      |
      | Address       | 123 Main Street   |
      | Address2      | Apt 4B            |
      | Country       | United States     |
      | State         | New York          |
      | City          | New York          |
      | Zipcode       | 10001             |
      | Mobile Number | +12125551234      |
    Then I verify account is created and continue, verify Logged in as 'Maya Jay'
    When I click Cart button
    And I click Proceed To Checkout
    Then I verify Address Details and Review Your Order
    When I enter description 'Require Size Excel' and click Place Order
    And I enter payment details: 'maya', '45623', '456', '10', '2031'
    And I click Pay and Confirm Order button
    Then I verify order Placed and Click on Continue
    When I click Delete Account button
		Then I verify that ACCOUNT DELETED! is visible and click Continue button


 Scenario: Verify Contact Us form

	Given I am on home page
	When I Click on Contact Us button
  Then I verify GET IN TOUCH is visible
 	When I  Enter 'Sandy', 'sandy@gmail.com', 'order issue' and 'my order is delayed'
  And I Click Submit button
  And I Click OK button
 	Then I  Verify success message Success! is displayed
	When I Click Home button
	Then I verify that landed to home page successfully