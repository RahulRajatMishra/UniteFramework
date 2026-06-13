
Feature: SiguePay - Send Money Existing Customer - Web UI

 @Sanity @Regression @smoke @WEB
 Scenario Outline:: Transfer Money through SiguePay - Web for <Browser>
  Then "WebLogin" Page Getting Displayed in web
  Given I Enter "test10@sigue.com" into "UserName_Web" field in Web
  And I Enter "Test@1999" into "Password_Web" field in Web
  And I Clicked on "Login_Web" in web
  Then I Clicked on "Never" button
  #And I Scroll to skip the Offer Option
  And I Clicked on "Get Started" in web
  Given I selected First contact to send the money in web
  When I Enter "<Amount From Excel>" into "amountWeb" field in Web
  When I Clicked on "SendNow" in web
  And Select the Reasone for transfer
  Then "PaymentDisclosure" Page Getting Displayed in web
  Given I select the Confirmation check Box in web
  And I Clicked on "ConfirmWeb" in web

  Then Verify the success message in web
  And SiguePay reference number get generated in web

  @chrome
  Examples:
   |Amount From Excel|Browser|
   |1|Chrome                 |

  @firefox
  Examples:
   |Amount From Excel|Browser|
   |2|Firefox                 |

 @Sanity @Regression @smoke @WEB
 Scenario Outline:: Transfer Money through SiguePay - Web for <Browser>
  Then "WebLogin" Page Getting Displayed in web
  Given I Enter "test10@sigue.com" into "UserName_Web" field in Web
  And I Enter "Test@1999" into "Password_Web" field in Web
  And I Clicked on "Login_Web" in web
  Then I Clicked on "Never" button
  #And I Scroll to skip the Offer Option
  And I Clicked on "Get Started" in web
  Given I selected First contact to send the money in web
  When I Enter "<Amount From Excel>" into "amountWeb" field in Web
  When I Clicked on "SendNow" in web
  And Select the Reasone for transfer
  Then "PaymentDisclosure" Page Getting Displayed in web
  Given I select the Confirmation check Box in web
  And I Clicked on "ConfirmWeb" in web

  Then Verify the success message in web Failed case
  And SiguePay reference number get generated in web

  @chrome1
  Examples:
   |Amount From Excel|Browser|
   |4|Chrome                 |

  @firefox1
  Examples:
   |Amount From Excel|Browser|
   |5|Firefox                 |



