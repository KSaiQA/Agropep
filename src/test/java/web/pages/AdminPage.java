package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.io.File;

public class  AdminPage extends BasePage {
    @FindBy(name = "name")
    private WebElement inputName;

    @FindBy(name = "role")
    private WebElement inputRole;

    @FindBy(name = "organization")
    private WebElement inputOrg;

    @FindBy(name = "phone")
    private WebElement inputPhoneNumber;

    @FindBy(name = "email")
    private WebElement inputEmail;

    @FindBy(xpath = "//button[text()='Add SME']")
    private WebElement btnAddSME;

    @FindBy(id = ":ra7:")
    private WebElement dropdDown_administrationType;

    @FindBy(xpath = "//button[text()='Add new SME']")
    private WebElement btnAddNewSME;

    @FindBy(xpath = "//button[text()='Cancel']")
    private WebElement btnCacel;

    @FindBy(css = "[data-testid='ArrowDropDownIcon']")
    private WebElement administrationTypeArrow;

    @FindBy(id = ":r0:")
    private WebElement administrationDropdown;

    @FindBy(xpath = "//tbody/tr/td[1]")
    private WebElement firstRowName;

    @FindBy(xpath = "//tbody/tr/td[3]")
    private WebElement firstOrgName;

    @FindBy(css = "#input-search")
    private WebElement searchBar;

    @FindBy(xpath = "//button[text()='Edit']")
    private WebElement linkFirstRow;

    @FindBy(xpath = "//button[text()='Save SME']")
    private WebElement btnSaveSME;

    @FindBy(xpath = "//button[text()='Remove SME']")
    private WebElement btnRemoveSME;

    @FindBy(xpath = "//td[text()='No data available']")
    private WebElement noDataDisplay;

    @FindBy(xpath = "//button[text()='Remove']")
    private WebElement btnRemovePopup;

    @FindBy(xpath = "Name is required.")
    private WebElement nameErrorMsg;

    @FindBy(xpath = "//p[text()='Role is required.']")
    private WebElement roleErrorMsg;

    @FindBy(xpath = "Organization is required.")
    private WebElement orgErrorMsg;

    @FindBy(xpath = "//p[text()='Phone Number is required.']")
    private WebElement phNumberErrorMsg;

    @FindBy(name = "linkedinLink")
    private WebElement inputLinkedIn;

    @FindBy(xpath = "//button[text()='Link']")
    private WebElement linkInLinkGrid;

    @FindBy(xpath = "//*[contains(text(),'already exists')]")
    private WebElement errorMsgForEmail;

    //Apps
    @FindBy(xpath = "//p[text()='Add apps']")
    private WebElement addAppsBtn;

    @FindBy(xpath = "//input[@name='title']")
    private WebElement inputTitle;

    @FindBy(xpath = "//input[@name='link']")
    private WebElement inputLink;

    @FindBy(xpath = "//div[text()='Upload Image']")
    private WebElement uploadImage;

    @FindBy(xpath = "//button[text()='Cancel']")
    private WebElement cancelBtn;

    @FindBy(id = "input-search")
    private WebElement searchInput;

    @FindBy(xpath = "(//tr/td)[2]")
    private WebElement appTitleInGrid;

    @FindBy(xpath = "//input[@name=\"title\"]")
    private WebElement inputTitleEdit;

    @FindBy(xpath = "//p[text()=\"Remove\"]")
    private WebElement removeBtn;

    //Add Content
    @FindBy(xpath = "//button[text()='Add content']")
    private WebElement addContentBtn;

    @FindBy(xpath = "(//tr/td)[1]")
    private WebElement contentTitleInGrid;

    @FindBy(xpath = "(//tbody/tr)[6]/td[1]")
    private WebElement comntentTitle;

    @FindBy(xpath = "//p[text()='Add item']")
    private WebElement addItemBtn;

    @FindBy(xpath = "(//div/img)[1]")
    private  WebElement pepsicoLogo;

    @FindBy(xpath = "(//span[text()='chevron_right'])[2]")
    private WebElement nextBtnRight;

    @FindBy(xpath = "(//button[text()='Replace'])[5]")
    private WebElement replaceBtn;

    @FindBy(xpath = "(//tbody/tr[7]/td)[1]")
    private WebElement replaceContentTitle;

    @FindBy(xpath = "//p[text()='Use this item']")
    private WebElement useThisItemBtn;

