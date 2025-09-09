package com.example.pages;

import com.example.utils.BaseClass;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ApiPage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(ApiPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    private By Api_Column = By.xpath("//button[contains(text(),'Columns')]");
    private By Api_Column_selectall = By.xpath("(//label[contains(text(),'Select All')])[1]/input");
    private By ApiCheckboxLocator = By.xpath("//tr/td/div[text()='Success']/preceding::td/input[@type='checkbox']");
    private By downloadButton = By.xpath("//button[@class='cloud-download'][1]");
    private By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private By checkboxall = By.xpath("(//*[@class=\"table-responsive\"]/div//input)[1]");
    private By successPopup = By.xpath("//div[contains(text(), 'Download request accepted.')]");
    private By downldButton = By.xpath("//button[@class='cloud-download'][1]");
    private By dropdown_pageRecord = By.xpath("//*[@id='recordsPerPage']");
    private By TableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");

    public ApiPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Initialize WebDriverWait
    }

    public void selectApitab(String projectName) throws InterruptedException {
        log.info(" █████╗  ██████╗ ██╗");
        log.info("██╔══██╗ ██╔══██╗██║");
        log.info("███████║ ██████╔╝██║");
        log.info("██╔══██║ ██╔══╝  ██║");
        log.info("██║  ██║ ██║     ██║");
        log.info("╚═╝  ╚═╝ ╚═╝     ╚═╝");
        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[6]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");
        try {
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            takeScreenshotAndLogToExtentReport("Verification of API output", "pass");
            Thread.sleep(1500);
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ API Success Icon not found for project: " + projectName + ".zip", "fail");
            Thread.sleep(1500);
            return;
        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting API tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting API tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e);
        }
        log.info("⏳ Waiting for API Content table to load...");
