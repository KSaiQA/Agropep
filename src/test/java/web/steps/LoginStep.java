package web.steps;

import web.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep extends BaseStep {

    LoginPage loginPage = new LoginPage();

    @When("I enter the {string}")
    public void iEnterTheUsername(String userName) {
        loginPage.enterUserName(userName);
    }

    @And("I click on SignIn button")
    public void iClickOnSignInButton() {
        loginPage.clickOnSignInButton();
    }

    @And("I enter the password as {string}")
    public void iEnterThePassword(String passWord) {
        loginPage.enterPassWord(passWord);
    }

    @And("I click on the SignIn button")
    public void iClickOnTheSignInButton() {
        loginPage.clickOnSignInButton();
    }

    @Then("I push the notification")
    public void iPushTheNotification() {
        loginPage.clickOnPushNotification();
    }

    @And("I manually accept the push notification")
    public void iManuallyAcceptThePushNotification() throws InterruptedException {
        Thread.sleep(80000);
    }

    @And("I click on the internal signin button")
    public void iClickOnTheInternalSigninButton() {
        loginPage.clickOnInternalSignIn();
    }

    @And("I click on the external signin button")
    public void iClickOnTheexternalSigninButton() {
        loginPage.clickOnexternalSignIn();
    }

    @And("I click on the next button in ext login")
    public void iClickOnTheNextButtonInExtLogin() {
        loginPage.clickOnNextExtSignIn();
    }

    @And("I click on the verify button in ext login")
    public void iClickOnTheVerifyButtonInExtLogin() {
        loginPage.clickOnVerifyExtSignIn();
    }

    @And("I click on the Send me an email button")
    public void iClickOnTheSendMeAnEmailButton() {
        loginPage.clickOnSendMeAnEmail();

    }

    @Then("I enter the code")
    public void iEnterTheCode() {
       // loginPage.enterExtCode(loginPage().getTheCode());
    }

    @And("I enter the password for external {string}")
    public void iEnterThePasswordForExternal(String password) {
        loginPage.enterExtPassword(password);
    }
}

