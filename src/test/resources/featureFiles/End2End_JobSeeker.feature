Feature: user Login flow


Background:

  When user is on landing page
  Then Validate the Url
@smoke
Scenario: TC_001 Login and open User Profile
 
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And user Open Profile Page
