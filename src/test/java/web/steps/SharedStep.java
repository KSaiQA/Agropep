package web.steps;

import com.testing.pepsico.config.Config;
import com.testing.pepsico.context.TestContext;
import web.pages.CommonActionPage;
import web.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;


public class SharedStep extends BaseStep {

    public SharedStep() {
        // No-argument constructor
    }

    CommonActionPage commonActionPage = new CommonActionPage();
    Config config = TestContext.get().getConfig();
    LoginPage loginPage = new LoginPage();

    @When("I navigate to the {string}")
    public void iNavigateToTheMenuItem(String menuItem) {
        commonActionPage.selectMenuItem(menuItem);
    }

    @And("I wait for {string} milliseconds")
    public void iWait(String milliSecs) throws InterruptedException {
        Thread.sleep(Integer.parseInt(milliSecs));
    }

    @When("I login to the application as {string}")
    public void iLoginToTheApplicationAs(String userType) throws InterruptedException {
        if (userType.contains("Internal")) {
            loginPage.clickOnInternalSignIn();
            loginPage.enterUserName("91120418");
            loginPage.clickOnSignInButton();
//            loginPage.clickNextBtn();
            loginPage.enterPassWord("4eaTB3@VOy");
            loginPage.clickOnSignInButton();
            Thread.sleep(8000);
        } else {
            loginPage.clickOnInternalSignIn();
            loginPage.enterUserName(config.getExternalUserName());
            loginPage.clickOnSignInButton();
            loginPage.enterPassWord(config.getExternalPassword());
            loginPage.clickOnSignInButton();
            loginPage.clickOnPushNotification();
            System.out.println("Waiting on the Push notification from mobile");
        }
    }

    @And("I reload the application")
    public void reload() throws InterruptedException {
        commonActionPage.reloadApplication();
    }

}