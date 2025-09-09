package com.example.stepdefinitions;
import com.example.pages.ConnectorConfigPage;
import com.example.utils.BaseClass;
import io.cucumber.java.en.Then;
import java.io.IOException;

public class ConnectorConfigDefinitions extends BaseClass {

    private ConnectorConfigPage connector;


    @Then("the user navigates to Connector accelerator page {string}")
    public void click_on_Connector(String projectName) throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.selectConnectortab(projectName);
    }
    @Then("the user navigates back to Connector accelerator page {string}")
    public void selectXslttabIcon(String projectName) throws InterruptedException {
        connector.selectConnectorTabIcon(projectName);
    }

    @Then("the user validate Connectors Total Connections")
    public void validatetotalConnectors() throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.validate_totalConnectors();
    }
    @Then("the user click on Connector view button")
    public void click_Connector_Viewbutton() throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.Connector_viewButton();
    }
    @Then("the user initiates the {string} download for project {string} from the Connector page")
    public void theUserInitiatesTheDownloadFromConnectorPage(String fileType, String projectName) {
        connector.initiateAllFilesDownloadConnector();
    }
    @Then("Verify Connection Configuration Count")
    public void ConnectionConfigCountCount() throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.Connector_ConnectionConfigCountCheck();
    }

    @Then ("Verify Confluent Connectors count")
    public  void ConfluentConnectorsCheck() throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
    }
    @Then ("Verify Connectors Kafka Topic Resource count")
    public  void Connector_cfk_topic_resources() throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.Connector_cfk_topic_resources();
    }
    @Then ("Verify Connectors Shell Script kafka topic create count")
    public  void kafkaShellTopicCount() throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.Connector_shellscripttopicCountCheck();
    }
    @Then ("Closing Connector config window")
    public  void closeConnectorwindow() throws InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.closeConnectorWindow();
    }
    @Then ("Download Connector output file download")
    public  void downloadConnectorfile() {
        connector = new ConnectorConfigPage(driver);
        connector.DownloadConnectorfile();
    }
    @Then ("Verify Connector output file content {string}")
    public  void checkConnectorfile(String filename) throws IOException, InterruptedException {
        connector = new ConnectorConfigPage(driver);
        connector.checkFile(filename);
    }


}
