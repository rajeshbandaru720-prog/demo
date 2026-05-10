Feature: Jobs module 

Background:

  When user is on landing page
  Then Validate the Url
@jobss
Scenario: TC_001 Login and open  Profile
 
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user search the job
  And user apply Job Fileters
  And user apply workmode filters
  And user apply skills filters
  And user apply Job Fileters
  And user apply sort by recommended
  And user apply sort by reecent
  And user view Job Details
  @jobs
Scenario: TC_002 Login and open  Profile
 
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user view Job Details
  And user Save job
  And user share job
  