Feature: Jobs module 

Background:

  When user is on landing page
  Then Validate the Url
@smoke
Scenario: TC_001 User open Job module
 
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  
  @smoke
  Scenario: TC_002 User search the jobs
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user search the job
  
  @smoke
  Scenario: TC_003 User Apply the job filters
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user search the job
  And user apply Job Fileters
  And user apply workmode filters
  And user apply skills filters
  And user apply Job Fileters 
  
  @smoke
  Scenario: TC_004 User apply sort filter
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user apply sort by recommended
  And user apply sort by reecent
  And user view Job Details
 
 @smoke
 Scenario: TC_005 User view the job details
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user view Job Details

 @smoke  
 Scenario: TC_006 User save the job
 
  Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user view Job Details
  And user Save job
  
  @smoke
 Scenario: TC_007 User share the job 
   Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user view Job Details
  And user share job
  
    @smokee
 Scenario: TC_008 User apply the job 
   Given User enter username
  When User Enter password
  Then User Click on Login Button
  And User open the job module
  And user view Job Details
  And user apply the job
  