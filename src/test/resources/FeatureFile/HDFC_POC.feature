
Feature: SiguePay - Send Money Existing Customer - Mobile App

 @Sanity @Regression @smoke @MOBILE @SiguePay
 Scenario: Transfer Money through SiguePay
  Given Launch the Application
  Then Login into Application with "Hdfcnumber" and "Password"
  Then Verify Logged in Page
  Then Add Credit Card with Last digits as "Number"

