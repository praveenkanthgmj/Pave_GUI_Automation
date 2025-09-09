package com.example.pages;

import com.example.utils.BaseClass;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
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
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class KafkaAccPage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(KafkaAccPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    private static int Exp_totalQueuesTopics;

    private By Kafka_Column = By.xpath("//button[contains(text(),'Columns')]");
    private By Kafka_Column_selectall = By.xpath("(//label[contains(text(),'Select All')])[1]/input");
    private By TableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
    private By kafkaCheckboxLocator = By.xpath("//tr/td/div[text()='Success']/preceding::td/input[@type='checkbox']");
    private By getKafkaTopicCount = By.xpath("//span[contains(., 'spec')]");
    private By getKafkaShellscripttopicCount = By.xpath("//td[contains(., 'confluent kafka topic create')]");
    private By dwnldButton = By.xpath("//button[@class='cloud-download'][1]");
    private By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private By No_ofTopic = By.xpath("//*[@class='table-group-divider']/tr/td[8]/div");
    private By No_ofQueue = By.xpath("//*[@class='table-group-divider']/tr/td[9]/div");
    private By Act_TotalQueAndTopicValue = By.xpath("//*[@class='table-group-divider']/tr/td[10]/div");
    private static By viewButton = By.xpath("//button[@class='btn-view']");
    private By initiateDownloadButton = By.xpath("//button[@class='cloud-download'][1]");
    private By successPopup = By.xpath("//div[contains(text(), 'Download request accepted.')]");
    private By columnsButton = By.xpath("//button[contains(text(),'Columns')]");
    private By selectAllColumnsCheckbox = By.xpath("(//label[contains(text(),'Select All')])[1]/input");

    public KafkaAccPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(300));
    }

    public void selectKafkatab(String projectName) throws InterruptedException {
        log.info("██╗  ██╗   █████╗    ███████╗  ██╗  ██╗   █████╗ ");
        log.info("██║ ██╔╝  ██╔══██╗   ██╔════╝  ██║ ██╔╝  ██╔══██╗");
        log.info("█████╔╝   ███████║   █████╗    █████╔╝   ███████║");
        log.info("██║ ╚██╗  ██║  ██║   ██║       ██║ ╚██╗  ██║  ██║");
        log.info("██╝  ╚██╗ ╚═╝  ╚═╝   ╚═╝       ██╝  ╚██╗ ╚═╝  ╚═╝");

        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip']/following::span[1]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");
        try {
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            takeScreenshotAndLogToExtentReport("Verification of Kafka Config Generator output", "pass");
            Thread.sleep(1500);
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Kafka Success Icon not found for project: " + projectName + ".zip", "fail");
            Thread.sleep(1500);
            return;
        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Kafka tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Kafka tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e);
        }
        log.info("⏳ Waiting for Kafka Content table to load...");
        wait.until(ExpectedConditions.presenceOfElementLocated(TableLocator));
        Thread.sleep(1500);
    }

    public void selectKafkatabIcon(String projectName) throws InterruptedException {
        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip']/following::span[1]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");
        try {
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            takeScreenshotAndLogToExtentReport("Verification of Kafka Config Generator output", "pass");
            Thread.sleep(1500);
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Kafka Success Icon not found for project: " + projectName + ".zip", "fail");
            Thread.sleep(1500);
            return;
        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Kafka tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Kafka tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e);
        }
        log.info("⏳ Waiting for Kafka Content table to load...");
        wait.until(ExpectedConditions.presenceOfElementLocated(TableLocator));
        Thread.sleep(1500);
    }

    /*public void validateQueueAndTopicCounts() {
        String topicsCountStr = getValueFromTableByHeader("No. of Topics");
        String queuesCountStr = getValueFromTableByHeader("No. of Queues");
        String totalCountStr = getValueFromTableByHeader("Total Queues & Topics");

        int expectedTotal = Integer.parseInt(topicsCountStr) + Integer.parseInt(queuesCountStr);
        int actualTotal = Integer.parseInt(totalCountStr);

        log.info("👉 Verifying counts. Topics: {}, Queues: {}. Expected Total: {}, Actual Total: {}", topicsCountStr, queuesCountStr, expectedTotal, actualTotal);
        Assert.assertEquals("The sum of Topics and Queues does not match the Total.", expectedTotal, actualTotal);
        log.info("✅ Counts are validated successfully.");
    }*/

    public void Kafka_validate_QueAndTopic() throws InterruptedException {
        WebElement checkbox = driver.findElement(Kafka_Column_selectall);
        if (!checkbox.isSelected()) {
            driver.findElement(Kafka_Column).click();
            driver.findElement(Kafka_Column_selectall).click();
            driver.findElement(Kafka_Column).click();
        }
        log.info("👉 Selecting Kafka file checkbox...");
        wait.until(ExpectedConditions.elementToBeClickable(kafkaCheckboxLocator));
        WebElement checbox1 = driver.findElement(kafkaCheckboxLocator);
        if (!checbox1.isSelected()) {
            driver.findElement(kafkaCheckboxLocator).click();
        }
        log.info("✅ Kafka file checkbox selected.");
        Thread.sleep(1500);
        String No_ofTopic_CountInstring = driver.findElement(No_ofTopic).getText();
        String No_ofQueue_CountInstring = driver.findElement(No_ofQueue).getText();
        Exp_totalQueuesTopics = Integer.parseInt(No_ofTopic_CountInstring) + Integer.parseInt(No_ofQueue_CountInstring);
        log.info("👉 Expected Total Queues & Topics :" + Exp_totalQueuesTopics);
        String Act_TotalQueAndTopicValuestring = "-";
        for (int i = 0; i < 5; i++) {
            Act_TotalQueAndTopicValuestring = driver.findElement(Act_TotalQueAndTopicValue).getText().trim();
            if (!Act_TotalQueAndTopicValuestring.equals("-")) {
                break;
            }
            Thread.sleep(1000);
        }
        int Act_totalQueuesTopics = Integer.parseInt(Act_TotalQueAndTopicValuestring);
        log.info("👉 Actual Total Queues & Topics :" + Exp_totalQueuesTopics);
        try {
            Assert.assertEquals(Exp_totalQueuesTopics, Act_totalQueuesTopics);
            log.info("✅ Actual and Expected value equal");
            takeScreenshotAndLogToExtentReport("validate Kafka Total Queues & Topics value", "pass");
        } catch (Exception e) {
            log.error("Exception occurred" + e);
            takeScreenshotAndLogToExtentReport("validate Kafka Total Queues & Topics value", "fail");
        }
    }

    /*public void prepareTableView() {
        log.info("▶️ Action: Preparing the Kafka table view...");
        WebElement checkbox = driver.findElement(selectAllColumnsCheckbox);
        if (!checkbox.isSelected()) {
            driver.findElement(columnsButton).click();
            checkbox.click();
            driver.findElement(columnsButton).click();
            log.info("✅ All columns are now visible.");
        }
        log.info("👉 Selecting the 'Success' row checkbox...");
        WebElement successCheckbox = wait.until(ExpectedConditions.elementToBeClickable(kafkaCheckboxLocator));
        if (!successCheckbox.isSelected()) {
            successCheckbox.click();
        }
        log.info("✅ 'Success' row checkbox is selected.");
    }*/

    public void Kafka_viewButton() throws InterruptedException {
        WebElement checbox = driver.findElement(kafkaCheckboxLocator);
        if (!checbox.isSelected()) {
            log.info("👉 Checkbox is not selected before so selecting...");
            driver.findElement(kafkaCheckboxLocator).click();
        }
        log.info("👉 Clicking View button...");
        clickElement(viewButton);
        Thread.sleep(2000);
    }

    public void Kafka_topicCountCheck() throws InterruptedException {
        log.info("👉 Verifing Kafka topic resource count...");
        List<WebElement> kafkatopiccount = driver.findElements(getKafkaTopicCount);
        int actual_kafkatopiccount = kafkatopiccount.size();
        log.info("👉 Kafka topic resource count :" + actual_kafkatopiccount);
        try {
            Assert.assertEquals(Exp_totalQueuesTopics, actual_kafkatopiccount);
            log.info("✅ Actual and Expected Kafka topic resource count are equal");
        } catch (Exception e) {
            log.error("Exception occurred" + e);
            takeScreenshotAndLogToExtentReport("CFK Kafka Topics Resource tab present but not valid data in UI", "fail");
        }
    }

    public void Kafka_cfk_topic_resources() throws InterruptedException {
        log.info("👉 Viewing Kafka Content: 'CFK Kafka Topics Resource'");
        clickKafkaContent("CFK Kafka Topics Resource");
        Thread.sleep(1500);
        log.info("👉Clicked kafka CFK Kafka Topics Resource...");
    }

    public void Kafka_shellscripttopicCountCheck() throws InterruptedException {
        log.info("👉 Viewing Kafka Content: 'Shell Script'");
        clickKafkaContent("Shell Script");
        Thread.sleep(1500);
        log.info("👉 kafka Shell Script  topic create count...");
        List<WebElement> kafkashelltopiccount = driver.findElements(getKafkaShellscripttopicCount);
        int actual_kafkaShelltopiccount = kafkashelltopiccount.size();
        log.info("👉 Kafka Shell script topic create count :" + actual_kafkaShelltopiccount);
        try {
            Assert.assertEquals(Exp_totalQueuesTopics, actual_kafkaShelltopiccount);
            log.info("✅ Actual and Expected Shell Script kafka topic create count are equal");
        } catch (Exception e) {
            log.error("Exception occurred" + e);
            takeScreenshotAndLogToExtentReport("Shell Script tab is present but not valid data in UI", "fail");
        }
    }

    public void Kafka_FlinkJobs() throws InterruptedException {
        log.info("👉 Viewing Kafka Content: 'Flink Jobs'");
        clickKafkaContent("Flink Jobs");
        Thread.sleep(1500);
    }

    public void closeKafkaWindow() {
        By closeButtonLocator = By.xpath("//button[@class='close-button btn']");
        log.info("👉 Closing Kafka Topic Configuration window");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeButtonLocator)).click();
            Thread.sleep(1500);
        } catch (Exception e) {
            log.error("❌ Failed to close Kafka Topic Configuration window", e);
            takeScreenshotAndLogToExtentReport("Failed to close Kafka Topic Configuration window", "fail");
        }
    }

    /*public void DownloadKafkafile() {
        WebElement checbox = driver.findElement(kafkaCheckboxLocator);
        if (!checbox.isSelected()) {
            log.info("👉 Checkbox is not selected before so selecting...");
            driver.findElement(kafkaCheckboxLocator).click();
        }
        log.info("✅ Download button is clickable.");
        log.info("👉 Clicking Download button...");
        clickElement(dwnldButton);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            takeScreenshotAndLogToExtentReport("Downloading Kafka config generator's output", "pass");
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Failed to download Kafka config generator's output", "fail");
        }
    }
*/
    public void clickKafkaContent(String KafkaContent) {
        try {
            log.info("Action: Verifying visibility of Kafka button: {}", KafkaContent);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='tab-buttons']/child::button[text()='" + KafkaContent + "']")));
            log.info("Action: Clicking the Kafka button: {}", KafkaContent);
            driver.findElement(By.xpath("//div[@class='tab-buttons']/child::button[text()='" + KafkaContent + "']")).click();
            log.info("✅ Successfully clicked the Kafka button: {}", KafkaContent);
        } catch (Exception e) {
            log.error("Error: Failed to click Kafka button: {}. Exception: {}", KafkaContent, e.getMessage());
        }
    }

    public void checkFile(String filename) throws IOException, InterruptedException {
        Kafka_viewButton();

        Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
        Path expectedDirPath = Paths.get(
                System.getProperty("user.dir"),
                "commonFolder",
                "TestingData",
                filename,
                filename + "_Kafka_Files"
        );

        File latestZip = getLatestZipFile(downloadDirPath.toString());
        if (latestZip == null) {
            log.error("❌ No zip file found in: {}", downloadDirPath);
            return;
        }
        log.info("📦 Found latest ZIP: {}", latestZip.getName());

        Path extractedDir = Files.createTempDirectory("extractedZip");
        extractZipFile(latestZip, extractedDir.toFile());

        File[] extractedContents = extractedDir.toFile().listFiles();
        if (extractedContents == null || extractedContents.length == 0) {
            throw new IOException("❌ Extracted ZIP is empty: " + latestZip.getName());
        }

        File innerFolder = Arrays.stream(extractedContents)
                .filter(File::isDirectory)
                .findFirst()
                .orElseThrow(() -> new IOException("❌ No folder found inside extracted ZIP."));

        log.info("📂 Using extracted folder: {}", innerFolder.getName());

        compareDirectories(innerFolder, expectedDirPath.toFile());

        closeKafkaWindow();
    }

    public static File getLatestZipFile(String dirPath) {
        File dir = new File(dirPath);
        File[] zipFiles = dir.listFiles((d, name) -> name.toLowerCase().endsWith(".zip"));
        if (zipFiles == null || zipFiles.length == 0) return null;
        return Arrays.stream(zipFiles)
                .max(Comparator.comparingLong(File::lastModified))
                .orElse(null);
    }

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

    public void compareDirectories(File actualDir, File expectedDir) throws IOException, InterruptedException {
        File[] expectedFiles = expectedDir.listFiles();
        if (expectedFiles == null) {
            log.info("No expected files found.");
            return;
        }
        for (File expectedFile : expectedFiles) {
            if (expectedFile.getName().equals(".DS_Store")) {
                continue;
            }
            File actualFile = new File(actualDir, expectedFile.getName());
            if (!actualFile.exists()) {
                log.error("Missing file in actual result: " + expectedFile.getName());
                continue;
            }
            if (compareFileContent(expectedFile, actualFile)) {
                if (expectedFile.getName().contains("cfk")) {
                    Kafka_cfk_topic_resources();
                    log.info("✅ Matched: " + expectedFile.getName());
                    log.info("-----------------------------------✅ MATCHED ✅-------------------------------------");
                } else if (expectedFile.getName().contains("topic_creation_script")) {
                    Kafka_shellscripttopicCountCheck();
                    log.info("✅ Matched: " + expectedFile.getName());
                    log.info("-----------------------------------✅ MATCHED ✅-------------------------------------");
                } else if (expectedFile.getName().contains("Flink_Jobs")) {
                    Kafka_FlinkJobs();
                    log.info("✅ Matched: " + expectedFile.getName());
                    log.info("-----------------------------------✅ MATCHED ✅-------------------------------------");
                }
            } else {
                if (expectedFile.getName().contains("cfk")) {
                    Kafka_cfk_topic_resources();
                    log.info("❌ Mismatched: " + expectedFile.getName());
                    takeScreenshotAndLogToExtentReport("File Content Mismatched: " + expectedFile.getName() + " -> CFK Kafka Topics Resource", "fail");
                } else if (expectedFile.getName().contains("topic_creation_script")) {
                    Kafka_shellscripttopicCountCheck();
                    log.info("❌ Mismatched: " + expectedFile.getName());
                    takeScreenshotAndLogToExtentReport("File Content Mismatched: " + expectedFile.getName() + " -> Shell Script", "fail");
                } else if (expectedFile.getName().contains("Flink_Jobs")) {
                    Kafka_FlinkJobs();
                    log.info("❌ Mismatched: " + expectedFile.getName());
                    takeScreenshotAndLogToExtentReport("File Content Mismatched: " + expectedFile.getName() + " -> Flink Jobs", "fail");
                }
            }
        }
    }

    public static boolean compareFileContent(File expectedFile, File actualFile) throws IOException {
        Pattern dynamicEmailPattern = Pattern.compile("prj\\w+_\\w+@psyncopate\\.com");
        List<String> expectedLines = Files.readAllLines(expectedFile.toPath());
        List<String> actualLines = Files.readAllLines(actualFile.toPath());
        int maxLines = Math.max(expectedLines.size(), actualLines.size());
        boolean mismatchFound = false;
        for (int i = 0; i < maxLines; i++) {
            String expectedLine = i < expectedLines.size() ? expectedLines.get(i).trim() : "<NO LINE>";
            String actualLine = i < actualLines.size() ? actualLines.get(i).trim() : "<NO LINE>";
            if (dynamicEmailPattern.matcher(expectedLine).find() &&
                    dynamicEmailPattern.matcher(actualLine).find()) {
                continue;
            }
            if (!expectedLine.equals(actualLine)) {
                log.error("Mismatch found at line " + (i + 1) + " in file: " + expectedFile.getName());
                log.info("Expected: " + expectedLine);
                log.info("Actual  : " + actualLine);
                log.info("-----------------------------------❌ MISMATCHED ❌-------------------------------------");
                mismatchFound = true;
            }
        }
        return !mismatchFound;
    }

    /*private String getValueFromTableByHeader(String columnHeaderText) {
        try {
            String headerIndexXpath = String.format("count(//th[normalize-space()='%s']/preceding-sibling::th) + 1", columnHeaderText);
            double columnIndexDouble = Double.parseDouble(((JavascriptExecutor) driver).executeScript("return " + headerIndexXpath).toString());
            int columnIndex = (int) columnIndexDouble;
            By cellLocator = By.xpath("//tbody/tr[1]/td[" + columnIndex + "]/div");
            return driver.findElement(cellLocator).getText().trim();
        } catch (Exception e) {
            log.error("❌ Could not find column with header '{}' or its data.", columnHeaderText, e);
            throw new NoSuchElementException("Failed to find value for column header: " + columnHeaderText);
        }
    }*/

    public void initiateDownload() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(kafkaCheckboxLocator));
        if (!checkbox.isSelected()) {
            checkbox.click();
            log.info("👉 Selected the Kafka file checkbox.");
        }
        log.info("👉 Clicking the 'Initiate Download' button...");
        driver.findElement(initiateDownloadButton).click();
        log.info("⏳ Waiting for 'Download request accepted' message to appear...");
        wait.until(ExpectedConditions.visibilityOfElementLocated(successPopup));
        log.info("✅ Confirmation message appeared.");
        log.info("⏳ Waiting for confirmation message to disappear...");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(successPopup));
        log.info("✅ Confirmation message disappeared.");
    }
}
