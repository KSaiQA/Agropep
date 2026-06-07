#Feature: Validating the Admin feature
#
#    #   Validation of Linked In
#    Then I validate linkedin link is opening in the new window
#
#    # Updating the Contact
#    # Data Prepopulate Check
#    And I click on the edit link
#    Then I should see the data has been prepopulated
#    And I update the existing SME with "<organization>"
#    And I click on the Save SME button
#    Then I validate sme contact updated in the grid with "<organization>"
#
#    # Removing the Contact
#    And I click on the edit link
#    And I removed the sme contact with "<name>"
#    Then I validate sme contact deleted from grid
#
#    Examples:
#      | name     | role         | organization | phoneNumber  | email | linkedIn                  |
#      | FritoLay | TestEngineer | PepsiCo      | (91)-3456789 | test  | https://www.linkedin.com/ |
#
##  @adminSubject
#  Scenario Outline: Add Subject, Update and Delete Subject
#    When I login to the application as "Internal"
#    When I navigate to the "Administration"
#    And I wait for "3000" milliseconds
#    And I select the "Subjects"
#
#    # create Subject
#    And I click on addSubject
#    And I enter new subject "<newSubjectName>"
#    And I click on save
#    Then I should see subject created successful
#
#    # update Subject
#    And I entered newly create subject
#    And I update subjectName "<updatedSubjectName>"
#    And I click on save
#    Then I should see the subject updated
#
#    # delete Subject
#    And I search for updated subject "<updatedSubjectName>"
#    And I click on removeSubject
##    And I select moveToArtifact as "AutomationMoveToArtifact"
##    And I click on confirm
##    Then I should see the subject deleted successful
#
#    Examples:
#      | newSubjectName | updatedSubjectName |
#      | Test           | Automation123      |
#
#  @adminInvitation
#  Scenario Outline: Send Internal Invitation
#    When I login to the application as "Internal"
#    When I navigate to the "Administration"
#    And I select the "Send invitation: internal users"
#    And I click on outside for remove dropdown
#    And I wait for "1000" milliseconds
#    And I enter the all internal details as "<First Name>" "<Last Name>" "<Email Address>"
#    And I click on the send invitation button in invitation
#    Then I should see the "Invitation sent successfully!" message in invitation page
#
#    Examples:
#      | First Name | Last Name | Email Address                          |
#      | FritoLay   | Ag        | mohan.gannarapu.contractor@pepsico.com |
#
#  @adminInvitation
#  Scenario Outline: Send External Invitation
#    When I login to the application as "Internal"
#    When I navigate to the "Administration"
#    And I select the "Send invitation: external partners"
#    And I click on outside for remove dropdown
#    And I wait for "1000" milliseconds
#    And I enter the all external details as "<First Name>" "<Last Name>" "<Email Address>" "<Company>" "<Country>" "<PepsiCoSponsorEmail>"
#    And I click on the send invitation button in invitation
#    Then I should see the "Invitation sent successfully!" message in invitation page
#    And I select the "Access: invitation history"
#    And I click on the search icon
#    And I wait for "1000" milliseconds
#    And I search for the emailId in the invitation history
#    And I wait for "1000" milliseconds
#    And I should see the emailId in the invitation history
#    And I should Invitation status has been "Sent" in the invitation history
#
#    Examples:
#      | First Name | Last Name | Email Address | Company | Country   | PepsiCoSponsorEmail                    |
#      | FritoLay   | Ag        | test          | PepsiCo | Argentina | mohan.gannarapu.contractor@pepsico.com |
#
#
#  @adminApps
#  Scenario Outline:  Add App Update and Delete App
#    When I login to the application as "Internal"
#    When I navigate to the "Administration"
#    And I wait for "3000" milliseconds
#    And I select the "Apps"
#
#    #add App
#    And I click on addApp
#    And I enter "<title>" "<link>"
#    And I upload a image
#    And I click on save
#    And I wait for "12000" milliseconds
#
#    #edit or update
#    And I click on titleName in grid
#    And I wait for "4000" milliseconds
#    And I update "<title>"
#    And I wait for "3000" milliseconds
#    And I click on save
#    And I wait for "10000" milliseconds
#
#    #remove
#    And I click on updated titleName in grid
#    And I wait for "4000" milliseconds
#    And I click on remove
#    And I wait for "4000" milliseconds
#    Then I should see "App Removed Successfully !" success message
#    And I wait for "4000" milliseconds
#
#    Examples:
#      | title | link                                    |
#      | Test  | https://fritolayag.qa.pepsico.com/admin |
#
#  @adminSpotlight
#  Scenario Outline: Add Spotlight Update and Delete Spotlight
#    When I login to the application as "Internal"
#    When I navigate to the "Administration"
#    And I wait for "3000" milliseconds
#    And I select the "In the spotlight"
#
#    #add content
#    And I click on addContent
#    And I wait for "3000" milliseconds
#  #  And I search for "<contentTitle>"
#  #  And I wait for "3000" milliseconds
#    And I select content
#    And I wait for "3000" milliseconds
#    And I click on addItem
#    And I wait for "3000" milliseconds
#    Then I should see "Item successfully added" success message
#    And I wait for "3000" milliseconds
#    And I click on pepsico logo
#    And I wait for "5000" milliseconds
#    And I click on next button
#    And I wait for "3000" milliseconds
#    And I validate content added in the spotlight"<contentTitle>"
#    And I wait for "3000" milliseconds
#
#
#    #replace content
#    When I navigate to the "Administration"
#    And I wait for "5000" milliseconds
#    And I click on replace button
#    And I wait for "5000" milliseconds
#    And I replace content
#    And I wait for "4000" milliseconds
#    And I click on usethisItem button
#    And I wait for "4000" milliseconds
#    And I click on replace
#    And I wait for "3000" milliseconds
#    Then I should see "Item successfully replaced" success message
#    And I wait for "3000" milliseconds
#    And I click on pepsico logo
#    And I wait for "5000" milliseconds
#    And I click on next button
#    And I wait for "3000" milliseconds
#    And I validate content replaced in the spotlight"<replaceContent>"
#    And I wait for "5000" milliseconds
#
#    #Remove content
#    When I navigate to the "Administration"
#    And I wait for "5000" milliseconds
#    And I click on the remove on content
#    And I wait for "3000" milliseconds
#    And I click on remove button
#    And I wait for "3000" milliseconds
#    Then I should see "Item successfully removed" success message
#    And I wait for "3000" milliseconds
#
#    Examples:
#      | contentTitle     | replaceContent         |
#      | Test Content Csv | Test Content Doc Pdf01 |