    @FindBy(xpath = "//button[text()='Replace']")
    private WebElement btnReplace;

    @FindBy(xpath = "(//p[text()='Remove'])[5]")
    private WebElement btnRemoveOnContent;

    @FindBy(xpath = "//button[text()='Remove']")
    private WebElement buttonRemove;



    public void clickOnAddNewSME() {
        jsClick(btnAddNewSME);
    }

    public void clickOnAddapp() {
        jsClick(addAppsBtn);
    }

    public void clickOnLinkedInLinkInGrid() {
        jsClick(linkInLinkGrid);
    }

    public void clickOnButtonRemovePopUp() {
        jsClick(btnRemovePopup);
    }

    public void clickOnButtonCancelPopUp() {
        jsClick(btnCacel);
    }

    public void enterName(String name) {
        typeAndCheck(inputName, name);
    }

    public void enteRole(String role) {
        typeAndCheck(inputRole, role);
    }

    public void enterOrganization(String org) {
        clear(inputOrg);
        typeAndCheck(inputOrg, org);
    }

    public void enterPhoneNumber(String phoneNumber) {
        typeAndCheck(inputPhoneNumber, phoneNumber);
    }

    public void enterEmail(String email) {
        typeAndCheck(inputEmail, email);
    }

    public void enterLinkedIn(String linkedInURL) {
        typeAndCheck(inputLinkedIn, linkedInURL);
    }

    public void clickOnAddSME() {
        scrollTo().element(btnAddSME);
        click(btnAddSME);
    }

    public String getNameText() {
        String name = getText(firstRowName);
        return name;
    }

    public String getOrgText() {
        String org = getText(firstOrgName);
        return org;
    }

    public String getRoleText() {
        String role = getText(inputRole);
        return role;
    }

    public String getEmailText() {
        String email = getText(inputEmail);
        return email;
    }

    public String getEmailErrorText() {
        String emailError = getText(errorMsgForEmail);
        return emailError;
    }

    public void searchText(String text) throws InterruptedException {
        Thread.sleep(3000);
        click(searchBar);
        clear(searchBar);
        typeAndCheck(searchBar, text);
    }

    public void clickOnEditLink() {
        jsClick(linkFirstRow);
    }

    public void clickOnSaveSME() {
        jsClick(btnSaveSME);
    }

    public void clickOnRemoveSME() {
        jsClick(btnRemoveSME);
    }

    public void noDataDisplayVisible() {
        isVisible(noDataDisplay);
    }

    public void clickOnRemovePopup() {
        jsClick(btnRemovePopup);
    }

    public void displayNameErrorMsg() {
        nameErrorMsg.isDisplayed();
    }

    public void displayRoleErrorMsg() {
        roleErrorMsg.isDisplayed();
    }

    public void dispalyOrganizationErrorMsg() {
        orgErrorMsg.isDisplayed();
    }

    public void displayphNumberErrorMsg() {
        phNumberErrorMsg.isDisplayed();
    }

    public void clickOnName() {
        click(inputName);
    }

    public void clickOnRole() {
        click(inputRole);
    }

    public void clickOnOrganization() {
        click(inputOrg);
    }

    public void clickOnPhoneNumber() {
        click(inputPhoneNumber);
    }

    public void clickOnEmail() {
        click(inputEmail);
    }


    @FindBy(id = ":rp:")
    private WebElement subjectDropdown;

    @FindBy(id = ":rk:")
    private WebElement addNewSubject;

    @FindBy(css = "input[placeholder='Enter new subject name']")
    private WebElement inputEnterSubjectName;

    @FindBy(css = "input[placeholder='Please Enter']")
    private WebElement inputUpdateSubject;

    @FindBy(xpath = "//button[text()='Add Subject']")
    private WebElement addSubjectBtn;

    @FindBy(xpath = "//button[text()='Save']")
    private WebElement saveBtn;

    @FindBy(xpath = "//button[text()='Remove subject']")
    private WebElement removeSubjectBtn;

    @FindBy(xpath = "//p[text()='Confirm']")
    private WebElement confirmBtn;

    @FindBy(css = "[data-option-index='0']")
    private WebElement firstSubject;

    @FindBy(xpath = "//*[contains(text(),' created')]")
    private WebElement successfulCreatedMsg;

    @FindBy(xpath = "//*[contains(text(),' updated')]")
    private WebElement successfulUpdatedMsg;

