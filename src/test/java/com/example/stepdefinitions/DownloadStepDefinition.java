package com.example.stepdefinitions;

import com.example.context.TestContext;
import com.example.pages.DownloadsPage;
import com.example.pages.KafkaAccPage;
import com.example.pages.LoginPage;
import com.example.utils.BaseClass;
import io.cucumber.java.en.Then;
import org.junit.Assert;

public class DownloadStepDefinition extends BaseClass {
    private TestContext testContext;
    private LoginPage loginPage;
    private KafkaAccPage kafkaAccPage;
    private DownloadsPage downloadsPage;

    public DownloadStepDefinition(TestContext context) {
        this.testContext = context;
        this.loginPage = new LoginPage(driver, context);
        this.kafkaAccPage = new KafkaAccPage(driver);
        this.downloadsPage = new DownloadsPage(driver);
    }

    @Then("the user finalizes the {string} download for {string} from the Downloads page")
    public void theUserFinalizesTheDownload(String fileType, String projectName) {
        String expectedProjectId = testContext.extractedPrjId;
        Assert.assertNotNull("Project ID was not extracted in a previous step.", expectedProjectId);

        downloadsPage.navigateToDownloadsPage();
        downloadsPage.findAndDownloadFile(projectName, fileType, expectedProjectId);
    }
}
