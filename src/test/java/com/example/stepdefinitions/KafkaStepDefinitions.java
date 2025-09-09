package com.example.stepdefinitions;

import com.example.context.TestContext;
import com.example.pages.DownloadsPage;
import com.example.pages.KafkaAccPage;
import com.example.pages.LoginPage;
import com.example.utils.BaseClass;
import io.cucumber.java.en.Then;

import java.io.IOException;

public class KafkaStepDefinitions extends BaseClass {

    private TestContext testContext;
    private LoginPage loginPage;
    private KafkaAccPage kafkaAccPage;
    private DownloadsPage downloadsPage;

    public KafkaStepDefinitions(TestContext context) {
        this.testContext = context;
        this.loginPage = new LoginPage(driver, context);
        this.kafkaAccPage = new KafkaAccPage(driver);
        this.downloadsPage = new DownloadsPage(driver);
    }

    @Then("the user initiates the {string} download for project {string} from the Kafka page")
    public void theUserInitiatesTheDownload(String fileType, String projectName) {
        kafkaAccPage.initiateDownload();
    }

    @Then("the user navigates to Kafka accelerator page {string}")
    public void click_on_Kafka_page(String projectName) throws InterruptedException {
        kafkaAccPage.selectKafkatab(projectName);
    }

    @Then("the user navigates  Back to Kafka accelerator page {string}")
    public void selectKafkatabIcon(String projectName) throws InterruptedException {
        kafkaAccPage.selectKafkatabIcon(projectName);
    }

    @Then("the user validate Kafka Total Queues & Topics value")
    public void validatetotalqueandtopic() throws InterruptedException {
        kafkaAccPage.Kafka_validate_QueAndTopic();
    }

    @Then("the user click on Kafka view button")
    public void click_Kafka_Viewbutton() throws InterruptedException {
        kafkaAccPage.Kafka_viewButton();
    }

    @Then("Verify Kafka Topic Resource count")
    public void kafkatopicResourceCount() throws InterruptedException {
        kafkaAccPage.Kafka_topicCountCheck();
    }

    @Then("Verify Shell Script kafka topic create count")
    public void kafkaShellTopicCount() throws InterruptedException {
        kafkaAccPage.Kafka_shellscripttopicCountCheck();
    }

    @Then("Verify Flink Jobs tab")
    public void kafkaFlinkJobstab() throws InterruptedException {
        kafkaAccPage.Kafka_FlinkJobs();
    }

    @Then("Closing Kafka topic configuration window")
    public void closeKafkawindow() {
        kafkaAccPage.closeKafkaWindow();
    }

    @Deprecated
    @Then("Download Kafka output file download")
    public void downloadkafkafile() {
        kafkaAccPage.initiateDownload();
    }

    @Then("Verify Kafka output file content {string}")
    public void checkkafkafile(String filename) throws IOException, InterruptedException {
        kafkaAccPage.checkFile(filename);
    }
}
