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
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class SchemaPage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(SchemaPage.class);
    private By schemaTableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
    private By downldButton = By.xpath("//button[@class='cloud-download'][1]");
    private By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private By checkboxall = By.xpath("(//*[@class=\"table-responsive\"]/div//input)[1]");
    private By dropdown_pageRecord = By.xpath("//*[@id='recordsPerPage']");
    private By searchBar = By.id("searchBar");
    private By search = By.xpath("//form[@class='search-form']/child::input[2]");
    private By TableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
    private By successPopup = By.xpath("//div[contains(text(), 'Download request accepted.')]");

    public SchemaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(300));
    }

    public void selectSchema(String projectName) throws InterruptedException {

        log.info("███████╗ ██████╗ ██╗   ██╗  ███████╗ ███╗    ██╗      ████╗ ");
        log.info("██╔════╝██╔════╗ ██║   ██║ ██╔═════╝ ████╗  ████║   ██╔══ ██╗");
        log.info("███████╗██║      ██║██║██║ ██╗████║  ██╗  ██║  ██║  ████████║");
        log.info("╚════██║██║      ██║   ██║ ██╔══╝    ██║  ██╗  ██║  ██╔══ ██║");
        log.info("███████║╚██████╔╝██    ██╔  ███████╗ ██║  ██║  ██║  ██║   ██║");
        log.info("╚══════╝ ╚═════╝  ╚═════╝ ╚══════╝ ╚═╝  ╚═══╝ ╚═╝  ╚══╝   ╚═╝");

        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[2]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");
        try {
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            takeScreenshotAndLogToExtentReport("Verification of Schema files output", "pass");
            Thread.sleep(1500);
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Schema Success Icon not found for project: " + projectName + ".zip", "fail");
            Thread.sleep(1500);
            return;
        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Schema tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Schema tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e);
        }
        log.info("⏳ Waiting for Schema Content table to load...");
        wait.until(ExpectedConditions.presenceOfElementLocated(schemaTableLocator));
        Thread.sleep(1500);
    }

    public void selectSchemaTabIcon(String projectName) {
        // The XPath is kept generic, assuming the UI structure is consistent for Schema.
        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[2]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");

        try {
            log.info("⏳ Waiting for Schema Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));

            log.info("👉 Clicking Success Icon for Schema '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Schema Success Icon Clicked.");

            takeScreenshotAndLogToExtentReport("Verification of Schema Config Generator output", "pass");
            Thread.sleep(1500); // Kept to match original pattern

        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Schema Success Icon not found for project: " + projectName + ".zip", "fail");
            // Using return to gracefully exit the method as the element isn't there to interact with.
            return;

        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Schema tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Schema tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e); // Fail the test for unexpected errors
        }

        log.info("⏳ Waiting for Schema Content table to load...");
        // Ensure 'TableLocator' is a valid locator defined in your SchemaPage class
        wait.until(ExpectedConditions.presenceOfElementLocated(TableLocator));
        log.info("✅ Schema Content table is present.");
    }

    public void Downloadschemafile() throws InterruptedException {
        WebElement checkbox = driver.findElement(checkboxall);
        selectDropdownByVisibleText(dropdown_pageRecord, "100");
        TimeUnit.SECONDS.sleep(3);
        if (!checkbox.isSelected()) {
            driver.findElement(checkboxall).click();
        }
        TimeUnit.SECONDS.sleep(3);
        log.info("✅ Download button is clickable.");
        log.info("👉 Clicking Download button...");
        clickElement(downldButton);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            takeScreenshotAndLogToExtentReport("Downloading schema file output", "pass");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Downloading schema file output", "fail");
        }
    }

    public void initiateAllFilesDownloadSchema() {
        log.info("👉 Setting page records to 100...");
        Select recordsDropdown = new Select(driver.findElement(dropdown_pageRecord));
        recordsDropdown.selectByVisibleText("100");

        log.info("⏳ Waiting for all checkboxes to be available after page reload...");
        WebElement selectAllCheckbox = wait.until(ExpectedConditions.elementToBeClickable(checkboxall));

        if (!selectAllCheckbox.isSelected()) {
            log.info("👉 Selecting the 'select all' checkbox for schema files.");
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
            // takeScreenshotAndLogToExtentReport("Downloading schema file output", "pass"); // Your reporting call

            log.info("⏳ Waiting for request success message to disappear...");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successPopup));
            log.info("✅ Download request success message disappeared.");

        } catch (TimeoutException e) {
            log.error("❌ Download request was not successful: Success message did not appear in time.");
            // takeScreenshotAndLogToExtentReport("Downloading schema file output", "fail"); // Your reporting call
            throw new AssertionError("Schema file download request failed because the success message did not appear.", e);
        }
    }

    public void checkFile(String filename) throws IOException, InterruptedException {
        Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
        Path expectedDirPath = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", filename, filename + "_Schema_Files");
        File latestZip = getLatestZipFile(downloadDirPath.toString(), filename + "_Schema_Files");
        if (latestZip == null) {
            System.out.println("No zip file found in the directory.");
            return;
        }
        Path extractedDir = Files.createTempDirectory("extractedZip");
        extractZipFile(latestZip, extractedDir.toFile());
        compareDirectories(extractedDir.toFile(), new File(expectedDirPath.toString()));
    }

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
        String base_name = "";
        File[] expectedFiles = expectedDir.listFiles();
        if (expectedFiles == null) {
            log.info("No expected files found.");
            return;
        }
        int xsdFileCount = 0;
        if (expectedFiles != null) {
            for (File file : expectedFiles) {
                if (file.isFile() && file.getName().toLowerCase().endsWith(".xsd")) {
                    xsdFileCount++;
                }
            }
        }
        System.out.println(".xlx file count: " + xsdFileCount);
        // Sort all files alphabetically
        String filecount = String.valueOf(xsdFileCount);
        String actualfilerange = driver.findElement(By.xpath("//span[@class='showing-range']")).getText();
        Assert.assertTrue(actualfilerange.contains(filecount));
        for (File expectedFile : expectedFiles) {
            String name = expectedFile.getName();
            if (name.contains(".xsd")) {
                base_name = name.substring(0, name.indexOf(".xsd"));
                log.info("Select file to check content " + base_name);
                //  driver.findElement(By.xpath("//div[text()='"+base_name+".xsl']")).click();
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(searchBar));
                    waitForMillis(1000);
                    driver.findElement(searchBar).click();
                    waitForMillis(1000);
                    driver.findElement(searchBar).clear();
                    driver.findElement(searchBar).sendKeys(base_name + ".xsd");
                    waitForMillis(1000);
                    wait.until(ExpectedConditions.elementToBeClickable(search));
                    waitForMillis(1000);
                    driver.findElement(search).click();
                    waitForMillis(1000);
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));
                    waitForMillis(1000);
                    driver.findElement(By.xpath("//div[text()='" + base_name + ".xsd']")).click();
                    String lineagetre = "//*[text()='" + base_name + ".xsd']/parent::td/following::td[3]";
                    String LineagetrCnt = driver.findElement(By.xpath("//*[text()='" + base_name + ".xsd']/parent::td/following::td[2]")).getText();
                    String UsagestrCnt = driver.findElement(By.xpath("//*[text()='" + base_name + ".xsd']/parent::td/following::td[3]")).getText();
                    int LineageCnt = Integer.parseInt(LineagetrCnt);
                    int UsageCnt = Integer.parseInt(UsagestrCnt);
                    WebElement viewButton = driver.findElement(By.xpath("//button[@class='btn-view']"));
                    viewButton.click();
                    TimeUnit.SECONDS.sleep(2);
                    System.out.println("Result: Successfully searched for project " + base_name + ".xsd");
                    try {
                        driver.findElement(By.xpath("//button[text()='XSD Content']")).click();
                        String Xsdtext = driver.findElement(By.xpath("//*[@class='nowrap']/code/table/tbody/tr[1]/td/span")).getText();
                        Assert.assertTrue(Xsdtext.contains("xml version"));
                    } catch (Exception e) {
                        takeScreenshotAndLogToExtentReport("XSD Content failed for file: " + base_name + ".xsd ", "fail");
                    }
                    try {
                        driver.findElement(By.xpath("//button[text()='Avro Schema']")).click();
                        String Xsdtext = driver.findElement(By.xpath("//*[@class='nowrap']/code/table/tbody/tr[2]/td/span")).getText();
                        Assert.assertTrue(Xsdtext.contains("name"));
                    } catch (Exception e) {
                        takeScreenshotAndLogToExtentReport("Avro Schema failed for file: " + base_name + ".xsd ", "fail");
                    }
                    if (LineageCnt > 0) {
                        try {
                            driver.findElement(By.xpath("//button[text()='Lineage']")).click();
                            log.info("Checked Lineage tab");
                            int clickedCount = 0;
                            while (true) {
                                // Find all currently visible expandable arrows
                                List<WebElement> arrows = driver.findElements(By.xpath("//*[text()='▶']"));
                                boolean clicked = false;
                                for (WebElement arrow : arrows) {
                                    try {
                                        if (arrow.isDisplayed()) {
                                            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", arrow);
                                            arrow.click();
                                            Thread.sleep(500); // Wait for the section to expand and DOM to update
                                            clickedCount++;
                                            clicked = true;
                                            break; // Re-fetch new arrows after clicking
                                        }
                                    } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                                        // Element became stale or covered — ignore and continue
                                    }
                                }
                                if (!clicked) {
                                    // No more clickable arrows found
                                    break;
                                }
                            }
                            System.out.println("Finished clicking " + clickedCount + " expandable arrows.");
                            List<WebElement> count = driver.findElements(By.xpath("//strong"));
                            int ActualLineageCount = count.size() - 1;
                            Assert.assertTrue(ActualLineageCount == LineageCnt);
                            log.info("Lineage from the table and content are matching");
                        } catch (Exception e) {
                            takeScreenshotAndLogToExtentReport("Lineage count from the table and content are not matching for file: " + base_name + ".xsd ", "fail");
                        }
                    }
                    if (UsageCnt > 0) {
                        try {
                            driver.findElement(By.xpath("//button[text()='Usage']")).click();
                            log.info("Checked Usage tab");
                            List<WebElement> count = driver.findElements(By.xpath("//*[@class='nowrap']/code/table/tbody/tr"));
                            int ActualUsagecount = count.size() - 1;
                            Assert.assertTrue(ActualUsagecount == UsageCnt);
                            log.info("Usage from the table and content are matching");
                        } catch (Exception e) {
                            takeScreenshotAndLogToExtentReport("Usage count from the table and content are not matching for file: " + base_name + ".xsd ", "fail");
                        }
                    }
                    driver.findElement(By.xpath("//button[@class='close-button btn']")).click();
                    TimeUnit.SECONDS.sleep(4);
                } catch (Exception e) {
                    System.out.println("Error: Failed to search for project. Exception: " + e.getMessage());
                }
            }
            File actualFile = new File(actualDir, expectedFile.getName());
            if (!actualFile.exists()) {
                log.info("Missing file in actual result: " + expectedFile.getName());
                continue;
            }
            if (compareFileContent(expectedFile, actualFile)) {
                log.info("✅ Verification For: " + expectedFile.getName());
                //takeScreenshotAndLogToExtentReport("File Content Matched: " + expectedFile.getName() +" -> XSLT Files","pass");
                log.info(expectedFile.getName() + " View Verification - Status: ✅ Success | Remarks: Tabs appear with content");
                log.info(expectedFile.getName() + " Content Verification: ");
                log.info("📂 Source File : " + expectedFile.getName());
                log.info("📂 Destination File : " + actualFile.getName());
                log.info("✅ Status : Success");
                log.info("✅ Remarks : File contents are equivalent");
                log.info("******************************************************************************************************");
            } else {
                log.info("❌ Verification For: " + expectedFile.getName());
                takeScreenshotAndLogToExtentReport("Content validation failed for: " + expectedFile.getName() + "", "fail");
                log.info(expectedFile.getName() + " View Verification - Status: ❌ Failed | Remarks: Tabs appear with content");
                log.info(expectedFile.getName() + " Content Verification: ");
                log.info("📂 Source File : " + expectedFile.getName());
                log.info("📂 Destination File : " + actualFile.getName());
                log.info("❌ Status : Failure");
                log.info("❌ Remarks : File contents are not equivalent");
                log.info("******************************************************************************************************");
            }
        }
    }

    // Helper: Compare file contents
    public static boolean compareFileContent(File expectedFile, File actualFile) throws IOException {
        List<String> expectedLines = Files.readAllLines(expectedFile.toPath());
        List<String> actualLines = Files.readAllLines(actualFile.toPath());
        int maxLines = Math.max(expectedLines.size(), actualLines.size());
        boolean mismatchFound = false;
        for (int i = 0; i < maxLines; i++) {
            String expectedLine = i < expectedLines.size() ? expectedLines.get(i).trim() : "<NO LINE>";
            String actualLine = i < actualLines.size() ? actualLines.get(i).trim() : "<NO LINE>";
            if (!expectedLine.equals(actualLine)) {
                log.error("Discrepancy found at line " + (i + 1) + " in file: " + expectedFile.getName());
                log.info("Expected: " + expectedLine);
                log.info("Actual  : " + actualLine);
                log.info("----------------------------------------< ❌Mismatched ❌>--------------------------------------------");
                mismatchFound = true;
            }
        }
        return !mismatchFound;
    }
}
