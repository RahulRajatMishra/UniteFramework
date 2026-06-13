
Feature: SiguePay - Send Money Existing Customer - Mobile App

 @Sanity @Regression @smoke @MOBILE @SiguePay
 Scenario Outline: Transfer Money through SiguePay
#  Given "Splash" Page Getting Displayed
  When I Clicked on "Splash Login"
  Then "Login" Page Getting Displayed
  Given I Enter "test10@sigue.com" into "UserName" field
  And I Enter "Test@1999" into "Password" field
  And I Clicked on "Login"
#  Then I Clicked on No Thanks link
#  And I Scroll to skip the Offer Option
  And I Clicked on No Thanks
  Then "Recipient" Page Getting Displayed
  Given I selected First contact to send the money
  Then "Payment" Page Getting Displayed
  When I Enter "<Amount From Excel>" into "send money" field
  Then Money Calculated according to the Selected recipient country currency
  When I Clicked on "Send Now"
  Then Select and Save the Reason
  Then "Confirmation" Page Getting Displayed
  Then Verify below Details getting displayed
  |Other Transfer Fee|TransFer Taxes|Exchange Rate|Foreign Fees|Foreign Tax|
  |0.00 USD|0.00 USD|1 USD = 21.43 MXN|0.00 INR|0.00 MXN |
  Given I select the Confirmation check Box
  And I Clicked on "Confirm"
  Then Verify the success message
  And SiguePay reference number get generated

  Examples:
  |Amount From Excel|
  |0|

 @Sanity @Regression @smoke @MOBILE @SiguePay1
 Scenario Outline: Transfer Money through SiguePay
#  Given "Splash" Page Getting Displayed
  When I Clicked on "Splash Login"
  Then "Login" Page Getting Displayed
  Given I Enter "test10@sigue.com" into "UserName" field
  And I Enter "Test@1999" into "Password" field
  And I Clicked on "Login"
#  Then I Clicked on No Thanks link
#  And I Scroll to skip the Offer Option
  And I Clicked on No Thanks
  Then "Recipient" Page Getting Displayed
  Given I selected First contact to send the money
  Then "Payment" Page Getting Displayed
  When I Enter "<Amount From Excel>" into "send money" field
  Then Money Calculated according to the Selected recipient country currency
  When I Clicked on "Send Now"
  Then Select and Save the Reason
  Then "Confirmation" Page Getting Displayed
  Then Verify below Details getting displayed
   |Other Transfer Fee|TransFer Taxes|Exchange Rate|Foreign Fees|Foreign Tax|
   |0.00 USD|0.00 USD|1 USD = 21.43 MXN|0.00 INR|0.00 MXN |
  Given I select the Confirmation check Box
  And I Clicked on "Confirm"
  Then Verify the success message - Failed Case
  And SiguePay reference number get generated

  Examples:
   |Amount From Excel|
   |3|