    @FindBy(xpath = "//*[contains(text(),' deleted')]")
    private WebElement successfulDeletedMsg;

    @FindBy(css = "[placeholder='Select a subject']")
    private WebElement inputSelectSubject;

    public void searchCreatedSubject(String updatedSubjectName) {
        click(inputSelectSubject);
        clear(inputSelectSubject);
        type(inputSelectSubject, updatedSubjectName);
    }


    public void enterUpdateSubjectName(String updatedSubjectName) {
        type(inputEnterSubjectName, updatedSubjectName);
    }

    public void clickOnSearchedSubject() {
        click(firstSubject);
    }

    public void clickOnAddSubject() {
        jsClick(addSubjectBtn);
    }

    public void clickOnSave() {
        click(saveBtn);
    }

    public void enterNewSubject(String newSubject) {
        type(inputEnterSubjectName, newSubject);
    }

    public void enterUpdatedSubjectName(String subjectName) throws InterruptedException {
        click(inputUpdateSubject);
        clear(inputUpdateSubject);
        Thread.sleep(3000);
        type(inputUpdateSubject, subjectName);
    }


    public void clickOnRemoveSubjectBtn() {
        click(removeSubjectBtn);
    }

    public void clickOnConfirmBtn() {
        click(confirmBtn);
    }

    public String getSuccessfulCreatedMsgText() {
        String createdMsg = getText(successfulCreatedMsg);
        return createdMsg;
    }

    public String getSuccessfulUpdatedMsgText() {
        String updatedMsg = getText(successfulUpdatedMsg);
        return updatedMsg;
    }

    public String getSuccessfulDeletedMsgText() {
        String updatedMsg = getText(successfulDeletedMsg);
        return updatedMsg;
    }

    public void clickOnSearchedSubject(String subjectName) {
        WebElement ele = getDriver().findElement(By.xpath("//div/div/ul/li[text()='" + subjectName + "']"));
        ele.click();
    }

    public void clearUpdatedSubjectName() {
        clear(inputUpdateSubject);
    }

    //Apps
    public void clickOnAddApps() {
        click(addAppsBtn);
    }

    public void enterTitle(String title) {
        type(inputTitle, title);
    }

    public void enterLink(String link) {
        type(inputLink, link);
    }

    public void uploadImage() {
        //uploadImage.sendKeys("\"src/test/resources/fileData/Thumbnail.jpg");
        File uploadFile = new File("src/test/resources/fileData/Thumbnail.jpg");
        WebElement fileInput = getDriver().findElement(By.cssSelector("input[type=file]"));
        fileInput.sendKeys(uploadFile.getAbsolutePath());
    }

    public void clickOnCancelBtn() {
        jsClick(cancelBtn);
    }

    public String getTitleText() {
        String titleText = getText(appTitleInGrid);
        return titleText;
    }

    public void enterUpdatedTitle(String title) {
        type(inputTitleEdit, title);
    }

    public void clickOnRemoveBtn() {
        jsClick((removeBtn));
    }

    // Add Content
    public void clickOnAddContent() {
        jsClick(addContentBtn);
    }

    public String getContentTitle() {
        String contentTitleText = getText(contentTitleInGrid);
        return contentTitleText;
    }

    public void clickOnContent() {
        jsClick(comntentTitle);
    }
    public String getContentName() {
        String titleName = getText(comntentTitle);
        return titleName;
    }

    public void clickOnAddItemBtn() {
        jsClick(addItemBtn);
    }

    public void clickOnPepsicoLogo() {
        jsClick(pepsicoLogo);
    }

    public void clickOnNextBtnRight() {

        jsClick(nextBtnRight);
    }

    public void clickOnReplceBtn() {
        jsClick(replaceBtn);
    }

    public void replaceContent() {
        jsClick(replaceContentTitle);
    }
    public String getReplacedContentName() {
        String titleName = getText(replaceContentTitle);
        return titleName;
    }

    public void clickOnUseThisItemBtn()  {
        jsClick(useThisItemBtn);
    }

    public void clickOnReplaceButtonOnPopup() {
        jsClick(btnReplace);
    }

    public void clickOnRemoveBtnOnContent() {
        jsClick(btnRemoveOnContent);
    }

    public void clickOnRemoveButton(){
        jsClick(buttonRemove);
    }
}
