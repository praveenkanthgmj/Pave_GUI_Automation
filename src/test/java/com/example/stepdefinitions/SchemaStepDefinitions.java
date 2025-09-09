package com.example.stepdefinitions;


import com.example.pages.SchemaPage;
import com.example.utils.BaseClass;
import io.cucumber.java.en.Then;

import java.io.IOException;

public class SchemaStepDefinitions extends BaseClass {

    private SchemaPage schema;

    @Then("the user navigates to Schema accelerator page {string}")
    public void click_on_Schema_page(String projectName) throws InterruptedException {
        schema = new SchemaPage(driver);
        schema.selectSchema(projectName);
    }

    @Then("the user initiates the {string} download for project {string} from the Schema page")
    public void theUserInitiatesTheDownloadFromSchemaPage(String fileType, String projectName) {
        schema.initiateAllFilesDownloadSchema();
    }

    @Then("Download Schema output file download")
    public void downloadSchemafile() throws InterruptedException {
        schema = new SchemaPage(driver);
        schema.Downloadschemafile();
    }

    @Then("the user navigates  Back to Schema accelerator page {string}")
    public void selectSchematabIcon(String projectName) throws InterruptedException {
        schema.selectSchemaTabIcon(projectName);
    }

    @Then("Verify Schema output file content {string} against UI and expected output file")
    public void checkschemafile(String filename) throws IOException, InterruptedException {
        schema = new SchemaPage(driver);
        schema.checkFile(filename);
    }
}
