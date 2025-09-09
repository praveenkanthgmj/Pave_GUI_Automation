package com.example.stepdefinitions;

import com.example.pages.MapperPage;
import com.example.utils.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.io.IOException;

public class MapperStepDefinitions extends BaseClass {
    private MapperPage mapper;

    @Then("the user navigates to Mapper accelerator page {string}")
    public void click_on_Mapper(String projectName) throws InterruptedException {
        mapper = new MapperPage(driver);
        mapper.selectMappertab(projectName);
    }

    @Then("the user initiates the {string} download for project {string} from the Mapper page")
    public void theUserInitiatesTheDownloadFromMapperPage(String fileType, String projectName) {
        mapper.initiateAllFilesDownloadMapper();
    }

    @Then("the user navigates back to Mapper accelerator page {string}")
    public void selectMappertabIcon(String projectName) throws InterruptedException {
        mapper.selectMapperTabIcon(projectName);
    }

    @Then("the user validate Mapper")
    public void validateMapper() throws InterruptedException {
        mapper = new MapperPage(driver);
        mapper.validate_Mapper();
    }

    @Then("the user click on Mapper view button")
    public void click_Mapper_ViewButton() throws InterruptedException {
        mapper = new MapperPage(driver);
        mapper.Mapper_viewButton();
    }

    @Then("Download Mapper output file")
    public void downloadMapperFile() {
        mapper = new MapperPage(driver);
        mapper.DownloadMapperfile();
    }

    @Then("Verify Mapper output file content {string}")
    public void checkMapperFile(String filename) throws IOException, InterruptedException {
        mapper = new MapperPage(driver);
        mapper.checkFile(filename);
    }

    @And("the user validates the Use Case diagrams {string}")
    public void theUserValidatesTheUseCaseDiagrams(String projectName) throws InterruptedException {
        mapper = new MapperPage(driver);
        mapper.VerifyUsecase(projectName);
    }

    @And("the user validates the Process diagrams {string}")
    public void theUserValidatesTheProcessDiagrams(String projectName) throws InterruptedException {
        mapper.VerifyProcesses(projectName);
    }

}
