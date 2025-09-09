package com.example.stepdefinitions;

import com.example.pages.XsltPage;
import com.example.utils.BaseClass;
import io.cucumber.java.en.Then;

import java.io.IOException;


public class XsltStepDefinitions extends BaseClass {

    private XsltPage xslt;

    @Then("the user navigates to Xslt accelerator page {string}")
    public void click_on_Xslt_page(String projectName) throws InterruptedException {
        xslt = new XsltPage(driver);
        xslt.selectXslt(projectName);
    }

    @Then("the user initiates the {string} download for project {string} from the Xslt page")
    public void theUserInitiatesTheDownloadFromSchemaPage(String fileType, String projectName) {
        xslt.initiateAllFilesDownloadXslt();
    }

    @Then("the user navigates  Back to Xslt accelerator page {string}")
    public void selectXslttabIcon(String projectName) throws InterruptedException {
        xslt.selectXsltTabIcon(projectName);
    }

    @Then("Download Xslt output file download {string}")
    public void downloadXsltfile(String projectName) throws InterruptedException, IOException {
        xslt = new XsltPage(driver);
        xslt.Downloadxsltfile(projectName);
    }

    @Then("Verify Xslt output file content {string} against UI and expected output file")
    public void checkxsltfile(String filename) throws IOException, InterruptedException {
        xslt = new XsltPage(driver);
        xslt.checkFile(filename);
    }

    @Then("the user validate XML transform for xslt files for {string} the file {string}")
    public void theUserValidateXMLTransformForXsltFilesForTheProjectName(String projName, String file) throws InterruptedException {
        xslt = new XsltPage(driver);
        xslt.searchProject(file);
        xslt.handleXsltXmlTransform(projName, file);
    }

    @Then("the user check for XML transform upload succesfull")
    public void theUserCheckValidateXMLTransformUploadSuccess() {
        xslt = new XsltPage(driver);
        xslt.checkxsltktransformsuccess();
    }


}
