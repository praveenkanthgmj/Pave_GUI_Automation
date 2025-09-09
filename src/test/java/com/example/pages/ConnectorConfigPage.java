package com.example.pages;

import com.example.utils.BaseClass;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ConnectorConfigPage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(ConnectorConfigPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    private By Connector_Column = By.xpath("//button[contains(text(),'Columns')]");
    private By Connector_Column_selectall = By.xpath("(//label[contains(text(),'Select All')])[1]/input");
    private By ConnectorCheckboxLocator = By.xpath("//tr/td/div[text()='Success']/preceding::td/input[@type='checkbox']");
    private By No_ofTotalConnections = By.xpath("//*[@class='table-group-divider']/tr/td[8]/div");
    private By No_ofDuplicateCon = By.xpath("//*[@class='table-group-divider']/tr/td[9]/div");
    private By No_ofFailedCon = By.xpath("//*[@class='table-group-divider']/tr/td[10]/div");
    private By No_ofProcessedCon = By.xpath("//*[@class='table-group-divider']/tr/td[11]/div");
    private By No_ofMissingCon = By.xpath("//*[@class='table-group-divider']/tr/td[12]/div");
    private By getConnConfigCount = By.xpath("//span[contains(., 'properties:')]");
    private By downloadButton = By.xpath("//button[@class='cloud-download'][1]");
    private By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private By getConnectorShellscripttopicCount = By.xpath("//td[contains(., 'confluent kafka topic create')]");
    private By checkboxall = By.xpath("(//*[@class=\"table-responsive\"]/div//input)[1]");
    private By successPopup = By.xpath("//div[contains(text(), 'Download request accepted.')]");
    private By dropdown_pageRecord = By.xpath("//*[@id='recordsPerPage']");
    private By downldButton = By.xpath("//button[@class='cloud-download'][1]");
    private By TableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
    private static By viewButton = By.xpath("//button[@class='btn-view']");
    private static int Exp_No_ofTotalConnections;
    private static int ActNo_ofProcessedConnection;

    public ConnectorConfigPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(300));
    }

    public void selectConnectortab(String projectName) throws InterruptedException {

        log.info(" ██████╗  ██████╗ ███╗   ██╗███╗   ██╗███████╗ ██████╗ ████████╗ ██████╗  ██████╗ ");
        log.info("██╔════╝ ██╔═══██╗████╗  ██║████╗  ██║██╔════╝██╔════╝    ██╔══╝██╔═══██╗██╔═══██╗");
        log.info("██║      ██║   ██║██╔██╗ ██║██╔██╗ ██║█████╗  ██║         ██║   ██║   ██║██████╔╝");
        log.info("██║      ██║   ██║██║╚██╗██║██║╚██╗██║██╔══╝  ██║         ██║   ██║   ██║██╔══██╗");
        log.info("╚██████  ╚██████╔╝██║ ╚████║██║ ╚████║███████╗╚██████╔    ██║   ╚██████╔╝██║  ██╗");
        log.info(" ╚═════╝  ╚═════╝ ╚═╝  ╚═══╝╚═╝  ╚═══╝╚══════╝ ╚═════╝    ╚═╝    ╚═════╝ ╚═╝  ╚═╝");

        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[4]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");
        try {
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            takeScreenshotAndLogToExtentReport("Verification of Connector Config Generator output", "pass");
            Thread.sleep(1500);
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Connector Success Icon not found for project: " + projectName + ".zip", "fail");
            Thread.sleep(1500);
            return;
        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Connector tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Connector tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e);
        }
        log.info("⏳ Waiting for Connector Content table to load...");
        Thread.sleep(1500);
    }

    public void initiateAllFilesDownloadConnector() {
        log.info("👉 Setting page records to 100...");
        Select recordsDropdown = new Select(driver.findElement(dropdown_pageRecord));
        recordsDropdown.selectByVisibleText("100");

        log.info("⏳ Waiting for all checkboxes to be available after page reload...");
        WebElement selectAllCheckbox = wait.until(ExpectedConditions.elementToBeClickable(checkboxall));

        if (!selectAllCheckbox.isSelected()) {
            // Updated log message for Connector context
            log.info("👉 Selecting the 'select all' checkbox for Connector files.");
            selectAllCheckbox.click();
        } else {
            log.info("✅ 'Select all' checkbox was already selected.");
        }

        log.info("👉 Clicking the 'Initiate Download' button...");
        wait.until(ExpectedConditions.elementToBeClickable(downldButton)).click();

        try {
            log.info("⏳ Waiting for 'Download request accepted' message to appear...");
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(successPopup));
            log.info("✅ Download request success message appeared: {}", successMsgElement.getText());
            // Updated comment for Connector context
            // takeScreenshotAndLogToExtentReport("Downloading Connector file output", "pass");

            log.info("⏳ Waiting for request success message to disappear...");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successPopup));
            log.info("✅ Download request success message disappeared.");

        } catch (TimeoutException e) {
            log.error("❌ Download request was not successful: Success message did not appear in time.");
            // takeScreenshotAndLogToExtentReport("Downloading Connector file output", "fail");
            // Updated error message for Connector context
            throw new AssertionError("Connector file download request failed because the success message did not appear.", e);
        }
    }

    public void selectConnectorTabIcon(String projectName) {
        // This generic XPath assumes the UI structure is consistent for XSLT files.
        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[4]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");

        try {
            log.info("⏳ Waiting for Connector Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));

            log.info("👉 Clicking Success Icon for Connector '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Connector Success Icon Clicked.");

            takeScreenshotAndLogToExtentReport("Verification of Connector Config Generator output", "pass");
            Thread.sleep(1500); // Kept to match the original pattern

        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Connector Success Icon not found for project: " + projectName + ".zip", "fail");
            return; // Gracefully exit if the icon isn't found

        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Connector tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Connector tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e); // Fail the test for any other error
        }

        log.info("⏳ Waiting for Connector Content table to load...");
        // Ensure 'TableLocator' is a valid locator on the XSLT details page.
        wait.until(ExpectedConditions.presenceOfElementLocated(TableLocator));
        log.info("✅ Connector Content table is present.");
    }

    public void validate_totalConnectors() throws InterruptedException {
        WebElement clmcheckbox = driver.findElement(Connector_Column_selectall);
        if (!clmcheckbox.isSelected()) {
            driver.findElement(Connector_Column).click();
            driver.findElement(Connector_Column_selectall).click();
            driver.findElement(Connector_Column).click();
        }
        log.info("👉 Selecting Connector file checkbox...");
        wait.until(ExpectedConditions.elementToBeClickable(ConnectorCheckboxLocator));
        WebElement checkbox = driver.findElement(ConnectorCheckboxLocator);
        if (!checkbox.isSelected()) {
            driver.findElement(ConnectorCheckboxLocator).click();
        }
        log.info("✅ Connector file checkbox selected.");
        Thread.sleep(1500);
        String ActNo_ofTotalConnections_CountInstring = driver.findElement(No_ofTotalConnections).getText();
        String No_ofDuplicateCon_CountInstring = driver.findElement(No_ofDuplicateCon).getText();
        String No_ofFailedCon_CountInstring = driver.findElement(No_ofFailedCon).getText();
        String No_ofProcessedCon_CountInstring = driver.findElement(No_ofProcessedCon).getText();
        String No_ofMissingCon_CountInstring = driver.findElement(No_ofMissingCon).getText();
        ActNo_ofProcessedConnection = Integer.parseInt(No_ofProcessedCon_CountInstring);
        int Exp_No_ofTotalConnections = Integer.parseInt(No_ofDuplicateCon_CountInstring) + Integer.parseInt(No_ofFailedCon_CountInstring) + Integer.parseInt(No_ofProcessedCon_CountInstring) + Integer.parseInt(No_ofMissingCon_CountInstring);
        log.info("👉 Expected Total Queues & Topics :" + Exp_No_ofTotalConnections);
        int ActNo_ofTotalConnections = Integer.parseInt(ActNo_ofTotalConnections_CountInstring);
        log.info("👉 Actual Total Queues & Topics :" + ActNo_ofTotalConnections);
        try {
            Assert.assertEquals(Exp_No_ofTotalConnections, ActNo_ofTotalConnections);
            log.info("✅ Actual and Expected value equal");
            takeScreenshotAndLogToExtentReport("validate Total Connectors ", "pass");
        } catch (Exception e) {
            log.error("Exception occurred" + e);
            takeScreenshotAndLogToExtentReport("validate Total Connectors", "fail");
        }
    }

    public void Connector_viewButton() throws InterruptedException {
        WebElement checkbox = driver.findElement(ConnectorCheckboxLocator);
        if (!checkbox.isSelected()) {
            log.info("👉 Checkbox is not selected before so selecting...");
            driver.findElement(ConnectorCheckboxLocator).click();
        }
        log.info("👉 Clicking View button...");
        clickElement(viewButton);
        Thread.sleep(2000);
    }

    public void Connector_ConnectionConfigCountCheck() throws InterruptedException {
        log.info("👉 Verifying Connection Configuration count...");
        clickConnectorContent("Connection Configurations");
        List<WebElement> ConnConfigCount = driver.findElements(getConnConfigCount);
        int actual_ConnConfigCount = ConnConfigCount.size();
        log.info("👉 Connection Configuration count :" + actual_ConnConfigCount);
        try {
            Assert.assertEquals(ActNo_ofProcessedConnection, actual_ConnConfigCount);
            log.info("✅ Actual and Expected Kafka topic resource count are equal");
            takeScreenshotAndLogToExtentReport("Connection Configuration count are equal", "pass");
        } catch (Exception e) {
            log.error("Exception occurred" + e);
            takeScreenshotAndLogToExtentReport("Connection Configuration count are not equal", "fail");
        }
    }

    public void Connector_ConfluentConnectorsCheck(String filename) throws InterruptedException {
        log.info("👉 Viewing Connector Content: 'Confluent Connectors'");
        clickConnectorContent("Confluent Connectors");
        String nameWithoutExtension = filename.replace(".json", "");
        log.info("🔍 Looking for connector with name: " + nameWithoutExtension);
        if (driver.findElements(By.xpath("//span[contains(., '" + nameWithoutExtension + "')]")).isEmpty()) {
            log.error("❌ Confluent Connector does NOT contain file: " + nameWithoutExtension);
            takeScreenshotAndLogToExtentReport("❌ Confluent Connector missing file: " + nameWithoutExtension, "fail");
        } else {
            log.info("✅ Confluent Connector contains file in UI: " + nameWithoutExtension);
        }
        Thread.sleep(1500);
    }

    public void Connector_cfk_topic_resources() throws InterruptedException {
        log.info("👉 Viewing Connector Content: 'CFK Kafka Topics Resource'");
        clickConnectorContent("CFK Kafka Topics Resource");
        Thread.sleep(1500);
        log.info("👉Clicked kafka CFK Kafka Topics Resource...");
    }

    public void Connector_shellscripttopicCountCheck() throws InterruptedException {
        log.info("👉 Viewing Kafka Content: 'Shell Script'");
        clickConnectorContent("Shell Script");
        Thread.sleep(1500);
        log.info("👉 Shell Script  topic create count...");
        List<WebElement> Connectorshelltopiccount = driver.findElements(getConnectorShellscripttopicCount);
        int actual_ConnectorShelltopiccount = Connectorshelltopiccount.size();
        log.info("👉 Connector Shell script topic create count :" + actual_ConnectorShelltopiccount);
    }

    public void closeConnectorWindow() {
        By closeButtonLocator = By.xpath("//button[@class='close-button btn']");
        log.info("👉 Closing Connector Content window");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeButtonLocator)).click();
            Thread.sleep(1500);
            // ✅ Success Screenshot
            takeScreenshotAndLogToExtentReport("Closing Connector Config window", "pass");
        } catch (Exception e) {
            log.error("❌ Failed to close Connector Config window", e);
            // ❌ Failure Screenshot
            takeScreenshotAndLogToExtentReport("Failed to close Connector Config window", "fail");
        }
    }

    public void DownloadConnectorfile() {
        WebElement checkbox = driver.findElement(ConnectorCheckboxLocator);
        if (!checkbox.isSelected()) {
            log.info("👉 Checkbox is not selected before so selecting...");
            driver.findElement(ConnectorCheckboxLocator).click();
        }
        log.info("✅ Download button is clickable.");
        log.info("👉 Clicking Download button...");
        clickElement(downloadButton);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
            takeScreenshotAndLogToExtentReport("Downloading Connector config generator's output", "pass");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Downloading Connector config generator's output", "fail");
        }
    }

    //Common Method
    public void clickConnectorContent(String ConnectorContent) {
        try {
            log.info("Action: Verifying visibility of Kafka button: {}", ConnectorContent);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='tab-buttons']/child::button[text()='" + ConnectorContent + "']")));
            //wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//a[normalize-space(text())='" + ConnectorContent + "']")));
            log.info("Action: Clicking the Kafka button: {}", ConnectorContent);
            driver.findElement(By.xpath("//div[@class='tab-buttons']/child::button[text()='" + ConnectorContent + "']")).click();
            log.info("✅ Successfully clicked the Kafka button: {}", ConnectorContent);
        } catch (Exception e) {
            log.error("Error: Failed to click Connector button: {}. Exception: {}", ConnectorContent, e.getMessage());
        }
    }

    public void checkFile(String filename) throws IOException, InterruptedException {
        Connector_viewButton();
        Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
        Path expectedDirPath = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", filename, filename + "_Connector_Files");
        File latestZip = getLatestZipFile(downloadDirPath.toString(), filename + "_Connector_Files");
        if (latestZip == null) {
            System.out.println("No zip file found in the directory.");
            return;
        }
        Path extractedDir = Files.createTempDirectory("extractedZip");
        extractZipFile(latestZip, extractedDir.toFile());
        compareDirectories(extractedDir.toFile(), new File(expectedDirPath.toString()));
        closeConnectorWindow();
    }

    // Step 1: Get the latest ZIP file
    public static File getLatestZipFile(String dirPath, String nameContains) {
        File dir = new File(dirPath);
        File[] zipFiles = dir.listFiles((d, name) ->
                name.toLowerCase().endsWith(".zip") && name.toLowerCase().contains(nameContains.toLowerCase())
        );
        if (zipFiles == null || zipFiles.length == 0) return null;
        return Arrays.stream(zipFiles)
                .max(Comparator.comparingLong(File::lastModified))
                .orElse(null);
    }

    // Step 2: Extract ZIP file
    public static void extractZipFile(File zipFile, File destDir) throws IOException {
        byte[] buffer = new byte[1024];
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile))) {
            ZipEntry zipEntry;
            while ((zipEntry = zis.getNextEntry()) != null) {
                File newFile = new File(destDir, zipEntry.getName());
                if (zipEntry.isDirectory()) {
                    newFile.mkdirs();
                } else {
                    newFile.getParentFile().mkdirs();
                    try (FileOutputStream fos = new FileOutputStream(newFile)) {
                        int len;
                        while ((len = zis.read(buffer)) > 0) {
                            fos.write(buffer, 0, len);
                        }
                    }
                }
                zis.closeEntry();
            }
        }
    }

    // Step 3: Compare content of files
    public void compareDirectories(File actualDir, File expectedDir) throws IOException, InterruptedException {
        File[] expectedFiles = expectedDir.listFiles();
        if (expectedFiles == null) {
            log.info("No expected files found in: " + expectedDir.getAbsolutePath());
            return;
        }
        for (File expectedFile : expectedFiles) {
            File actualFile = new File(actualDir, expectedFile.getName());
            if (expectedFile.isDirectory()) {
                // Recursively compare subdirectories
                if (!actualFile.exists()) {
                    log.info("📂Missing directory in actual result: " + expectedFile.getAbsolutePath());
                    continue;
                }
                compareDirectories(actualFile, expectedFile);
            } else {
                // Compare files
                if (!actualFile.exists()) {
                    log.info("❌ Missing file in actual result: " + expectedFile.getName());
                    log.info("***************************************************************");
                    continue;
                }
                String folderPath = expectedFile.getParentFile().getName(); // Get the immediate parent folder
                if (this.compareFileContent(expectedFile, actualFile)) {
                    processMatchingFile(expectedFile, folderPath);
                } else {
                    processMismatchedFile(expectedFile, folderPath);
                }
            }
        }
    }

    public void processMatchingFile(File expectedFile, String folderName) throws IOException, InterruptedException {
        String fileName = expectedFile.getName();
        if (fileName.contains("Connections_Configurations")) {
            Connector_ConnectionConfigCountCheck();
            log.info("✅ Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Connections Configurations", "pass");
        } else if (folderName.contains("Confluent Connector")) {
            Connector_ConfluentConnectorsCheck(fileName);
            log.info("✅ Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Confluent ConnectorsCheck", "pass");
        } else if (fileName.contains("cfk")) {
            Connector_cfk_topic_resources();
            log.info("✅ Matched: " + fileName);
            //  takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> CFK Kafka Topics Resource", "pass");
        } else if (fileName.contains("topic_creation_script")) {
            Connector_shellscripttopicCountCheck();
            log.info("✅ Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Shell Script", "pass");
        }
        log.info("**********************************************✅ Matched ✅********************************************************");
    }

    public void processMismatchedFile(File expectedFile, String folderName) throws IOException, InterruptedException {
        String fileName = expectedFile.getName();
        if (fileName.contains("Connections_Configurations")) {
            Connector_ConnectionConfigCountCheck();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " -> Connections Configurations", "fail");
        } else if (folderName.contains("Confluent Connector")) {
            Connector_ConfluentConnectorsCheck(fileName);
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " -> Confluent Connectors", "fail");
        } else if (fileName.contains("cfk")) {
            Connector_cfk_topic_resources();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " -> CFK Kafka Topics Resource", "fail");
        } else if (fileName.contains("topic_creation_script")) {
            Connector_shellscripttopicCountCheck();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " -> Shell Script", "fail");
        }
        log.info("************************************************❌ Mismatched ❌******************************************************");
    }

    // Helper: Compare file contents
    public boolean compareFileContent(File expectedFile, File actualFile) throws IOException {
        List<String> expectedLines = Files.readAllLines(expectedFile.toPath());
        List<String> actualLines = Files.readAllLines(actualFile.toPath());
        int maxLines = Math.max(expectedLines.size(), actualLines.size());
        boolean mismatchFound = false;
        boolean inSkipBlock = false;
        for (int i = 0; i < maxLines; i++) {
            String expectedLine = i < expectedLines.size() ? expectedLines.get(i).trim() : "<NO LINE>";
            String actualLine = i < actualLines.size() ? actualLines.get(i).trim() : "<NO LINE>";
            // ➡️ Check for the start of the skip block
            if (expectedLine.startsWith("sqlStatements:") || actualLine.startsWith("sqlStatements:")) {
                inSkipBlock = true;
                continue; // Skip comparison for this line and start skipping
            }
            // ➡️ Check for the end of the skip block
            if (inSkipBlock && (expectedLine.startsWith("- name:") || actualLine.startsWith("- name:"))) {
                inSkipBlock = false;
                continue; // Skip comparison for this line and stop skipping
            }
            // ➡️ If we're inside the skip block, we continue the loop without comparing
            if (inSkipBlock) {
                continue;
            }
            // ✅ Original comparison logic for lines outside the skip block
            String[] expectedColumns = expectedLine.split(",", -1);
            String[] actualColumns = actualLine.split(",", -1);
            String expectedWithoutFirst = expectedColumns.length > 1
                    ? String.join(",", Arrays.copyOfRange(expectedColumns, 1, expectedColumns.length))
                    : "";
            String actualWithoutFirst = actualColumns.length > 1
                    ? String.join(",", Arrays.copyOfRange(actualColumns, 1, actualColumns.length))
                    : "";
            if (!expectedWithoutFirst.equals(actualWithoutFirst)) {
                log.error("❌ Mismatch at line " + (i + 1) + " in file: " + expectedFile.getName());
                log.info("Expected : " + expectedWithoutFirst);
                log.info("Actual   : " + actualWithoutFirst);
                log.info("-----------------------------------❌ Mismatch ❌--------------------------------");
                mismatchFound = true;
            }
        }
        return !mismatchFound;
    }
}
