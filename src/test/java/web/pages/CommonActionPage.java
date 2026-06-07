package web.pages;

import com.testing.pepsico.config.ConfigProperties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.Random;

import static com.testing.pepsico.elements.Elements.clickabilityOf;

public class CommonActionPage extends BasePage {

    ConfigProperties configProperties = new ConfigProperties();

    @FindBy(xpath = "(//p[text()='Administration'])[1]")
    private WebElement administrationMenuItem;


    private String buttonXPath = "//button[@role='button'][text()='labelText'] | //button[text()='labelText']";

    public void clickOnButton(String btnLabelText) {
        WebElement btnElement = By.xpath(buttonXPath.replace("labelText", btnLabelText)).findElement(getDriver());
        scrollTo().element(btnElement);
        waitFor(clickabilityOf(btnElement));
        click(btnElement);
    }

    public void buttonShouldBeDisplayed(String btnLabelText) {
        WebElement btnElement = By.xpath(buttonXPath.replace("labelText", btnLabelText)).findElement(getDriver());
        scrollTo().element(btnElement);
        isVisible(btnElement);
    }

    public void selectMenuItem(String menuItem) {
        WebElement menuItemButton = getDriver().findElement(By.xpath("//p[text()='" + menuItem + "']"));
        //scrollTo().element(menuItemButton);
        jsClick(menuItemButton);
    }