// wait.until(ExpectedConditions.presenceOfElementLocated(schemaTableLocator));
        Thread.sleep(1500);
    }

    public void initiateAllFilesDownloadApi() {
        log.info("👉 Setting page records to 100...");
        Select recordsDropdown = new Select(driver.findElement(dropdown_pageRecord));
        recordsDropdown.selectByVisibleText("100");

        log.info("⏳ Waiting for all checkboxes to be available after page reload...");
        WebElement selectAllCheckbox = wait.until(ExpectedConditions.elementToBeClickable(checkboxall));

        if (!selectAllCheckbox.isSelected()) {
            // Updated log message for API context
            log.info("👉 Selecting the 'select all' checkbox for API files.");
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
            log.info("⏳ Waiting for request success message to disappear...");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successPopup));
            log.info("✅ Download request success message disappeared.");

        } catch (TimeoutException e) {
            log.error("❌ Download request was not successful: Success message did not appear in time.");
            throw new AssertionError("API file download request failed because the success message did not appear.", e);
        }
    }

    public void selectApiTabIcon(String projectName) {
        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[6]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");

        try {
            log.info("⏳ Waiting for API Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));

            log.info("👉 Clicking Success Icon for API '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ API Success Icon Clicked.");

            takeScreenshotAndLogToExtentReport("Verification of API output", "pass");
            Thread.sleep(1500); // Kept to match the original pattern

        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ API Success Icon not found for project: " + projectName + ".zip", "fail");
            return; // Gracefully exit if the icon isn't found

        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting API tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting API tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e); // Fail the test for any other error
        }

        log.info("⏳ Waiting for API Content table to load...");
        wait.until(ExpectedConditions.presenceOfElementLocated(TableLocator));
        log.info("✅ API Content table is present.");
    }


    public void validate_totalApis() throws InterruptedException {
        WebElement clmcheckbox = driver.findElement(Api_Column_selectall);
        if (!clmcheckbox.isSelected()) {
            driver.findElement(Api_Column).click();
            driver.findElement(Api_Column_selectall).click();
            driver.findElement(Api_Column).click();
        }
        log.info("👉 Selecting Api file checkbox...");
        wait.until(ExpectedConditions.elementToBeClickable(ApiCheckboxLocator));
        WebElement checkbox = driver.findElement(ApiCheckboxLocator);
        if (!checkbox.isSelected()) {
            driver.findElement(ApiCheckboxLocator).click();
        }
        log.info("✅ Api file checkbox selected.");
        Thread.sleep(1500);
        By No_ofTotalAPIs = By.xpath("//*[@class='table-group-divider']/tr/td[8]/div");
        String ActNo_ofTotalAPIs_CountInstring = driver.findElement(No_ofTotalAPIs).getText();
        By No_ofSoapAPIs = By.xpath("//*[@class='table-group-divider']/tr/td[9]/div");
        String No_ofSoapAPIs_CountInstring = driver.findElement(No_ofSoapAPIs).getText();
        By No_ofRestAPIs = By.xpath("//*[@class='table-group-divider']/tr/td[10]/div");
        String No_ofRestAPIs_CountInstring = driver.findElement(No_ofRestAPIs).getText();
        int Exp_No_ofTotalAPIs = Integer.parseInt(No_ofSoapAPIs_CountInstring) + Integer.parseInt(No_ofRestAPIs_CountInstring);
        log.info("👉 Expected Total APIs :" + Exp_No_ofTotalAPIs);
        int ActNo_ofTotalAPIs = Integer.parseInt(ActNo_ofTotalAPIs_CountInstring);
        log.info("👉 Actual Total APIs :" + ActNo_ofTotalAPIs);
        try {
            Assert.assertEquals(Exp_No_ofTotalAPIs, ActNo_ofTotalAPIs);
            log.info("✅ Actual and Expected value equal");
            takeScreenshotAndLogToExtentReport("validate Total APIs ", "pass");
        } catch (Exception e) {
            log.error("Exception occurred" + e);
            takeScreenshotAndLogToExtentReport("validate Total APIs", "fail");
        }
    }

    public void DownloadApifile() {
        WebElement checkbox = driver.findElement(ApiCheckboxLocator);
        if (!checkbox.isSelected()) {
            log.info("👉 Checkbox is not selected before so selecting...");
            driver.findElement(ApiCheckboxLocator).click();
        }
        log.info("✅ Download button is clickable.");
        log.info("👉 Clicking Download button...");
        clickElement(downloadButton);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
            takeScreenshotAndLogToExtentReport("Downloading API generator's output", "pass");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Downloading Failed for API output", "fail");
        }
    }

    public void checkFile(String filename) throws IOException, InterruptedException {
        Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
        File latestZip = getLatestZipFile(downloadDirPath.toString(), filename + "_APICode_Files");
        if (latestZip == null) {
            log.error("❌ No zip file found in the directory.");
            return;
        }
        Path extractedDir = Files.createTempDirectory("extractedZip");
        extractArchive(latestZip, extractedDir.toFile());
        File actualApicodeFolder = findDeepestPrjApicodeFolder(extractedDir.toFile());
        if (actualApicodeFolder == null) {
            log.error("❌ No matching prj*_apicode folder found in extracted content.");
            return;
        }
        Path expectedBaseDir = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", filename, filename + "_APICode_Files");
        File expectedApicodeFolder = findDeepestPrjApicodeFolder(expectedBaseDir.toFile());
        if (expectedApicodeFolder == null) {
            log.error("❌ No matching prj*_apicode folder found in expected directory.");
            return;
        }
        log.info("🔍 Comparing:");
        log.info("Expected: " + expectedApicodeFolder.getAbsolutePath());
        log.info("Actual : " + actualApicodeFolder.getAbsolutePath());
        // Compare content inside both folders
        compareDirectories(actualApicodeFolder, expectedApicodeFolder);
    }

    //Get the latest ZIP file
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

    //Extract ZIP file
    public static void extractArchive(File archiveFile, File destDir) throws IOException {
        try (FileInputStream fis = new FileInputStream(archiveFile);
             BufferedInputStream bis = new BufferedInputStream(fis);
             ArchiveInputStream ais = new ArchiveStreamFactory().createArchiveInputStream(bis)) {
            ArchiveEntry entry;
            while ((entry = ais.getNextEntry()) != null) {
                if (!ais.canReadEntryData(entry)) {
                    continue;
                }
                Path newPath = destDir.toPath().resolve(entry.getName());
                // Security check to prevent path traversal attacks ("Zip Slip")
                if (!newPath.normalize().startsWith(destDir.toPath().normalize())) {
                    throw new IOException("Bad zip entry: " + entry.getName());
                }
                if (entry.isDirectory()) {
                    if (!Files.exists(newPath)) {
                        Files.createDirectories(newPath);
                    }
                } else {
                    Path parent = newPath.getParent();
                    if (parent != null && !Files.exists(parent)) {
                        Files.createDirectories(parent);
                    }
                    // Copy the file content from the archive to the destination
                    Files.copy(ais, newPath);
                }
            }
        } catch (Exception e) {
            throw new IOException("Failed to extract archive: " + archiveFile.getName(), e);
        }
    }

    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList(
            "java", "cs", "py", "xsd", "xml", "wsdl"
    );

    public void compareDirectories(File actualDir, File expectedDir) throws IOException, InterruptedException {
        File[] expectedFiles = expectedDir.listFiles();
        if (expectedFiles == null || expectedFiles.length == 0) {
            log.info("No expected files found in: " + expectedDir.getAbsolutePath());
            return;
        }
        for (File expectedFile : expectedFiles) {
            File actualFile = new File(actualDir, expectedFile.getName());
            if (expectedFile.isDirectory()) {
                if (!actualFile.exists()) {
                    log.info("❌ Missing directory in actual: " + actualFile.getAbsolutePath());
                    log.info("******************");
                    continue;
                }
                // Recursively compare subfolders
                compareDirectories(actualFile, expectedFile);
            } else {
                // Get file extension
                String fileName = expectedFile.getName();
                int dotIndex = fileName.lastIndexOf('.');
                String extension = (dotIndex == -1) ? "" : fileName.substring(dotIndex + 1).toLowerCase();
                if (!ALLOWED_EXTENSIONS.contains(extension)) {
                    log.info("⏭️ Skipping file (extension not allowed): " + expectedFile.getAbsolutePath());
                    continue; // Skip this file
                }
                if (!actualFile.exists()) {
                    log.info("❌ Missing file in actual: " + actualFile.getAbsolutePath());
                    log.info("Expected file was: " + expectedFile.getAbsolutePath());
                    log.info("***********************************************************************");
                    continue;
                }
                boolean matched = compareFileContent(expectedFile, actualFile);
                if (matched) {
                    log.info("✅ File Verified: " + expectedFile.getAbsolutePath());
                    log.info("Expected: " + expectedFile.getAbsolutePath());
                    log.info("Actual : " + actualFile.getAbsolutePath());
                    log.info("***********************************************************************");
                } else {
                    log.info("❌ File mismatched:");
                    log.info("Expected: " + expectedFile.getAbsolutePath());
                    log.info("Actual : " + actualFile.getAbsolutePath());
                    log.info("***********************************************************************");
                    takeScreenshotAndLogToExtentReport("API file mismatched for: " + expectedFile.getName(), "fail");
                }
            }
        }
    }

    public File findDeepestPrjApicodeFolder(File rootDir) {
        File[] allFiles = rootDir.listFiles();
        if (allFiles == null) return null;
        File deepestMatch = null;
        for (File file : allFiles) {
            if (file.isDirectory()) {
                File nestedMatch = findDeepestPrjApicodeFolder(file); // 💡 go deeper first
                if (nestedMatch != null) {
                    return nestedMatch; // ⬅️ deepest wins
                }
                if (file.getName().matches("prj\\d+_apicode")) {
                    deepestMatch = file; // ✅ fallback if nothing deeper
                }
            }
        }
        return deepestMatch;
    }

    public static boolean compareFileContent(File expectedFile, File actualFile) throws IOException {
        List<String> expectedLines = Files.readAllLines(expectedFile.toPath());
        List<String> actualLines = Files.readAllLines(actualFile.toPath());
        int maxLines = Math.max(expectedLines.size(), actualLines.size());
        boolean mismatchFound = false;
        for (int i = 0; i < maxLines; i++) {
            String expectedLine = i < expectedLines.size() ? expectedLines.get(i).trim() : "<NO LINE>";
            String actualLine = i < actualLines.size() ? actualLines.get(i).trim() : "<NO LINE>";
            // 🔄 Normalize both lines to ignore dynamic content
            String normalizedExpected = normalizeLine(expectedLine);
            String normalizedActual = normalizeLine(actualLine);
            if (!normalizedExpected.equals(normalizedActual)) {
                mismatchFound = true;
                log.error("Mismatch in file: " + expectedFile.getAbsolutePath());
                log.error("Line " + (i + 1) + ":");
                log.error("Expected: " + expectedLine);
                log.error("Actual : " + actualLine);
                log.error("-----------------------------");
            }
        }
        return !mismatchFound;
    }

    private static String normalizeLine(String line) {
        if (line == null) return "";
        //Remove ISO timestamps (e.g. 2025-07-03T10:08:18.180Z)
        line = line.replaceAll("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}Z", "");
        //Remove "prj" followed by digits or j+digits (e.g. prj12249 or prjj12249)
        line = line.replaceAll("prj[j]?\\d+", ""); // handles prj12249, prjj12249
        //Optionally strip all numeric timestamps
        line = line.replaceAll("\\d{4}-\\d{2}-\\d{2}", ""); // just the date
        line = line.replaceAll("\\d{2}:\\d{2}:\\d{2}\\.\\d{3}", ""); // just the time
        return line.trim();
    }
}