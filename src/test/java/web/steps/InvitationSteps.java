package web.steps;

import web.pages.CommonActionPage;
import web.pages.InvitationPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class InvitationSteps extends BaseStep {

    InvitationPage invitationPage  = new InvitationPage();
    CommonActionPage commonActionPage = new CommonActionPage();
    String emailId;
    String internalFirstName;



    @And("I enter the email id as {string} in the internal invitation flow")
    public void enterTheEmail(String enterEmail) {
        System.out.println(enterEmail);
        invitationPage.enterEmailId(enterEmail);
    }

    @And("I enter the all external details as {string} {string} {string} {string} {string} {string}")
    public void iEnterTheAllExternalDetailsAs(String firstName, String lastName, String emailAddress, String company, String country, String pepsiCoEmailAddress) {
        emailId = emailAddress + commonActionPage.randomInteger()+"@mail.com";
        invitationPage.enterFirstName(firstName);
        invitationPage.enterLastName(lastName);
        invitationPage.enterEmailId(emailId);
        invitationPage.enterCompanyId(company);
        commonActionPage.selectExtInvitationCountry(country);
        invitationPage.enterPepsiCoEmailId(pepsiCoEmailAddress);
    }

    @And("I click on the send invitation button in invitation")
    public void iClickOnTheSendInvitationButtonInInvitation() {
        invitationPage.clickOnSendInvitation();
    }

    @And("I click on outside for remove dropdown")
    public void iClickOnOutsideForRemoveDropdown() {
        invitationPage.clickOnOutSide();
    }

    @Then("I should see the {string} message in invitation page")
    public void iShouldSeeTheMessageInInvitationPage(String message) {
        commonActionPage.invitationSuccessMessage(message);
    }

    @And("I enter the all internal details as {string} {string} {string}")
    public void iEnterTheAllInternalDetailsAs(String firstName, String lastName, String emailAddress) {
        internalFirstName = firstName + commonActionPage.randomInteger();
        invitationPage.enterFirstName(internalFirstName);
        invitationPage.enterLastName(lastName);
        invitationPage.enterEmailId(emailAddress);
    }

//    @And("I search for the {string} in the invitation history")
//    public void iSearchForTheEmailIdInTheInvitationHistory(String firstName) throws InterruptedException {
//        System.out.println("Step: "+internalFirstName);
//        commonActionPage.searchText(internalFirstName);
//    }

    @And("I should see the firstName in the invitation history")
    public void iShouldSeeThefirstNameInTheInvitationHistory() {
        commonActionPage.isDisplayed(internalFirstName);
    }

    @And("I should Invitation status has been {string} in the invitation history")
    public void iShouldInviationStatusHasBeenInTheInvitationHistory(String invitationStatus) {
        commonActionPage.isDisplayed(invitationStatus);
    }

    @And("I click on the search icon")
    public void iClickOnTheSearchIcon() {
        invitationPage.clickOnSearchIcon();
    }

    @And("I search for the firstName in the invitation history")
    public void iSearchForTheFirstNameInTheInvitationHistory() throws InterruptedException {
        System.out.println("Step: "+internalFirstName);
        commonActionPage.searchText(internalFirstName);
    }

    @And("I search for the emailId in the invitation history")
    public void iSearchForTheEmailIdInTheInvitationHistory() throws InterruptedException {
        System.out.println("Step: "+emailId);
        commonActionPage.searchText(emailId);

    }

    @And("I should see the emailId in the invitation history")
    public void iShouldSeeTheEmailIdInTheInvitationHistory() {
        commonActionPage.isDisplayed(emailId);
    }
}

