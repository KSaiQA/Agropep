package web.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InvitationPage extends BasePage {


    @FindBy(name = "email")
    private WebElement inputEmail;

    @FindBy(name = "firstName")
    private WebElement inputFirstName;

    @FindBy(name = "lastName")
    private WebElement inputLastName;

    @FindBy(name = "email")
    private WebElement inputExtEmail;

    @FindBy(name = "company")
    private WebElement inputCompany;

    @FindBy(name = "sponsorEmail")
    private WebElement inputSponsorEmail;

    @FindBy(xpath = "//button[text()='Send Invitation']")
    private WebElement btnSendInvitation;

    @FindBy(xpath = "//p[text()='Required *']")
    private WebElement outSideClick;

    @FindBy(css = ".search-input .icon")
    private WebElement searchIcon;

    public void clickOnOutSide() {
        scrollTo().element(outSideClick);
        click(outSideClick);
    }

    public void clickOnSearchIcon() {
        click(searchIcon);
    }

    public void clickOnSendInvitation() {
        scrollTo().element(btnSendInvitation);
        jsClick(btnSendInvitation);
    }

    public void enterEmailId(String email) {
        type(inputEmail, email);
    }

    public void enterFirstName(String firstName) {
        type(inputFirstName, firstName);
    }

    public void enterLastName(String lastName) {
        type(inputLastName, lastName);
    }

    public void enterExtEmailId(String email) {
        type(inputExtEmail, email);
    }

    public void enterCompanyId(String email) {
        type(inputCompany, email);
    }

    public void enterPepsiCoEmailId(String email) {
        type(inputSponsorEmail, email);
    }
}
