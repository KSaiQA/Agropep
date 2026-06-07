Feature: Validating the Curator Flow

#  @curator
  Scenario: Curator Flow Document - Pending Approval
#    Precondition:
    When I login to the application as "Internal"
    And I click on the preferences close icon
    When I navigate to the "Upload content"
    When I navigate to the "Upload"
    And I wait for "3000" milliseconds
    And I select content upload as "Document"
    And I upload a file
    And I wait for "2000" milliseconds
    And I upload a thumbnail0
    And I wait for "2000" milliseconds
    And I click on the next button
    And I entered content title for document
    And I select visibility as "Internal"
    And I select the Subjects as "Automation Subject"
    And I select the Sectors as "PFNA"
    And I select the Countries as "Canada"
    And I select the Content Level as "2"
    And I click on the next button
    And I select Croptype as "Potato"
    And I entered keyword as "farming"
    And I click on the next button
    And I entered Document notes as "Automation Document Notes"
    And I entered Summary as "Automation Summary Notes"
    And I select Disclaimer as "Disclaimer 1"
    And I click on the Send for approval button
    And I wait for "3000" milliseconds
    And I should see the "You have successfully submitted the content" message
    And I wait for "2000" milliseconds

#    Curator Pending Approval - Approval Flow
    When I navigate to the "Curator"
#    When I navigate to the "Pending approvals" in curator
    And I search for content title for "document" curator
    And I click on the expand
    Then I should see all the details are displayed in curator in pending approval for "Document"
    And I wait for "2000" milliseconds
    And I click on the Edit and Publish button
    And I wait for "2000" milliseconds
    And I select the sme as "Jason"
    And I select the IPOwnership as "PepsiCo"
    And I select the varieties as "FL 2637"
    And I select the flesh color as "White"
    Then I should see the data has been prepopulated in curator pending approvals for "Document"
    And I update the corn type as "Oats" in curator
    And I upload the legal approval document
    And I click on the Open Item in curator
    And I should see the document opened in new tab
    And I switch back to the previous tab
    And I should see "File downloaded successfully" message
    And I wait for "3000" milliseconds
    And I click on the Approve button
    Then I should see the "Approver details " popup in the curator approval
    And I click on the Approve button in the popup
    And I wait for "3000" milliseconds
    Then I should see the "approved successfully!" in the pending approval curator

    #  Curator - Artifact History
    When I navigate to the "Curator"
    When I navigate to the "Artifact history" in curator
    And I search for content title for "document" curator
    And I click on the expand
    Then I should see all the details are displayed in curator in pending approval for "document"
    And I wait for "2000" milliseconds
    And I click on the Edit and Publish button
    Then I should see the data has been prepopulated in curator pending approvals for "document"
    And I click on the Decline button
    Then I should see the "Deny" popup in the curator decline
    And I enter the Rejection reason "Automation Rejection"
    And I click on the Deny button in the popup
    Then I should see the "denied successfully!" in the pending approval curator

  @curator
  Scenario: Curator Flow Link - Pending Approval
#    Precondition:
    When I login to the application as "Internal"
    When I navigate to the "Upload content"
    When I navigate to the "Upload"
    And I wait for "3000" milliseconds
    And I select content upload as "Link"
    And I upload a link as "https://www.fritolay.com/"
    And I upload a thumbnail
    And I wait for "2000" milliseconds
    And I click on the next button
    And I entered content title
    And I select visibility as "Internal"
    And I select the Subjects as "Automation Subject"
    And I select the Sectors as "PFNA"
    And I select the Countries as "Canada"
    And I select the Content Level as "2"
    And I click on the next button
    And I select Croptype as "Potato"
    And I entered keyword as "farming"
    And I click on the next button
    And I entered Document notes as "Automation Document Notes"
    And I entered Summary as "Automation Summary Notes"
    And I select Disclaimer as "Disclaimer 1"
    And I select the Language Translation as "Yes"
    And I select the Translation Language as "English"
    And I entered the Translation as "English Translation"
    And I click on the Send for approval button
    And I wait for "3000" milliseconds
    And I should see the "You have successfully submitted the content" message
    And I wait for "2000" milliseconds

#  Curator Rejection
    When I navigate to the "Curator"
    When I navigate to the "Pending approvals" in curator
    And I search for content title for "link" curator
    And I click on the expand
    Then I should see all the details are displayed in curator in pending approval for "link"
    And I wait for "2000" milliseconds
    And I click on the Edit and Publish button
    And I wait for "2000" milliseconds
    And I select the sme as "Jason"
    And I select the IPOwnership as "PepsiCo"
    And I select the varieties as "FL 2637"
    And I select the flesh color as "White"
    Then I should see the data has been prepopulated in curator pending approvals for "link"
    And I click on the Decline button
    Then I should see the "Deny" popup in the curator decline
    And I enter the Rejection reason "Automation Rejection"
    And I click on the Deny button in the popup
    And I wait for "5000" milliseconds
    Then I should see the "denied successfully!" in the pending approval curator
    And I wait for "2000" milliseconds

     #  Curator - Denied History
    When I navigate to the "Curator"
    When I navigate to the "Denied history" in curator
    And I search for content title for "link" curator
    And I click on edit link for denied content
    And I wait for "5000" milliseconds
    Then I should see all the details are displayed in curator in denied history for "link"
    And I wait for "2000" milliseconds
    And I click on the Open Item in curator
    And I should see the document opened in new tab
    And I switch back to the previous tab
    And I should see "Link opened" message



