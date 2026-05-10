Feature: Resume Builder
 
@smoke
Scenario: TC_001 Share Profile Link
Then User enter username
And User Enter password
And User Click on Login Button
And User clicks on Resume Builder
And User clicks on Share Profile icon
And User clicks on Copy Link
And User validates share profile link copied successfully
And User closes share popup

@smoke
Scenario: TC_002 Upload Resume

Then User enter username
And User Enter password
And User Click on Login Button
And User clicks on Resume Builder

And User uploads resume
And User validates resume upload success

@smoke
Scenario: TC_003 Publish Resume

Then User enter username
And User Enter password
And User Click on Login Button
And User clicks on Resume Builder

And User publishes resume
And User validates resume publish success

@smoke
Scenario: TC_004 Preview And Download Resume

Then User enter username
And User Enter password
And User Click on Login Button
And User clicks on Resume Builder

And User previews resume
And User validates resume download success