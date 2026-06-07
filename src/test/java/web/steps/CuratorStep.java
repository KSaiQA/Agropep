package web.steps;

import com.testing.pepsico.config.ConfigProperties;
import web.pages.CommonActionPage;
import web.pages.CuratorPage;
import web.pages.UploadContentPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CuratorStep extends BaseStep {

    CommonActionPage commonActionPage = new CommonActionPage();
    CuratorPage curatorPage = new CuratorPage();
    UploadContentPage uploadContentPage = new UploadContentPage();
    ConfigProperties configProperties = new ConfigProperties();

    @And("I search for content title for {string} curator")
    public void iSearchForContentTitleForCurator(String contentType) throws InterruptedException {
        String contentTitleLink = configProperties.getProperty("contentLink");
        String contentTitleDoc = configProperties.getProperty("contentDoc");

        if(contentType.contains("link")){
            System.out.println("Search Content Link: " + contentTitleLink);
            commonActionPage.searchText(contentTitleLink);
        } else {
            System.out.println("Search Content Doc: " + contentTitleDoc);
            commonActionPage.searchText(contentTitleDoc);

        }
        Thread.sleep(3000);
    }



    @Then("I should see all the details are displayed in curator in pending approval for {string}")
    public void iShouldSeeAllTheDetailsAreDisplayedInCuratorInPendingApproval(String contentType) throws InterruptedException {
        commonActionPage.allTheElementsAreDisplayedCuratorPendingApproval(contentType);


    }

    @And("I click on the Edit and Publish button")
    public void iClickOnTheEditAndPublishButton() {
        curatorPage.clickOnEditReview();
    }

    @Then("I should see the data has been prepopulated in curator pending approvals for {string}")
    public void iShouldSeeTheDataHasBeenPrepopulatedInCuratorPendingApprovals(String contentType) throws InterruptedException {
        commonActionPage.allTheElementsAreDisplayedInCuratorEdit(contentType);
    }

    @And("I update the corn type as {string} in curator")
    public void iUpdateTheCornTypeAsInCurator(String cornType) throws InterruptedException {
        commonActionPage.selectCropType(cornType);
    }

    @And("I upload the legal approval document")
    public void iUploadTheLegalApprovalDocument() throws InterruptedException {
        curatorPage.clickOnlegalApprovalYes();
        curatorPage.uploadLegalDocument();
    }

    @And("I select the Translation Language as {string} and Summary as {string}")
    public void iSelectTheTranslationAsLanguageAsAndSummaryAs(String language, String summary) throws InterruptedException {
        Thread.sleep(3000);
        curatorPage.clickOnTransSummaryYes();
        curatorPage.selectTranslateSummaryTo(language);
        curatorPage.enterTranslationSummary(summary);
    }

    @And("I click on the Open Item in curator")
    public void iClickOnTheOpenItemInCurator() throws InterruptedException {
        curatorPage.clickOnOpenItem();
        Thread.sleep(3000);
    }

    @Then("I should see the document opened in new tab")
    public void iShouldSeeTheDocumentOpenedInNewTab() throws InterruptedException {
        curatorPage.verifyTheCurrentTitle();
    }

    @And("I switch back to the previous tab")
    public void iSwitchBackToThePreviousTab() {
        commonActionPage.switchToMainTab();
    }

    @Then("I should see {string} message")
    public void iShouldSeeMessage(String message) {
        commonActionPage.invitationSuccessMessage(message);

    }

    @And("I click on the Approve button")
    public void iClickOnTheApproveButton() throws InterruptedException {
            curatorPage.clickOnApprove();
    }

    @When("I navigate to the {string} in curator")
    public void iNavigateToTheInCurator(String subMenuType) throws InterruptedException {
        commonActionPage.selectCuratorValuesMenu(subMenuType);

    }

    @Then("I should see the {string} popup in the curator approval")
    public void iShouldSeeThePopupInTheCuratorApproval(String approvalPopup) throws InterruptedException {
        curatorPage.verifyTheApprovalPopup(approvalPopup);
    }

    @Then("I should see the {string} popup in the curator decline")
    public void iShouldSeeThePopupInTheCuratorDecline(String declinePopup) throws InterruptedException {
        curatorPage.verifyTheDenyPopup(declinePopup);
    }

    @And("I click on the Approve button in the popup")
    public void iClickOnTheApproveButtonInThePopup() {
        curatorPage.clickOnPopUpApproval();
    }

    @Then("I should see the {string} in the pending approval curator")
    public void iShouldSeeTheInThePendingApprovalCurator(String message) {
        commonActionPage.invitationSuccessMessage(message);
    }

    @And("I click on the Decline button")
    public void iClickOnTheDeclineButton() throws InterruptedException {
        curatorPage.clickOnDecline();
    }

    @And("I enter the Rejection reason {string}")
    public void iEnterTheRejectionReason(String rejectionReason) {
        curatorPage.enterDenyReason(rejectionReason);
    }

    @And("I click on the Deny button in the popup")
    public void iClickOnTheDenyButtonInThePopup() {
        curatorPage.clickOnDeny();
    }

    @And("I select the sme as {string}")
    public void iSelectTheSmeAs(String sme) throws InterruptedException {
        curatorPage.selectCuratorSME(sme);
    }

    @And("I select the IPOwnership as {string}")
    public void iSelectTheIPOwnershipAs(String ipownership) throws InterruptedException {
        curatorPage.selectCuratorIPOwnership(ipownership);
    }

    @And("I select the varieties as {string}")
    public void iSelectTheVarietiesAs(String varieties) throws InterruptedException {
        curatorPage.selectCuratorVarieties(varieties);
    }

    @And("I select the flesh color as {string}")
    public void iSelectTheFleshColorAs(String fleshColor) throws InterruptedException {
        curatorPage.selectCuratorFleshColor(fleshColor);
    }

    @And("I click on edit link for denied content")
    public void iClickOnEditLinkForDeniedContent() {
        curatorPage.clickDeniedHistoryEdit();
    }

    @Then("I should see all the details are displayed in curator in denied history for {string}")
    public void iShouldSeeAllTheDetailsAreDisplayedInCuratorInDeniedHistoryFor(String contentType) throws InterruptedException {
        commonActionPage.verifyDeniedHistoryElements(contentType);

    }
}