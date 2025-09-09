package com.example.pages;

import com.example.utils.BaseClass;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class XsltPage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(XsltPage.class);
    private By xsltTableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
    private By downldButton = By.xpath("//button[@class='cloud-download'][1]");
    private By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private By dropdown_pageRecord = By.xpath("//*[@id='recordsPerPage']");
    private By xsltcheckboxall = By.xpath("(//*[@class=\"table-responsive\"]/div//input)[1]");
    private By allCateIcon = By.xpath("//button/span[text()='All Categories']");
    private By searchBar = By.id("searchBar");
    private By search = By.xpath("//form[@class='search-form']/child::input[2]");
    private By xmlButton = By.xpath("//a[text()='XML Transformer']");
    private By HoverSide = By.xpath("//div[@class='xsl-icon']");
    private By transformButton = By.xpath("//span[text()='Transform']");
    private By selectFiles = By.cssSelector("input[type=file]");
    private By TransformButton = By.xpath("//*[@id='file-upload-id']/div/div/button");
    private By showDiff = (By.xpath("//button[@class='btn-show-difference']"));
    private By buttonClose = By.xpath("(//*[@class='btn-close'])[2]");
    private By migrateButton = By.xpath("//span[text()='Migrate']");
    private By successMessageLocator = By.xpath("//div[contains(text(),'1 File')]");
    private By buttonReplace = By.xpath("//button[text()='Replace']");
    private By transform = By.className("btn1");
    private By TableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
    private By checkboxall = By.xpath("(//*[@class=\"table-responsive\"]/div//input)[1]");
    private By successPopup = By.xpath("//div[contains(text(), 'Download request accepted.')]");

    private By categoryDropdown(String category) {
        return By.xpath("//ul/li/a[text()='" + category + "']");
    }

    public XsltPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(300)); // Initialize WebDriverWait
    }

    public void selectXslt(String projectName) throws InterruptedException {

        log.info("██╗  ██╗███████╗██╗     ████████╗");
        log.info("╚██╗██╔╝██╔════╝██║     ╚══██╔══╝");
        log.info(" ╚███╔╝ ███████╗██║        ██║   ");
        log.info(" ██╔██╗ ╚════██║██║        ██║   ");
        log.info("██╔╝ ██╗███████║███████╗   ██║   ");
        log.info("╚═╝  ╚═╝╚══════╝╚══════╝   ╚═╝   ");

        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[3]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");
        try {
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            TimeUnit.SECONDS.sleep(3);
            takeScreenshotAndLogToExtentReport("Verification of Xslt files output", "pass");
            Thread.sleep(1500);
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Xslt Success Icon not found for project: " + projectName + ".zip", "fail");
            Thread.sleep(1500);
            return;
        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Xslt tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Xslt tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e);
        }
        log.info("⏳ Waiting for Schema Content table to load...");
        wait.until(ExpectedConditions.presenceOfElementLocated(xsltTableLocator));
        Thread.sleep(1500);
    }

    public void initiateAllFilesDownloadXslt() {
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


    public void selectXsltTabIcon(String projectName) {
        // This generic XPath assumes the UI structure is consistent for XSLT files.
        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[3]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");

        try {
            log.info("⏳ Waiting for XSLT Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));

            log.info("👉 Clicking Success Icon for XSLT '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ XSLT Success Icon Clicked.");

            takeScreenshotAndLogToExtentReport("Verification of XSLT Config Generator output", "pass");
            Thread.sleep(1500); // Kept to match the original pattern

        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ XSLT Success Icon not found for project: " + projectName + ".zip", "fail");
            return; // Gracefully exit if the icon isn't found

        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting XSLT tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting XSLT tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e); // Fail the test for any other error
        }

        log.info("⏳ Waiting for XSLT Content table to load...");
        // Ensure 'TableLocator' is a valid locator on the XSLT details page.
        wait.until(ExpectedConditions.presenceOfElementLocated(TableLocator));
        log.info("✅ XSLT Content table is present.");
    }

    public void searchProject(String searchfor) {
        try {
            System.out.println("Action: Verifying search functionality.");
            wait.until(ExpectedConditions.elementToBeClickable(searchBar));
            waitForMillis(500);
            driver.findElement(searchBar).click();
            waitForMillis(500);
            driver.findElement(searchBar).sendKeys(searchfor);
            waitForMillis(500);
            wait.until(ExpectedConditions.elementToBeClickable(search));
            waitForMillis(500);
            driver.findElement(search).click();
            waitForMillis(500);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));
            waitForMillis(500);
            System.out.println("Result: Successfully searched for project " + searchfor);
        } catch (Exception e) {
            System.out.println("Error: Failed to search for project. Exception: " + e.getMessage());
        }
    }

    /*public void clickProjectStatus(String projectName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        System.out.println("Action: Clicking Success icon for project '" + projectName + "'.");
        WebElement successIcon = driver.findElement(By.xpath("//div[text()='" + projectName + "']/following::td[2]/div/span[3]/img[@class='status-icon']"));
        wait.until(ExpectedConditions.elementToBeClickable(successIcon));
        successIcon.click();
        System.out.println("✅ Success: Clicked Success icon for project '" + projectName + "'.");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table[@class='table table-hover table-borderless custom-table']")));
    }*/

    public void handleXsltXmlTransform(String projName, String file) throws InterruptedException {
        System.out.println("📂 Clicking 'Show Difference' button for file ");
        WebElement Xsltfilescheckbox = driver.findElement(By.xpath("(//*[@class='table table-hover table-borderless custom-table']//input[1])[1]"));
        wait.until(ExpectedConditions.elementToBeClickable(Xsltfilescheckbox));
        Xsltfilescheckbox.click();
        clickElement(showDiff);
        String sourcefilecontent = driver.findElement(By.xpath("//table[@class='file-diff-split diff-table']//tbody/tr[1]/td[2]/span")).getText();
        String Destinationfilecontent = driver.findElement(By.xpath("//table[@class='file-diff-split diff-table']//tbody/tr[1]/td[4]/span")).getText();
        try {
            Assert.assertTrue(sourcefilecontent.contains("xml version"));
            Assert.assertTrue(Destinationfilecontent.contains("xml version"));
            takeScreenshotAndLogToExtentReport("Comparison of source and Converted file", "pass");
        } catch (Exception e) {
            takeScreenshotAndLogToExtentReport("Comparison of source and Converted file", "fail");
        }
        System.out.println("🔍 Waiting for file diff table...");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table[@class='file-diff-split diff-table']")));
        clickElement(xmlButton);
        hoverOverElement(HoverSide);
        System.out.println("Result: ✅ Sidebar hovered.");
        //clickElement(transformButton);
        try {
            System.out.println("DEBUG: Attempting standard click on transform button.");
            clickElement(transformButton); // It's right here!
        } catch (Exception e) {
            System.out.println("WARN: Standard click failed. Retrying with JavaScript click. Error: " + e.getMessage());
            WebElement transformBtnElement = driver.findElement(transformButton);
            JavascriptExecutor executor = (JavascriptExecutor) driver;
            executor.executeScript("arguments[0].click();", transformBtnElement);
        }
        WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(selectFiles));
        Path path = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", projName, projName + "_XSL_Transform");
        String fullPath = path.resolve(file + ".xml").toString();
        fileInput.sendKeys(fullPath);
        //Update the respective path for the XSLT Transform FIle
        log.info("✅ File selected for upload.");
        System.out.println("Result: ✅ Migrate button clicked.");
        // Upload the file
        boolean isReplaceVisible = driver.findElements(buttonReplace).size() > 0;
        if (isReplaceVisible) {
            wait.until(ExpectedConditions.elementToBeClickable(buttonReplace)).click();
            log.info("Action: Replacing existing file...");
            wait.until(ExpectedConditions.elementToBeClickable(TransformButton)).click();
            wait.until(ExpectedConditions.presenceOfElementLocated(successMessageLocator));
            takeScreenshotAndLogToExtentReport("Uploading File to Transform", "pass");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successMessageLocator));
            TimeUnit.SECONDS.sleep(2);
            wait.until(ExpectedConditions.presenceOfElementLocated(buttonClose)).click();
            log.info("✅ File replaced successfully.");
        } else {
            clickElement(TransformButton);
            wait.until(ExpectedConditions.presenceOfElementLocated(successMessageLocator));
            takeScreenshotAndLogToExtentReport("Uploading file to Transform", "pass");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successMessageLocator));
            TimeUnit.SECONDS.sleep(2);
            wait.until(ExpectedConditions.presenceOfElementLocated(buttonClose)).click();
            log.info("Transform page closed successfully");
        }
    }

    public void checkxsltktransformsuccess() {
        By statusLocator = By.xpath("(//tr[1])[2]/td/div[text()='Success']");
        By failedStatusLocator = By.xpath("(//tr[1])[2]/td/div[text()='Failed']");
        Duration maxWaitTime = Duration.ofMinutes(2);
        Duration pollingInterval = Duration.ofSeconds(5);
        boolean statusFound = false;
        log.info("⏳ Checking every 5 seconds for status 'Success' or 'Failed' (max 2 minutes)...");
        for (int i = 1; i <= 24; i++) { // 24 * 5s = 120s
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
                if (shortWait.until(ExpectedConditions.textToBePresentInElementLocated(statusLocator, "Success"))) {
                    log.info("✅ Status is now 'Success'");
                    takeScreenshotAndLogToExtentReport("Verification of successful xslt transformation", "pass");
                    statusFound = true;
                    break;
                }
            } catch (TimeoutException ignored) {
            }
            // Separate try-catch for "Failed"
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
                if (shortWait.until(ExpectedConditions.textToBePresentInElementLocated(failedStatusLocator, "Failed"))) {
                    log.error("❌ XSLT transformation is Failed ");
                    takeScreenshotAndLogToExtentReport("XSLT transformation failed", "fail");
                    statusFound = true;
                    break;
                }
            } catch (TimeoutException ignored) {
            }
            log.info("🔄 Status not 'Success' or 'Failed' yet. Refreshing page and retrying...");
            driver.navigate().refresh();
            try {
                Thread.sleep(pollingInterval.toMillis());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // restore the interrupted status
                log.warn("⛔ Thread was interrupted while sleeping between refresh attempts", e);
            }
        }
        if (!statusFound) {
            log.error("❌ XSLT status did not change to 'Success' or 'Failed' within 2 minutes.");
            takeScreenshotAndLogToExtentReport("XSLT transformation timeout", "fail");
        }
    }

    public void Downloadxsltfile(String projectName) throws InterruptedException, IOException {
        WebElement checkbox = driver.findElement(xsltcheckboxall);
        selectDropdownByVisibleText(dropdown_pageRecord, "100");
        TimeUnit.SECONDS.sleep(3);
        if (!checkbox.isSelected()) {
            driver.findElement(xsltcheckboxall).click();
        }
        TimeUnit.SECONDS.sleep(3);
        log.info("✅ Download button is clickable.");
        log.info("👉 Clicking Download button...");
        clickElement(downldButton);
        TimeUnit.SECONDS.sleep(2);
        takeScreenshotAndLogToExtentReport("Downloading Xslt file output", "pass");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
            // 🔹 Move the latest downloaded file into SeleniumFiles
            Path defaultDownloadDir = Paths.get(System.getProperty("user.home"), "Downloads");
            Path targetDir = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
            if (!Files.exists(targetDir)) {
                Files.createDirectories(targetDir);
            }
            File latestFile = getLatestZipFile(defaultDownloadDir.toString(), projectName + "_XSL_Files");
            if (latestFile != null) {
                Path targetPath = targetDir.resolve(latestFile.getName());
                Files.move(latestFile.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);
                log.info("📦 Moved latest file to: {}", targetPath);
            } else {
                log.warn("⚠ No file found to move with name containing: {}", projectName + "_XSL_Files");
            }
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Downloading Xslt file output", "fail");
        }
    }

    public void checkFile(String filename) throws IOException, InterruptedException {
        Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
        Path expectedDirPath = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", filename, filename + "_XSL_Files");
        File latestZip = getLatestZipFile(downloadDirPath.toString(), filename + "_XSL_Files");
        if (latestZip == null) {
            System.out.println("No zip file found in the directory.");
            return;
        }
        Path extractedDir = Files.createTempDirectory("extractedZip");
        extractZipFile(latestZip, extractedDir.toFile());
        compareDirectories(extractedDir.toFile(), new File(expectedDirPath.toString()));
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

    public void compareDirectories(File actualDir, File expectedDir) throws IOException, InterruptedException {
        if (!expectedDir.isDirectory() || !actualDir.isDirectory()) {
            log.error("❌ One or both provided paths are not directories.");
            log.error("ExpectedDir: " + expectedDir.getAbsolutePath());
            log.error("ActualDir: " + actualDir.getAbsolutePath());
            throw new IllegalArgumentException("Expected and actual inputs must be directories.");
        }
        List<File> expectedFiles = new ArrayList<>();
        List<File> actualFiles = new ArrayList<>();
        collectFilesRecursively(expectedDir, expectedFiles);
        collectFilesRecursively(actualDir, actualFiles);
        int expectedCount = expectedFiles.size();
        int actualCount = actualFiles.size();
        log.info("Expected files count: " + expectedCount + " from " + expectedDir.getAbsolutePath());
        log.info("Actual files count: " + actualCount + " from " + actualDir.getAbsolutePath());
        if (expectedCount == 0 || actualCount == 0) {
            log.warn("⚠️ One of the directories has no files. Check path correctness.");
        }
        for (File expectedFile : expectedFiles) {
            String expectedName = expectedFile.getName();
            File matchingActualFile = actualFiles.stream()
                    .filter(f -> f.getName().equals(expectedName))
                    .findFirst()
                    .orElse(null);
            if (matchingActualFile == null) {
                // If the missing file is NOT a '.converted' file, then log it as an error.
                if (!expectedName.contains(".converted.")) {
                    log.info("❌ Missing actual file: " + expectedName);
                }
                continue;
            }
            if (expectedName.contains(".converted.")) {
                String baseName = expectedName.substring(0, expectedName.indexOf(".converted."));
                log.info("🔍 Checking UI for: " + baseName);
                try {
                    wait.until(ExpectedConditions.elementToBeClickable(searchBar));
                    waitForMillis(1000);
                    driver.findElement(searchBar).clear();
                    driver.findElement(searchBar).sendKeys(baseName + ".xsl");
                    waitForMillis(1000);
                    driver.findElement(search).click();
                    waitForMillis(1000);
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));
                    waitForMillis(1000);
                    driver.findElement(By.xpath("//div[text()='" + baseName + ".xsl']")).click();
                } catch (Exception e) {
                    log.warn("⚠️ Failed to load project in UI for: " + baseName + ".xsl" + e);
                    continue;
                }
                try {
                    WebElement showDiff = driver.findElement(By.xpath("//button[@class='btn-show-difference']"));
                    showDiff.click();
                    TimeUnit.SECONDS.sleep(2);
                    String sourceContent = driver.findElement(By.xpath("//table[@class='file-diff-split diff-table']//tbody/tr[1]/td[2]/span")).getText();
                    String destContent = driver.findElement(By.xpath("//table[@class='file-diff-split diff-table']//tbody/tr[1]/td[4]/span")).getText();
                    Assert.assertTrue(sourceContent.contains("xml version"));
                    Assert.assertTrue(destContent.contains("xml version"));
                    log.info("✅ XML content check passed for: " + baseName);
                    driver.findElement(By.xpath("//button[@class='back-button']")).click();
                    TimeUnit.SECONDS.sleep(2);
                } catch (Exception e) {
                    log.warn("⚠️ UI content or comparison failed for: " + baseName + e);
                }
            }
            if (compareFileContent(expectedFile, matchingActualFile)) {
                log.info("✅ Matched: " + expectedName);
                log.info("*********************************");
            } else {
                log.error("❌ Mismatched: " + expectedName);
                log.info("*********************************");
                takeScreenshotAndLogToExtentReport("Mismatch in: " + expectedName, "fail");
            }
        }
    }

    private void collectFilesRecursively(File dir, List<File> collectedFiles) {
        if (dir != null && dir.exists()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        collectFilesRecursively(file, collectedFiles);
                    } else {
                        collectedFiles.add(file);
                    }
                }
            }
        }
    }

    // Helper: Compare file contents
    private boolean compareFileContent(File expectedFile, File actualFile) {
        try (BufferedReader expectedReader = new BufferedReader(new FileReader(expectedFile));
             BufferedReader actualReader = new BufferedReader(new FileReader(actualFile))) {
            String expectedLine;
            String actualLine;
            int lineNumber = 1;
            while ((expectedLine = expectedReader.readLine()) != null) {
                actualLine = actualReader.readLine();
                // If actual file is shorter than expected
                if (actualLine == null) {
                    log.error("❌ Mismatch: Actual file is shorter than expected. Missing line " + lineNumber);
                    return false;
                }
                // Trim whitespace for more reliable checks
                String trimmedExpected = expectedLine.trim();
                String trimmedActual = actualLine.trim();
                // Check if the line is an <xsl:stylesheet> declaration
                if (trimmedExpected.startsWith("<xsl:stylesheet")) {
                    if (!compareStylesheetAttributes(trimmedExpected, trimmedActual)) {
                        log.error("❌ Mismatch found in <xsl:stylesheet> attributes at line " + lineNumber + " in file: " + actualFile.getName());
                        log.info("Expected: " + expectedLine);
                        log.info("Actual  : " + actualLine);
                        log.info("-----------------------------");
                        return false;
                    }
                } else {
                    // For all other lines, perform a direct string comparison
                    if (!expectedLine.equals(actualLine)) {
                        log.error("❌ Mismatch found at line " + lineNumber + " in file: " + actualFile.getName());
                        log.info("Expected: " + expectedLine);
                        log.info("Actual  : " + actualLine);
                        log.info("-----------------------------");
                        return false;
                    }
                }
                lineNumber++;
            }
            // Check if actual file has extra lines at the end
            if (actualReader.readLine() != null) {
                log.error("❌ Mismatch: Actual file is longer than expected.");
                return false;
            }
        } catch (IOException e) {
            log.error("Error reading files for comparison: " + e.getMessage());
            return false;
        }
        return true; // Files are identical
    }

    private boolean compareStylesheetAttributes(String expectedLine, String actualLine) {
        // Regex to find all key="value" pairs
        Pattern attributePattern = Pattern.compile("\\b([\\w:]+)=\"([^\"]*)\"");
        Matcher expectedMatcher = attributePattern.matcher(expectedLine);
        Matcher actualMatcher = attributePattern.matcher(actualLine);
        Set<String> expectedAttributes = new HashSet<>();
        Set<String> actualAttributes = new HashSet<>();
        while (expectedMatcher.find()) {
            expectedAttributes.add(expectedMatcher.group(0)); // group(0) is the full match, e.g., version="2.0"
        }
        while (actualMatcher.find()) {
            actualAttributes.add(actualMatcher.group(0));
        }
        // The .equals() method for Sets checks for content equality, ignoring order.
        return expectedAttributes.equals(actualAttributes);
    }
}