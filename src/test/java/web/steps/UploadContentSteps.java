package web.steps;

import com.testing.pepsico.config.ConfigProperties;
import web.pages.CommonActionPage;
import web.pages.UploadContentPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class UploadContentSteps {
    CommonActionPage commonActionPage = new CommonActionPage();
    UploadContentPage uploadContentPage = new UploadContentPage();
    ConfigProperties configProperties = new ConfigProperties();


    String contentTitleLink;
    String contentTitleDoc;


    @And("I select content upload as {string}")
    public void iSelectContentUploadAs(String contentType) {
        commonActionPage.selectUploadContent(contentType);
    }

    @And("I upload a file")
    public void iUploadFile() throws InterruptedException {
        uploadContentPage.uploadTheFileDoc();
    }

    @And("I upload a thumbnail")
    public void iUploadThumbnail() throws InterruptedException {
        uploadContentPage.uploadTheThumbnail();
        Thread.sleep(2000);
    }

    @And("I click on the preferences close icon")
    public void iClickOnThePreferencesCloseIcon() {
        uploadContentPage.closePrefIcon();
    }

    @And("I upload a link as {string}")
    public void iUploadALinkAs(String link ) {
       uploadContentPage.enterLink(link);
    }

    @And("I click on the next button")
    public void iClickOnTheNextButton() {
        uploadContentPage.clickOnNextBtn();
    }

    @And("I entered content title")
    public void iEnteredContentTitle() {
        contentTitleLink = "UploadLink-"+commonActionPage.randomInteger();
        System.out.println("Content Title: "+contentTitleLink);
        uploadContentPage.enterTitle(contentTitleLink);
        configProperties.setProperty("contentLink", contentTitleLink);
    }

    @And("I entered content title for document")
    public void iEnteredContentTitleDoc() {
        contentTitleDoc = "UploadDoc-"+commonActionPage.randomInteger();
        System.out.println("Content Title Document: "+contentTitleDoc);
        uploadContentPage.enterTitle(contentTitleDoc);
        configProperties.setProperty("contentDoc", contentTitleDoc);
    }

    @And("I select visibility as {string}")
    public void iSelectVisibilityAs(String visibility) {
        commonActionPage.selectVisibility(visibility);
    }

    @And("I select the Subjects as {string}")
    public void iSelectTheSubjectsAs(String subject) {
        commonActionPage.selectSubject(subject);
    }

    @And("I select the Sectors as {string}")
    public void iSelectTheSectorsAs(String sector) {
        commonActionPage.selectSector(sector);
    }

    @And("I select the Countries as {string}")
    public void iSelectTheCountriesAs(String country) {
        commonActionPage.selectCountries(country);
    }

    @And("I select the Content Level as {string}")
    public void iSelectTheContentLevelAs(String contentLevel) {
        commonActionPage.selectContentLevel(contentLevel);
    }

    @And("I select Croptype as {string}")
    public void iSelectCroptypeAs(String cropType) throws InterruptedException {
        commonActionPage.selectCropType(cropType);
    }

    @And("I entered keyword as {string}")
    public void iEnteredKeywordAs(String keywords) {
        uploadContentPage.enterKeywords(keywords);
    }

    @And("I entered Document notes as {string}")
    public void iEnteredDocumentNotesAs(String docNotes) {
        uploadContentPage.enterDocNotes(docNotes);
    }

    @And("I entered Summary as {string}")
    public void iEnteredSummaryAs(String summaryNotes) {
        uploadContentPage.enterSummaryNotes(summaryNotes);
    }

    @And("I select Disclaimer as {string}")
    public void iSelectDisclaimerAs(String disclaimer) {
        commonActionPage.selectDisclaimer(disclaimer);
    }

    @And("I click on the Send for approval button")
    public void iClickOnTheSendForApprovalButton() {
        uploadContentPage.sendApprovalButton();
        System.out.println("-----Send Approval Completed-----");
    }

    @And("I navigate to the {string} in sub menu")
    public void iNavigateToTheInSubMenu(String menuName) {
    }

    @And("I search for content title for {string}")
    public void iSearchForContentTitle(String contentType) throws InterruptedException {

        if(contentType.contains("link")){
            System.out.println("Search Content Link: "+contentTitleLink);
            Thread.sleep(3000);
            commonActionPage.searchText(contentTitleLink);
            Thread.sleep(3000);
            System.out.println("-----Search Content Link Completed-----");
        }else{
            System.out.println("Search Content Doc: "+contentTitleDoc);
            Thread.sleep(3000);
            commonActionPage.searchText(contentTitleDoc);
            Thread.sleep(3000);
            System.out.println("-----Search Content Doc Completed-----");
        }

    }

    @And("I click on the expand")
    public void iClickOnTheExpand() {
        uploadContentPage.clickOnApproveButtonHistory();
    }

    @Then("I should see all the details are displayed")
    public void iShouldSeeAllTheDetailsAreDisplayed() throws InterruptedException {
        commonActionPage.allTheElementsAreDisplayedPendingApproval();
    }

    @Then("I should see all the details are displayed in curator for {string}")
    public void iShouldSeeAllTheDetailsAreDisplayedinCurator(String contentType) throws InterruptedException {
        commonActionPage.allTheElementsAreDisplayedCuratorPendingApproval(contentType);

    }

    @And("I click on the Edit and Publish")
    public void iClickOnTheEditAndPublish() {
        uploadContentPage.editReviewButton();
    }

    @And("I click on the approve button")
    public void iClickOnTheApproveButton() throws InterruptedException {
        uploadContentPage.clickOnApproveButton();
        Thread.sleep(2000);
    }

    @Then("I should see the {string} message")
    public void iShouldSeeTheMessage(String message) throws InterruptedException  {
        commonActionPage.invitationSuccessMessage(message);
        Thread.sleep(2000);
    }

    @And("I select the {string} from the dropdown")
    public void iSelectTheFromTheDropdown(String type) {
        commonActionPage.selectContentHistory(type);
    }

    @And("I click on the expand in content history")
    public void iClickOnTheExpandInContentHistory() {
        uploadContentPage.clickOnApproveButtonHistory();
    }

    @And("I click on the approve button popup")
    public void iClickOnTheApproveButtonPopup() {
        uploadContentPage.clickOnApprovePopUpButton();
    }

    @And("I search for content title in curator")
    public void iSearchForContentTitleInCurator() {
        commonActionPage.searchTextCurator(contentTitleLink);
    }

    @And("I select the Language Translation as {string}")
    public void iSelectTheLanguageTranslationAs(String language) {
        uploadContentPage.clickOnLanguageTranslationYes();
    }

    @And("I select the Translation Language as {string}")
    public void iSelectTheTranslationLanguageAs(String language) throws InterruptedException {
        commonActionPage.selectLanguageSummaryLang(language);

    }

    @And("I entered the Translation as {string}")
    public void iEnteredTheTranslationAs(String summary) {
        uploadContentPage.enterTranslationSummary(summary);

    }
}
