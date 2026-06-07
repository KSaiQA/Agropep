package web.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginPage extends BasePage {

//    @FindBy(className = "pepsi-auth-btn")
//    private WebElement signInButton;

    @FindBy(xpath = "//span[@title='Dropdown']")
    private WebElement preferencesDropdown;

    @FindBy(xpath = "//*[@id='dropdown-menu']/div[3]/ul/li[1]")
    private WebElement preferencesValues;

    @FindBy(xpath = "/html/body/div[2]/div[3]/div[2]/div[1]/span/span[1]/input")
    private WebElement dashboardPageTitle;

    @FindBy(xpath = "(//button[text()='Sign in'])[1]")
    private WebElement internalSignInButton;

    @FindBy(xpath = "(//button[text()='Sign in'])[2]")
    private WebElement externalSignInButton;

    @FindBy(xpath = "//input[@name='identifier']")
    private WebElement userID;

    @FindBy(xpath = "//input[@value='Next']")
    private WebElement btnNext;

    @FindBy(id = "submit")
    private WebElement submit;

    @FindBy(id = "password")
    private WebElement passWord;

    @FindBy(css = "input.password-with-toggle")
    private WebElement inputExtPassword;

    @FindBy(css = "div[data-se='okta_verify-push']")
    private WebElement pushNotification;

    @FindBy(css = "[value='Next']")
    private WebElement btnExtNext;

    @FindBy(css = "[value='Verify']")
    private WebElement btnExtVerify;

    @FindBy(css = "[value='Send me an email']")
    private WebElement btnSendMeAnEmail;

    @FindBy(css = "[name='credentials.passcode']")
    private WebElement inputExtCode;

    public void enterExtCode(String extPasscode) {
        type(inputExtCode, extPasscode);
    }

    public void clickOnSendMeAnEmail() {
        click(btnSendMeAnEmail);
    }

    public void clickOnVerifyExtSignIn() {
        click(btnExtVerify);
    }

    public void enterExtPassword(String extPassword) {
        type(inputExtPassword, extPassword);
    }

    public void clickOnNextExtSignIn() {
        click(btnExtNext);
    }

    public void clickOnInternalSignIn() {
        click(internalSignInButton);
    }

    public void clickOnexternalSignIn() {
        click(externalSignInButton);
    }

    public void enterUserName(String userName) {
        type(userID, userName);
    }


    public void clickNextBtn() {
        click(btnNext);
    }

    public void clickOnSignInButton() {
        click(submit);
    }

    public void enterPassWord(String password) {
        type(passWord, password);
    }

    public void clickOnPushNotification() {
        click(pushNotification);
    }

    public String getTheCode() {
        String email = "flagqasaik@yopmail.com";
        String yopmailUrl = "https://www.yopmail.com/en/inbox.php?login=" + email;

        try {
            // Fetch the inbox page with additional headers
            Document doc = Jsoup.connect(yopmailUrl)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")
                    .referrer("https://www.yopmail.com/")
                    .get();

            // Update the selector based on the actual HTML structure
            Element emailContent = doc.selectFirst(".m"); // Adjust selector as needed
            if (emailContent != null) {
                String emailText = emailContent.text();

                // Extract the verification code using regex
                String regex = "Your verification code is (\\d{6})";
                Pattern pattern = Pattern.compile(regex);
                Matcher matcher = pattern.matcher(emailText);
                if (matcher.find()) {
                    return matcher.group(1); // Return the extracted code
                } else {
                    throw new RuntimeException("Verification code not found in the email content.");
                }
            } else {
                throw new RuntimeException("Email content not found. Check the selector.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while fetching the verification code: " + e.getMessage());
        }
    }

    private String parseVerificationCode(String responseBody) {
        String regex = "Your verification code is (\\d{6})";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(responseBody);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }


}
