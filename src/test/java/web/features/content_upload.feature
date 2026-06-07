Feature: Validating the E2E Upload content Page

   #  Content Upload Document Scenario
  @uploadContent
  Scenario: Content Upload - Document Upload
    When I login to the application as "Internal"
    When I navigate to the "Upload content"
    When I navigate to the "Upload"
    And I wait for "3000" milliseconds
    And I select content upload as "Document"
    And I upload a file
    And I wait for "2000" milliseconds
    And I upload a thumbnail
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
    And I select the Language Translation as "Yes"
    And I select the Translation Language as "English"
    And I entered the Translation as "English Translation"
    And I click on the Send for approval button
    And I wait for "2000" milliseconds
    And I should see the "You have successfully submitted the content" message
    And I wait for "2000" milliseconds

#  Pending Approvals - Document Upload
    When I navigate to the "Upload content"
    When I navigate to the "History"
    And I wait for "3000" milliseconds
    And I search for content title for "document"
    And I click on the expand
    Then I should see all the details are displayed
    And I wait for "2000" milliseconds

#  Content Upload Link Scenarios
  @uploadContent
  Scenario: Content Upload - Link Upload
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
    And I wait for "2000" milliseconds
    And I should see the "You have successfully submitted the content" message
    And I wait for "2000" milliseconds

#  Pending Approvals - Document Link
    When I navigate to the "Upload content"
    When I navigate to the "History"
    And I wait for "3000" milliseconds
    And I search for content title for "link"
    And I click on the expand
    Then I should see all the details are displayed
    And I wait for "2000" milliseconds
