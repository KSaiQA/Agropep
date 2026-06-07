package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.File;

public class UploadContentPage extends BasePage{

    @FindBy(xpath = "(//button[@type='button'])[5]")
    private WebElement uploadBtn;

    @FindBy(xpath="//p[@class='MuiTypography-root MuiTypography-body1 css-jburh9']")
    private WebElement uploadedFile;

    @FindBy(xpath = "//div[@class='MuiBox-root css-10egq61']/button[2]")
    private WebElement nextBtn;

    @FindBy(css = "[data-testid='CloseIcon']")
    private WebElement closePrefIcon;

    @FindBy(xpath = "//input[@placeholder='Paste Link']")
    private WebElement enterLink;

    @FindBy(xpath = "//input[@placeholder='Add Title']")
    private WebElement enterTitle;

    @FindBy(xpath = "//textarea[@placeholder='type here']")
    private WebElement enterkeywords;

    @FindBy(xpath = "(//*[@placeholder='Type here'])[1]")
    private WebElement enterDocNotes;

    @FindBy(xpath = "(//*[@placeholder='Type here'])[2]")
    private WebElement enterSummaryNotes;

    @FindBy(xpath = "//button[text()='Send for approval']")
    private WebElement btnSendApproval;

    @FindBy(xpath = "//button[text()='Edit, review and publish']/span")
    private WebElement btnEditReview;

    @FindBy(xpath = "//button[text()='Approve']")
    private WebElement btnApprove;

    @FindBy(xpath = "(//button[text()='Approve'])[2]")
    private WebElement btnApprovePopup;

    @FindBy(css = "[data-testid='ExpandMoreIcon']")
    private WebElement expandInHistory;

    @FindBy(css = "[aria-description='Yes']")
    private WebElement languageTranslationYes;

    @FindBy(xpath = "(//input[@placeholder='Select'])[2]")
    private WebElement selectLanguagedropdown;

    @FindBy(css = "[data-placeholder='Type here']")
    private WebElement enterTranslationSummary;


    public void clickOnLanguageTranslationYes() {
        jsClick(languageTranslationYes);
    }

//    public void clickOnLanguageDropDown(String language) throws InterruptedException {
//        jsClick(selectLanguagedropdown);
////        Thread.sleep(2000);
//        getDriver().findElement(By.xpath("//span[text()='"+language+"']")).click();
//    }

    public void enterTranslationSummary(String summary) {
        jsClick(enterTranslationSummary);
        type(enterTranslationSummary, summary);
    }

    public void clickOnApproveButtonHistory() {
        click(expandInHistory);
    }

    public void clickOnApproveButton() {
        jsClick(btnApprove);
    }

    public void clickOnApprovePopUpButton() {
        click(btnApprovePopup);
    }

    public void editReviewButton() {
        click(btnEditReview);
    }

    public void sendApprovalButton() {
        jsClick(btnSendApproval);
    }

    public void closePrefIcon() {
        click(closePrefIcon);
    }

    public void enterLink(String linkName) {
        type(enterLink, linkName);
    }

    public void enterTitle(String titleName) {
        type(enterTitle, titleName);
    }

    public void enterKeywords(String keywords) {
        type(enterkeywords, keywords);
    }

    public void enterDocNotes(String docNotes) {
        type(enterDocNotes, docNotes);
    }

    public void enterSummaryNotes(String sumNotes) {
        type(enterSummaryNotes, sumNotes);
    }

    public void uploadTheFileDoc() throws InterruptedException {
        File uploadFile = new File("src/test/resources/fileData/AutomationDoc.pdf");
        WebElement fileInput = getDriver().findElement(By.cssSelector("input[type=file]"));
        fileInput.sendKeys(uploadFile.getAbsolutePath());
    }

    public void uploadTheThumbnail() throws InterruptedException {
        File uploadFile = new File("src/test/resources/fileData/Thumbnail.jpg");
        WebElement fileInput = getDriver().findElement(By.cssSelector("input[type=file]"));
        fileInput.sendKeys(uploadFile.getAbsolutePath());
    }

    public void clickOnNextBtn() {
        jsClick(nextBtn);
    }


}