    public void selectTheAdministrationType(String administrationType) {
        WebElement menuItemButton = getDriver().findElement(By.cssSelector(".dropdown-input-row"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement adminType = getDriver().findElement(By.xpath("//span[text()='" + administrationType + "']"));
        click(adminType);
    }

    public String randomInteger() {
        Random rand = new Random();
        // Generate random integers in range 0 to 9999
        int randomInteger = rand.nextInt(10000);
        return String.valueOf(randomInteger);
    }

    public String getTitle() {
        switchToTab(2);
        String title = getDriver().getCurrentUrl();
        return title;
    }
    public void switchToMainTab() {
        switchToTab(1);
    }

    public void selectUploadContent(String uploadContent) {
        WebElement contentType = getDriver().findElement(By.xpath("//label[text()='" + uploadContent + "']"));
        jsClick(contentType);
    }


    public void selectMoveToArtifact(String artifactText) {
        WebElement menuItemButton = getDriver().findElement(By.cssSelector("input[placeholder='Please select']"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement artifactType = getDriver().findElement(By.xpath("//div/div/ul/li[text()='" + artifactText + "']"));
        jsClick(artifactType);
    }

    public void selectVisibility(String visibility) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//label[text()='" + visibility + "']"));
        jsClick(visibilityType);
    }

    public void selectSubject(String subjectName) {
        WebElement menuItemButton = getDriver().findElement(By.xpath("(//*[contains(@class,'dropdown-input-row')])[1]"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='"+subjectName+"']"));
        jsClick(subject);
//        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Apply']"));
//        jsClick(saveOptions);
    }

    public void selectSector(String sector) {
        WebElement menuItemButton = getDriver().findElement(By.xpath("(//*[contains(@class,'dropdown-input-row')])[2]"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='"+sector+"']"));
        jsClick(subject);
//        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Apply']"));
//        jsClick(saveOptions);
    }

    public void selectCountries(String country) {
        WebElement menuItemButton = getDriver().findElement(By.xpath("(//*[contains(@class,'dropdown-input-row')])[3]"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='"+country+"']"));
        jsClick(subject);
//        WebElement saveOptions = getDriver().findElement(By.xpath("//button[text()='Apply']"));
//        jsClick(saveOptions);
    }

    public void selectContentLevel(String contentLevel) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//label[text()='" + contentLevel + "']"));
        jsClick(visibilityType);
    }

    public void selectCropType(String croptype) throws InterruptedException {
        WebElement menuItemButton = getDriver().findElement(By.xpath("(//*[contains(@class,'dropdown-parent')])[1]"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        Thread.sleep(3000);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='"+croptype+"']"));
        jsClick(subject);
    }

    public void selectDisclaimer(String disclaimer) {
        WebElement menuItemButton = getDriver().findElement(By.cssSelector(".dropdown-parent"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='"+disclaimer+"']"));
        jsClick(subject);
    }

    public void selectLanguageSummaryLang(String language) {
        WebElement menuItemButton = getDriver().findElement(By.xpath("(//input[@placeholder='Search...'])[2]"));
        jsClick(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='"+language+"']"));
        jsClick(subject);
    }
    public void scrollToElement() {
        WebElement nextButton = getDriver().findElement(By.xpath("//span[text()='chevron_right'])[2]"));
        click(nextButton);
        scrollTo().element(nextButton);
    }

    public void searchText(String searchText) throws InterruptedException {
        WebElement visibilityType = getDriver().findElement(By.cssSelector("input[data-testid='input-search']"));
        System.out.println("Searched Text: "+searchText);
        jsClick(visibilityType);
        Thread.sleep(2000);
        type(visibilityType, searchText);

    }

    public void searchTextCurator(String searchText) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//input[@placeholder='Type a search keyword']"));
        jsType(visibilityType, searchText);
    }

    public void clickOnSearchBox(String searchText) throws InterruptedException {
        System.out.println("Entering the text: "+searchText);
        WebElement visibilityType = getDriver().findElement(By.cssSelector("#input-search"));
//        jsClear(visibilityType);
        jsClick(visibilityType);
        jsType(visibilityType, searchText);
        Thread.sleep(5000);

    }

    public void clickOnSearch(String searchText) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//*[contains(text(), '"+searchText+"')]"));
        click(visibilityType);
    }

    public void successMessage(String message) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//*[contains(text(), '"+message+"')]"));
        jsClick(visibilityType);
    }

    public void invitationSuccessMessage(String message) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//p[contains(text(), '"+message+"')]"));
        isVisible(visibilityType,2000);
    }
    public void appRemovedSuccessMessage(String message) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//p[text()='"+message+"']"));
        isVisible(visibilityType,2000);
    }

    public void selectContentHistory(String content) {
        WebElement menuItemButton = getDriver().findElement(By.cssSelector("[value='Pending Approvals']"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//*[text()='"+content+"']"));
        jsClick(subject);
    }

    public void clickOnTitleInGrid(String titleName) {
        WebElement titleNameInGrid = getDriver().findElement(By.xpath("//td[text()='"+titleName+"']"));
        click(titleNameInGrid);
    }
    public void sameNameAlreadyExistMessage(String message) {
        WebElement visibilityType = getDriver().findElement(By.xpath("//p[text()='"+message+"']"));
        isVisible(visibilityType,2000);
    }

    public void reloadApplication() {
        getDriver().navigate().refresh();
    }

    public void allTheElementsAreDisplayedPendingApproval() throws InterruptedException {
        getDriver().findElement(By.xpath("//p[text()='Internal']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Automation Subject']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='PFNA']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Canada']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='English']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Automation Document Notes']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Test Admin' or text()='91120417']")).isDisplayed();
    }

    public void allTheElementsAreDisplayedCuratorPendingApproval(String contentType) throws InterruptedException {
        if(contentType.equalsIgnoreCase("document")){
            Thread.sleep(1000);
            getDriver().findElement(By.xpath("//p[text()='Document']")).isDisplayed();
        }else{
            Thread.sleep(1000);
            getDriver().findElement(By.xpath("//p[text()='Link']")).isDisplayed();
        }
        getDriver().findElement(By.xpath("//p[text()='PFNA']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='Canada']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='Test Admin' or text()='91120417']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='Internal']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='1']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='2']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='Potato']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='Automation Summary Notes']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='farming']")).isDisplayed();
        getDriver().findElement(By.xpath("//p[text()='Automation Subject']")).isDisplayed();
    }

    public void selectExtInvitationCountry(String country) {
        WebElement menuItemButton = getDriver().findElement(By.name("countryId"));
        click(menuItemButton);
        scrollTo().element(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//li[text()='"+country+"']"));
        jsClick(subject);
    }

    public void isDisplayed(String text) {
        WebElement menuItemButton = getDriver().findElement(By.xpath("//*[contains(text(),'"+text+"')]"));
    }

    public void selectCuratorValuesMenu(String subMenu) throws InterruptedException {
        Thread.sleep(8000);
        WebElement menuItemButton = getDriver().findElement(By.cssSelector("[placeholder='Select One']"));
        click(menuItemButton);
        WebElement subject = getDriver().findElement(By.xpath("//span[text()='" + subMenu + "']"));
        jsClick(subject);
    }

    public void allTheElementsAreDisplayedInCurator(String contentType) throws InterruptedException {
        if(contentType.equalsIgnoreCase("link")) {
            getDriver().findElement(By.xpath("//p[text()='LINK']")).isDisplayed();
        } else {
            getDriver().findElement(By.xpath("//p[text()='DOCUMENT']")).isDisplayed();
        }
        getDriver().findElement(By.xpath("//p[text()='PFNA']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Canada']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Test Admin']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Internal']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='1']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='3']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Corn']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Automation Summary Notes']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Automation Subject']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='farming']")).isDisplayed();
    }

    public void allTheElementsAreDisplayedInCuratorEdit(String contentType) throws InterruptedException {
        getDriver().findElement(By.xpath("(//input[@checked])[1]")).isDisplayed();
        Thread.sleep(3000);
        getDriver().findElement(By.xpath("//div[text()='Automation Subject']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//div[text()='PFNA']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//div[text()='Canada']")).isDisplayed();
        Thread.sleep(1000);
//        getDriver().findElement(By.xpath("//div[text()='English']")).isDisplayed();
//        Thread.sleep(1000);
        getDriver().findElement(By.xpath("(//input[@checked])[2]")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.cssSelector("input[value='Potato']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//textarea[text()='farming']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//div[text()='Automation Document Notes']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//div[text()='Automation Summary Notes']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.cssSelector("input[value='Disclaimer 1']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("(//input[@checked])[3]")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Test Admin' or text()='91120417']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//button[text()='Approve']")).isDisplayed();
    }

    public void verifyDeniedHistoryElements(String contentType) throws InterruptedException {
        String contentTitleLink = configProperties.getProperty("contentLink");
        String contentTitleDoc = configProperties.getProperty("contentDoc");

        getDriver().findElement(By.xpath("//p[text()='91120417' or text()='Test Admin']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Automation Rejection']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Internal']")).isDisplayed();
        Thread.sleep(1000);

        if(contentType.contains("link")){
            System.out.println("Search Content Link: " + contentTitleLink);
            getDriver().findElement(By.xpath("//p[text()='"+contentTitleLink+"']")).isDisplayed();
        } else {
            System.out.println("Search Content Doc: " + contentTitleDoc);
            getDriver().findElement(By.xpath("//p[text()='"+contentTitleDoc+"']")).isDisplayed();
        }

        Thread.sleep(3000);
        getDriver().findElement(By.xpath("//p[text()='Automation Subject']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='Canada']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='3']")).isDisplayed();
        Thread.sleep(1000);
        getDriver().findElement(By.xpath("//p[text()='farming']")).isDisplayed();
        Thread.sleep(1000);


    }
}
