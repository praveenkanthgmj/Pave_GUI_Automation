package com.example.stepdefinitions;

import com.example.utils.ConfigReader;
import com.example.pages.*;
import com.example.utils.BaseClass;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.Logger;
import testUtilities.LoggerHelper;
import com.example.context.TestContext;

public class LoginStepDefinitions extends BaseClass {
    // These page objects are created by the constructor
    private final LoginPage loginPage;
    private final HomePage homePage;
    private final MapperPage mapperPage;
    private final TrashPage trashPage;
    private final TestContext testContext;
    private static final Logger log = LoggerHelper.getLogger(LoginStepDefinitions.class);

    public LoginStepDefinitions(TestContext context) {
        this.testContext = context;
        // The driver is now available from the BaseClass
        this.loginPage = new LoginPage(driver, testContext);
        this.homePage = new HomePage(driver);
        this.mapperPage = new MapperPage(driver);
        this.trashPage = new TrashPage(driver);
    }

    @Given("the user navigate to the login page")
    public void NavigateToTheLoginPage() {
        try {
            // Driver should be initialized in a @Before hook for best practice
            initializeDriver();
            String URL = ConfigReader.getBaseUrl();
            navigateTo(URL);
           
            // No need to create new LoginPage() here
            loginPage.displayPopup();
            takeScreenshotAndLogToExtentReport("Login page verification", "pass");
        } catch (Exception e) {
            log.error("Error " + e);
            takeScreenshotAndLogToExtentReport("Login page verification", "fail");
        }
    }

    @Then("the user validate the page title as expected")
    public void ValidateThePageTitleAsExpected() {
        // No need to create new HomePage() here
        homePage.getPageTitle();
    }



    @Then("the user perform search {string} in search bar")
    public void PerformSearchInSearchBar(String projectName) {
        // No need to create new LoginPage() here
        loginPage.searchProject(projectName);
    }

    @Then("the user extracts the project ID for {string} from the main projects page")
    public void theUserExtractsTheProjectID(String projectName) {
        String projectId = loginPage.extractProjectId(projectName);
        testContext.extractedPrjId = projectId;
    }

    @Then("the user click trash icon and navigate to trash page")
    public void ClickTrashIconAndNavigateToTrashPage() {
        // No need to create new HomePage() here
        homePage.clickTrash();
    }

    @Then("the user performs a search in Trash search bar")
    public void performSearchForDeletedProject() {
        String idToSearch = testContext.extractedPrjId;
        loginPage.searchAndSelectProjectInRestore(idToSearch);
    }

    @Then("user upload the file {string} and validate")
    public void upload_the_file_and_validate(String project) {
        // No need to create new HomePage() here
        if (!project.endsWith(".zip")) {
            project += ".zip";
        }
        homePage.uploadProject(project);
    }

    @Then("the user restore the project{string} from the Trash folder")
    public void RestoresTheProjectFromTheTrashFolder(String project) throws InterruptedException {
        // No need to create new TrashPage() here
        trashPage.clickRestore(project);
    }

    @Then("the user validates the project is restored")
    public void ValidatesWeatherProjectIsRestored() {
        // No need to create new HomePage() here
        homePage.backToHome();
        homePage.refreshPage();
    }

    @Then("the user delete the project{string}")
    public void DeletesTheProject(String project) {
        loginPage.deleteProjectAndExtractId(project);
    }


    @Then("the user download the project{string}")
    public void DownloadsTheProject(String project) {
        loginPage.downloadProject(project);
    }

    @Then("the user validate all the accelerator for the project{string}")
    public void ValidateAllTheAcceleratorForTheProject(String projectName) throws InterruptedException {
        homePage.clickAcceleratorTab(projectName);
        homePage.clickAccelerator("Schema->Avro");
        homePage.clickAvroSchemaFile();
        homePage.clickAccelerator("XSLT Files");
        homePage.clickXsltfile();
        homePage.clickAccelerator("Connector Config");
        homePage.clickConnectorConfig();
        homePage.clickAccelerator("Mapping Documents");
        // No need to create new MapperPage() here
        // mapperPage.executeDownloads();
        homePage.clickAccelerator("API Code");
        homePage.clickAPI();
    }

    @Then("the user navigates back to Home page")
    public void NavigatesBackToHomePage() {
        homePage.backToHome();
    }

    @Then("the user click on the userGuide icon in Homepage and validate")
    public void ClickOnTheUserGuideIconInHomepageAndValidate() {
        homePage.clickUserGuideIcon();
        homePage.isDisplayed();
        homePage.displayPopup();
        takeScreenshotAndLogToExtentReport("User-guide verification", "info");
    }
}