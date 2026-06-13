
Feature: UNITE Complete Demo API,Web,Mobile,Desktop,Accessibility,Security and Performance


 @Sanity @Regression @smoke @production @Dev @API @test
Scenario Outline: Sample API Test
Given I have submit a SPQR request for "<EIRCODE>"
Then Responce should contains the Servey Required as "<Expected Responce>"
Examples:
 |EIRCODE  |Expected Responce|
 |WAG |WAG                |
 |WAG |WAG1                |

#@Sanity @Regression @smoke @production @Dev @API @test
#Scenario Outline: Sample API Test
#Given I have submit a SPQR request for "<EIRCODE>"
#Then Responce should contains the Servey Required as "<Expected Responce>"
#
#Examples:
# |EIRCODE  |Expected Responce|
# |WAG |WAG                |
# |WAG |WAG1                |
#
@Sanity @Regression @smoke @WEB @Dev @test
Scenario Outline: Sample Web Test
Given I am on the Homepage of Google
 And Scan the Page against Accessibility Complainces
When I enter the "<SearchKey>" into Search box
 And Scan the Page against Accessibility Complainces
When Click on Suggestion "<SuggestionOption>" from Suggestion list
 And Scan the Page against Accessibility Complainces
Then Verify that the Search result diplayed result as "<Link>"
 And Scan the Page against Accessibility Complainces
 @Chrome
Examples:
 | SearchKey | SuggestionOption| Link          |
 | Selenium  | selenium        |Selenium    |
 | Selenium  | selenium        |Selenium1    |
 @FireFox
 Examples:
  | SearchKey | SuggestionOption| Link          |
  | Selenium  | selenium        |Selenium    |
  | Selenium  | selenium        |Selenium1    |
#
#
 @Sanity @Regression @smoke @MOBILE @Dev @test1
 Scenario Outline: Sample Mobile Test
  Given Click on the Search Area
  When I enter the "<SearchKey>" into Search area
  When Verify the result displayed "<Expected>"

  Examples:
   | SearchKey | Expected|
   | Wiki  | Wiki        |
   | Wiki  | Wiki1        |
#
 @Sanity @Regression @smoke @DESKTOP @Dev @test
 Scenario: Sample Desktop Test
  Given Click on number "One"
  When Click on Operator "Plus"
  When Click on number "Seven"
  When Click on Operator "Equals"
  When Verify the result as "8"
#
 @Sanity @Regression @smoke @Dev @test @Performance
 Scenario: Sample Performance Test
  When Running the JMeter Performance Scripts
  Then Generate the Detailed Report
##
