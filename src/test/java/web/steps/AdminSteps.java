//package web.steps;
//
//import web.pages.AdminPage;
//import web.pages.CommonActionPage;
//import io.cucumber.datatable.DataTable;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.testng.Assert;
//
//import java.util.List;
//
//public class AdminSteps {
//
//    CommonActionPage commonActionPage = new CommonActionPage();
//    AdminPage adminPage = new AdminPage();
//    String fullName;
//    String orgUpdatedValue;
//    String emailUpdatedValue;
//    String subjectFullName;
//    String titleName;
//    String updatedTitleName;
//
//    @And("I select the {string}")
//    public void iSelectThe(String adminType) {
//        commonActionPage.selectTheAdministrationType(adminType);
//    }
//
//    @And("I add the New SME with {string}, {string}, {string}, {string}, {string} and {string}")
//    public void iAddTheNewSMEWithAnd(String name, String role, String org, String phoneNumber, String emailAddress, String linkedInLink) {
//        fullName = name + commonActionPage.randomInteger();
//        System.out.println("Fullname: " + fullName);
//        adminPage.enterName(fullName);
//        adminPage.enteRole(role);
//        adminPage.enterOrganization(org);
//        emailUpdatedValue = emailAddress + commonActionPage.randomInteger() + "@mail.com";
//        System.out.println("emailUpdatedValue: " + emailUpdatedValue);
//        adminPage.enterEmail(emailUpdatedValue);
//        adminPage.enterPhoneNumber(phoneNumber);
//        adminPage.enterLinkedIn(linkedInLink);
//    }
//
//    @When("I click on the Add SME button")
//    public void iClickOnTheAddSMEButton() {
//        adminPage.clickOnAddSME();
//    }
//
//    @Then("I validate sme contact added in the grid with {string}")
//    public void iValidateSmeContactAddedInTheGridWithAnd(String name) throws InterruptedException {
//        adminPage.searchText(fullName);
//        String actualName = adminPage.getNameText();
//        System.out.println("actualName: " + actualName);
//        Assert.assertEquals(fullName, actualName);
//    }
//
//    @And("I click on the edit link")
//    public void iClickOnTheEditLink() {
//        adminPage.clickOnEditLink();
//    }
//
//    @And("I update the existing SME with {string}")
//    public void iUpdateTheExistingSMEWithAnd(String org) {
//        orgUpdatedValue = org + commonActionPage.randomInteger();
//        System.out.println("organization: " + orgUpdatedValue);
//        adminPage.enterOrganization(orgUpdatedValue);
//    }
//
//    @Then("I validate sme contact updated in the grid with {string}")
//    public void iValidateSmeContactUpdatedInTheGridWithAnd(String arg) throws InterruptedException {
//        adminPage.searchText(orgUpdatedValue);
//        String actualName = adminPage.getOrgText();
//        System.out.println("organization: " + orgUpdatedValue);
////        Assert.assertEquals(orgUpdatedValue, actualName);
//        if (actualName.equals(orgUpdatedValue)) {
//            System.out.println("Organization is Updated");
//        } else {
//            System.out.println("Organization is not Updated");
//        }
//    }
//
//    @And("I removed the sme contact with {string}")
//    public void iRemovedTheSmeContactWithAnd(String name) {
//        adminPage.clickOnRemoveSME();
//        adminPage.clickOnButtonRemovePopUp();
//    }
//
//    @Then("I validate sme contact deleted from grid")
//    public void iValidateSmeContactDeletedFromGrid() throws InterruptedException {
//        adminPage.searchText(fullName);
//        adminPage.noDataDisplayVisible();
//    }
//
//    @When("I click on the {string} button")
//    public void iClickOnTheButton(String arg0) {
//        adminPage.clickOnAddNewSME();
//    }
//
//    @And("I click on the Save SME button")
//    public void iClickOnTheSaveSMEButton() {
//        adminPage.clickOnSaveSME();
//    }
//
////    @Then("I should see the below Error Messages for each field")
////    public void iShouldSeeTheBelowErrorMessagesForEachField(DataTable errorMessage) {
////        List<String> errorMessageList = errorMessage.asList();
////        if (errorMessageList.getFirst().contains("name")) {
////            adminPage.clickOnName();
////            adminPage.displayNameErrorMsg();
////        } else if (errorMessageList.get(1).contains("role")) {
////            adminPage.clickOnOrganization();
////            adminPage.displayRoleErrorMsg();
////        } else if (errorMessageList.get(2).contains("org")) {
////            adminPage.clickOnOrganization();
////            adminPage.dispalyOrganizationErrorMsg();
////        } else if (errorMessageList.getLast().contains("phone")) {
////            adminPage.clickOnPhoneNumber();
////            adminPage.displayphNumberErrorMsg();
////        }
////    }
//
//    @Then("I validate linkedin link is opening in the new window")
//    public void iValidateLinkedinLinkIsOpeningInTheNewWindow() {
//        adminPage.clickOnLinkedInLinkInGrid();
//        if (commonActionPage.getTitle().contains("linkedin.com/")) {
//            System.out.println("PASSED");
//        } else {
//            System.out.println("FAILED");
//        }
//        commonActionPage.switchToMainTab();
//    }
//
//    @Then("I should see the data has been prepopulated")
//    public void iShouldSeeTheDataHasBeenPrepopulated() {
//        if (adminPage.getNameText().contains(fullName)) {
//            System.out.println("Name is matched");
//        } else {
//            System.out.println("Name is not matched");
//        }
//        if (adminPage.getRoleText().contains("TestEngineer")) {
//            System.out.println("Role is matched");
//        } else {
//            System.out.println("Role is not matched");
//        }
//        if (adminPage.getOrgText().contains("PepsiCo")) {
//            System.out.println("Organization is matched");
//        } else {
//            System.out.println("Organization is not matched");
//        }
//        if (adminPage.getEmailText().contains(emailUpdatedValue)) {
//            System.out.println("Email is matched");
//        } else {
//            System.out.println("Email is not matched");
//        }
//    }
//
//    @And("I update with the {string}")
//    public void iUpdateWithExistingEmail(String email) {
//        adminPage.enterEmail(email);
//    }
//
//    @Then("I should see the error message")
//    public void iShouldSeeTheErrorMessage() {
//        if (adminPage.getEmailErrorText().contains("already exists")) {
//            System.out.println("Error message displayed");
//        } else {
//            System.out.println("Error message not displayed");
//        }
//    }
//
//
//    @And("I click on the cancel button")
//    public void iClickOnCancelButton() {
//        adminPage.clickOnButtonCancelPopUp();
//    }
//
//
//    @And("I click on addSubject")
//    public void iClickOnAddSubject() {
//        adminPage.clickOnAddSubject();
//    }
//
//    @And("I enter new subject {string}")
//    public void iEnterNewSubject(String newSubjectName) {
//        subjectFullName = newSubjectName + commonActionPage.randomInteger();
//        System.out.println("SubjectFullname: " + subjectFullName);
//        adminPage.enterNewSubject(subjectFullName);
//    }
//
//    @And("I entered newly create subject")
//    public void iSelectSubject() throws InterruptedException {
//        adminPage.searchCreatedSubject(subjectFullName);
//        Thread.sleep(3000);
//        adminPage.clickOnSearchedSubject(subjectFullName);
//    }
//
//    @And("I update subjectName {string}")
//    public void iEnterUpdateSubjectName(String updatedSubjectName) throws InterruptedException {
//        adminPage.enterUpdatedSubjectName(updatedSubjectName);
//    }
//
//    @And("I click on save")
//    public void iClickOnSave() {
//        adminPage.clickOnSave();
//    }
//
//    @Then("I should see subject created successful")
//    public void iShouldSeeSubjectCreatedSuccessful() {
//        if (adminPage.getSuccessfulCreatedMsgText().contains("successfully created")) {
//            System.out.println("Subject is created");
//        } else {
//            System.out.println("Subject is not created");
//        }
//    }
//
//    @And("I enter subjectName as {string}")
//    public void iEnterSubjectNameAs(String subjectName) throws InterruptedException {
//        adminPage.enterUpdatedSubjectName(subjectName);
//    }
//
//    @And("I search for updated subject {string}")
//    public void searchforUpdatedSubject(String updatedSubjectName) {
//        adminPage.clearUpdatedSubjectName();
//        adminPage.searchCreatedSubject(subjectFullName + updatedSubjectName);
//        adminPage.clickOnSearchedSubject(subjectFullName + updatedSubjectName);
//    }
//
//    @And("I click on removeSubject")
//    public void iClickOnRemoveSubject() {
//        adminPage.clickOnRemoveSubjectBtn();
//    }
//
//    @And("I click on confirm")
//    public void iClickOnConfirm() {
//        adminPage.clickOnConfirmBtn();
//    }
//
//    @And("I select moveToArtifact as {string}")
//    public void iSelectMoveToArtifactAs(String artifactType) {
//        commonActionPage.selectMoveToArtifact(artifactType);
//    }
//
//    @Then("I should see the subject updated")
//    public void iShouldSeeTheSubjectUpdated() {
//        if (adminPage.getSuccessfulUpdatedMsgText().contains("successfully updated")) {
//            System.out.println("Subject is updated");
//        } else {
//            System.out.println("Subject is not updated");
//        }
//    }
//
//    @Then("I should see the subject deleted successful")
//    public void iShouldSeeTheSubjectDeletedSuccessful() {
//        if (adminPage.getSuccessfulDeletedMsgText().contains("successfully deleted")) {
//            System.out.println("Subject is deleted");
//        } else {
//            System.out.println("Subject is not deleted");
//        }
//    }
//
// // Apps
//    @And("I click on addApp")
//    public void iClickOnAddApp() {
//        adminPage.clickOnAddapp();
//
//    }
//
//    @And("I enter {string} {string}")
//    public void iEnter(String title, String link) {
//        titleName = title +commonActionPage.randomInteger();
//        adminPage.enterTitle(titleName);
//        System.out.println("Created Title: " + titleName);
//        adminPage.enterLink(link);
//    }
//
//    @And("I upload a image")
//    public void iUploadAImage() {
//        adminPage.uploadImage();
//    }
//
//    @Then("I should see {string} error message")
//    public void iShouldSeeErrorMessage(String message) {
//        commonActionPage.sameNameAlreadyExistMessage(message);
//    }
//
//    @And("I click on cancel")
//    public void iClickOnCancel() {
//        adminPage.clickOnCancelBtn();
//    }
//
//    @And("I search {string}")
//    public void iSearch(String title) throws InterruptedException {
//        commonActionPage.clickOnSearchBox(titleName);
//        //Thread.sleep(3000);
//        if (adminPage.getTitleText().equals(titleName)) {
//            System.out.println("SearchText Displayed");
//        } else {
//            System.out.println("SearchText not displayed");
//        }
//    }
//
//    @And("I enter duplicateTitle")
//    public void iEnterDuplicateTitle() {
//        adminPage.enterTitle(titleName);
//    }
//
//    @And("I enter  {string}")
//    public void iEnter(String link) {
//        adminPage.enterLink(link);
//    }
//
//    @And("I click on titleName in grid")
//    public void iClickOnTitleNameInGrid() {
//    commonActionPage.clickOnTitleInGrid(titleName);
//    }
//
//    @And("I update {string}")
//    public void iUpdate(String title) {
//        updatedTitleName = title +commonActionPage.randomInteger();
//        adminPage.enterUpdatedTitle(updatedTitleName);
//    }
//
//    @And("I click on updated titleName in grid")
//    public void iClickOnUpdatedTitleNameInGrid() {
//        commonActionPage.clickOnTitleInGrid(updatedTitleName);
//    }
//
//    @And("I click on remove")
//    public void iClickOnRemove() {
//        adminPage.clickOnRemoveBtn();
//    }
//
//    @Then("I should see {string} success message")
//    public void iShouldSeeSuccessMessage(String message) {
//        commonActionPage.appRemovedSuccessMessage(message);
//    }
//
//    // Add Content
//    @And("I click on addContent")
//    public void iClickOnAddContent() {
//        adminPage.clickOnAddContent();
//    }
//
//    @And("I search for {string}")
//    public void iSearchFor(String SearchContent) throws InterruptedException {
//        commonActionPage.clickOnSearchBox(SearchContent);
//        if (adminPage.getContentTitle().equals(SearchContent)) {
//            System.out.println("Search Content Displayed in grid");
//        } else {
//            System.out.println("Search Content not Displayed in grid");
//        }
//    }
//
//    @And("I select content")
//    public void iSelectContent() {
//        adminPage.clickOnContent();
//    }
//
//    @And("I click on addItem")
//    public void iClickOnAddItem() {
//        adminPage.clickOnAddItemBtn();
//    }
//
//    @And("I click on pepsico logo")
//    public void iClickOnPepsicoLogo() {
//        adminPage.clickOnPepsicoLogo();
//    }
//
//    @And("I click on next button")
//    public void iClickOnNextButton() {
//        //commonActionPage.scrollToElement();
//        for (int i = 0; i < 3; i++) {
//            adminPage.clickOnNextBtnRight();
//        //common ActionPage.clickOnNextBtnRight();
//        }
//
//    }
//
//    @And("I validate content added in the spotlight{string}")
//    public void iValidateContentAddedInTheSpotlight(String contentTitle) {
//        System.out.println(adminPage.getContentName());
//        System.out.println(contentTitle);
//        if (adminPage.getContentName().equals(contentTitle)){
//            System.out.println("Content Displayed in the spotlight");
//        } else {
//            System.out.println("Content not Displayed in the spotlight");
//        }
//    }
//
//    @And("I click on replace button")
//    public void iClickOnReplaceButton() {
//        adminPage.clickOnReplceBtn();
//    }
//
//    @And("I replace content")
//    public void iReplaceContent() {
//        adminPage.replaceContent();
//    }
//
//    @And("I click on usethisItem button")
//    public void iClickOnUsethisItemButton() {
//        adminPage.clickOnUseThisItemBtn();
//    }
//
//    @And("I click on replace")
//    public void iClickOnReplace() {
//        adminPage.clickOnReplaceButtonOnPopup();
//    }
//
//    @And("I validate content replaced in the spotlight{string}")
//    public void iValidateContentReplacedInTheSpotlight(String replaceContent) {
//        if (adminPage.getReplacedContentName().equals(replaceContent)){
//            System.out.println("Content Replaced in the spotlight");
//        } else {
//            System.out.println("Content not Replaced in the spotlight");
//        }
//    }
//
//    @And("I click on the remove on content")
//    public void iClickOnTheRemoveOnContent() {
//        adminPage.clickOnRemoveBtnOnContent();
//    }
//
//
//    @And("I click on remove button")
//    public void iClickOnRemoveButton() {
//        adminPage.clickOnRemoveButton();
//    }
//}
