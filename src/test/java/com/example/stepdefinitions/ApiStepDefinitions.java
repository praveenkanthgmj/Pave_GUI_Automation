package com.example.stepdefinitions;

import com.example.pages.ApiPage;
import com.example.utils.BaseClass;
import io.cucumber.java.en.Then;

import java.io.IOException;

public class ApiStepDefinitions extends BaseClass {
    private ApiPage api;


    @Then("the user navigates to API accelerator page {string}")
    public void click_on_Connector(String projectName) throws InterruptedException {
        api = new ApiPage(driver);
        api.selectApitab(projectName);
    }

    @Then("the user validate Total APIs")
    public void validateTotalApi() throws InterruptedException {
        api = new ApiPage(driver);
        api.validate_totalApis();
    }

    @Then("the user initiates the {string} download for project {string} from the Api page")
    public void theUserInitiatesTheDownloadFromAPIPage(String fileType, String projectName) {
        api.initiateAllFilesDownloadApi();
    }

    @Then("the user navigates back to API accelerator page {string}")
    public void selectAPItabIcon(String projectName) throws InterruptedException {
        api.selectApiTabIcon(projectName);
    }

    @Then("Download API output file")
    public void downloadAPiFile() {
        api = new ApiPage(driver);
        api.DownloadApifile();
    }

    @Then("Verify API output file content {string}")
    public void checkApiFile(String filename) throws IOException, InterruptedException {
        api = new ApiPage(driver);
        api.checkFile(filename);
    }
}