package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;

public class CuratorPage extends BasePage {

    @FindBy(xpath = "//button[text()='Edit, review and publish']")
    private WebElement btnEditReviewPublish;

    @FindBy(xpath = "(//span[text()='Yes'])[1]")
    private WebElement radioLegalApprovalYes;

    @FindBy(xpath = "(//input[@value='1'])[2]")
    private WebElement radioTranslationSummaryYes;

    @FindBy(xpath = "(//input[@placeholder='Select'])[2]")
    private WebElement dropdownTranslationSummaryTo;

    @FindBy(xpath = "(//div[@placeholder='Type here'])[4]")
    private WebElement enterTranslationSummary;

    @FindBy(xpath = "//button[text()='Open Item']")
    private WebElement btnOpenItem;

    @FindBy(xpath = "//button[text()='Approve']")
    private WebElement btnApprove;

    @FindBy(xpath = "//button[text()='Decline']")
    private WebElement btnDecline;

    @FindBy(xpath = "(//button[text()='Approve'])[2]")
    private WebElement btnApprovalPopup;

    @FindBy(xpath = "//textarea[@placeholder='Type here']")
    private WebElement denyReason;

    @FindBy(xpath = "//button[text()='Deny']")
    private WebElement btnDeny;

    @FindBy(xpath = "//p[text()='EDIT']")
    private WebElement btnDeniedHistoryEdit;

    public void clickDeniedHistoryEdit() {
        click(btnDeniedHistoryEdit);
    }

    public void clickOnDeny() {
        click(btnDeny);
    }

    public void enterDenyReason(String reason) {
        type(denyReason, reason);
    }




    public void clickOnEditReview() {
        click(btnEditReviewPublish);
    }

    public void clickOnlegalApprovalYes() {
        click(radioLegalApprovalYes);
    }

    public void clickOnTransSummaryYes() {
        WebDriverWait wt = new WebDriverWait(getDriver(), 15);
        wt.until(ExpectedConditions.elementToBeClickable (radioTranslationSummaryYes));
        jsClick(radioTranslationSummaryYes);
    }

    public void clickOnTransSummaryToDropdown() {
        click(dropdownTranslationSummaryTo);
    }

    public void enterTranslationSummary(String summary) {
        type(enterTranslationSummary, summary);
    }

    public void clickOnOpenItem() {
        jsClick(btnOpenItem);
    }

    public void clickOnApprove() {
        click(btnApprove);
    }

    public void clickOnDecline() {
        click(btnDecline);
    }

    public void clickOnPopUpApproval() {
        click(btnApprovalPopup);
    }



    public void uploadLegalDocument() throws InterruptedException {
        File uploadFile = new File("src/test/resources/fileData/LegalDoc.pdf");
        WebElement fileInput = getDriver().findElement(By.xpath("(//input[@type='file'])[1]"));
        fileInput.sendKeys(uploadFile.getAbsolutePath());
//        Assert.assertTrue(getDriver().findElement(By.xpath("//p[contains(text(),'LegalDoc')]")).isDisplayed());
    }

    public void selectTranslateSummaryTo(String language) throws InterruptedException {
        clickOnTransSummaryToDropdown();
//        Thread.sleep(2000);
        WebElement menuItemButton = getDriver().findElement(By.xpath("//span[text()='"+language+"']"));
        menuItemButton.click();
    }

    public void verifyTheCurrentTitle() throws InterruptedException {
        Thread.sleep(2000);
        String currentPageTitle = getDriver().getTitle();
        if(currentPageTitle.contains("blob:")) {
            System.out.println("The document opened in new tab");
        } else {
            System.out.println("The document did not open in new tab");
        }

    }

    public void verifyTheApprovalPopup(String message) throws InterruptedException {
        Thread.sleep(2000);
        WebElement menuItemButton = getDriver().findElement(By.xpath("//p[text()='Approver details ']"));
    }

    public void verifyTheDenyPopup(String message) throws InterruptedException {
        Thread.sleep(2000);
        WebElement menuItemButton = getDriver().findElement(By.xpath("//p[text()='Deny']"));
    }

    public void selectCuratorLanguage(String language) throws InterruptedException {
        Thread.sleep(8000);
        WebElement menuItemButton = getDriver().findElement(By.xpath("(//input[contains(@class,'MuiSelect-nativeInput')])[5]"));
        click(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='" + language + "']"));
        jsClick(subject);
        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Apply']"));
        jsClick(saveOptions);
    }

    public void selectCuratorSME(String sme) throws InterruptedException {
        WebElement menuItemButton = getDriver()
                .findElements(By.cssSelector("div[aria-haspopup='listbox']"))
                .get(5);
        click(menuItemButton);
        Thread.sleep(2000);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='" + sme + "']"));
        jsClick(subject);
        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Save options']"));
        jsClick(saveOptions);
    }

    public void selectCuratorIPOwnership(String iPOwnership) throws InterruptedException {
        WebElement menuItemButton = getDriver()
                .findElements(By.cssSelector("div[aria-haspopup='listbox']"))
                .get(6);
        click(menuItemButton);
        Thread.sleep(2000);
        WebElement subject = getDriver().findElement(By.xpath("//li[text()='" + iPOwnership + "']"));
        jsClick(subject);
//        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Save options']"));
//        jsClick(saveOptions);
    }

    public void selectCuratorVarieties(String varieties) throws InterruptedException {
        WebElement menuItemButton = getDriver()
                .findElements(By.cssSelector("div[aria-haspopup='listbox']"))
                .get(7);
        click(menuItemButton);
        Thread.sleep(2000);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='" + varieties + "']"));
        jsClick(subject);
        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Save options']"));
        jsClick(saveOptions);
    }

    public void selectCuratorFleshColor(String fleshColor) throws InterruptedException {
        WebElement menuItemButton = getDriver()
                .findElements(By.cssSelector("div[aria-haspopup='listbox']"))
                .get(8);
        click(menuItemButton);
        Thread.sleep(2000);
        WebElement subject = getDriver().findElement(By.xpath("//li[text()='" + fleshColor + "']"));
        jsClick(subject);
//        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Save options']"));
//        jsClick(saveOptions);
    }



}
