
Feature: SiguePay - Send Money Existing Customer - Desktop App

 @Sanity @Regression @smoke @DESKTOP @Dev @test @TestDesktop
 Scenario: Sample Desktop Test
  Given Enter "Username" in "AshwaniWeb"
  Given Enter "Password" in "s{2I7W-w"
  When Click on number "Login"
  When Click on number "OK"
  Given Enter "First Name" in "Test"
  When Click on number "Account Deposit"
  When Click on number "Cash"
  When Verify the result as "8"
#  When Click on Operator "Equals"
#  When Verify the result as "8"