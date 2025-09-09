package com.example.pages;

import com.example.utils.BaseClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.io.*;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class MapperPage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(MapperPage.class);
    private String currentProjectName;
    private WebDriver driver;
    private WebDriverWait wait;
    private By Mapper_Column = By.xpath("//button[contains(text(),'Columns')]");
    private By Mapper_Column_selectall = By.xpath("(//label[contains(text(),'Select All')])[1]/input");
    private By MapperCheckboxLocator = By.xpath("//tr/td/div[text()='Success']/preceding::td/input[@type='checkbox']");
    private static By viewButton = By.xpath("//button[@class='btn-view']");
    private By downloadButton = By.xpath("//button[@class='cloud-download'][1]");
    private By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private By dropdown_pageRecord = By.xpath("//*[@id='recordsPerPage']");
    private By allProcessLinks = By.xpath("//span[@class='btn-mermaid']");
    private By downloadDiagramIconLocator = By.xpath("//button[@title='Download Diagram']");
    private By closeDiagramViewButton = By.xpath("(//button[5]//i[@class='fas fa-times'])[1]");
    private By checkboxall = By.xpath("(//*[@class=\"table-responsive\"]/div//input)[1]");
    private By successPopup = By.xpath("//div[contains(text(), 'Download request accepted.')]");
    private By downldButton = By.xpath("//button[@class='cloud-download'][1]");
    private By TableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");

    public MapperPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(300));
    }

    public void selectMappertab(String projectName) throws InterruptedException {

        log.info("███╗   ███╗  █████╗  ██████╗  ██████╗  ███████╗ ██████╗ ");
        log.info("████╗ ████║ ██╔══██╗ ██╔══██╗ ██╔══██╗ ██╔════╝ ██╔══██╗");
        log.info("██╔████╔██║ ███████║ ██████╔╝ ██████╔╝ █████╗   ██████╔╝");
        log.info("██║╚██╔╝██║ ██╔══██║ ██╔══╝   ██╔══╝   ██╔══╝   ██╔══██╗");
        log.info("██║ ╚═╝ ██║ ██║  ██║ ██║      ██║      ███████╗ ██║  ██╗");
        log.info("╚═╝     ╚═╝ ╚═╝  ╚═╝ ╚═╝      ╚═╝      ╚══════╝ ╚═╝  ╚═╝");

        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[5]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");
        try {
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            takeScreenshotAndLogToExtentReport("Verification of Mapper Documents", "pass");
            Thread.sleep(1500);
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Mapper Documents Success Icon not found for project: " + projectName + ".zip", "fail");
            Thread.sleep(1500);
            return;
        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Mapper Documents tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Mapper Documents tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e);
        }
        log.info("⏳ Waiting for Mapper Documents Content table to load...");
        Thread.sleep(1500);
    }

    public void initiateAllFilesDownloadMapper() {
        log.info("👉 Setting page records to 100...");
        Select recordsDropdown = new Select(driver.findElement(dropdown_pageRecord));
        recordsDropdown.selectByVisibleText("100");

        log.info("⏳ Waiting for all checkboxes to be available after page reload...");
        WebElement selectAllCheckbox = wait.until(ExpectedConditions.elementToBeClickable(checkboxall));

        if (!selectAllCheckbox.isSelected()) {
            // Updated log message for Mapper context
            log.info("👉 Selecting the 'select all' checkbox for Mapper files.");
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
            // Updated comment for Mapper context
            // takeScreenshotAndLogToExtentReport("Downloading Mapper file output", "pass");

            log.info("⏳ Waiting for request success message to disappear...");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(successPopup));
            log.info("✅ Download request success message disappeared.");

        } catch (TimeoutException e) {
            log.error("❌ Download request was not successful: Success message did not appear in time.");
            // takeScreenshotAndLogToExtentReport("Downloading Mapper file output", "fail");
            // Updated error message for Mapper context
            throw new AssertionError("Mapper file download request failed because the success message did not appear.", e);
        }
    }

    public void selectMapperTabIcon(String projectName) {
        // This generic XPath assumes the UI structure is consistent for Mapper files.
        By successIconLocator = By.xpath("(//div[text()='" + projectName + ".zip" + "']/following::span[5]//img)[1]");
        log.info("🔍 Result: Project '{}' found.", projectName + ".zip");

        try {
            log.info("⏳ Waiting for Mapper Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));

            log.info("👉 Clicking Success Icon for Mapper '{}'...", projectName + ".zip");
            driver.findElement(successIconLocator).click();
            log.info("✅ Mapper Success Icon Clicked.");

            takeScreenshotAndLogToExtentReport("Verification of Mapper output", "pass");
            Thread.sleep(1500); // Kept to match the original pattern

        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName + ".zip", e);
            takeScreenshotAndLogToExtentReport("❌ Mapper Success Icon not found for project: " + projectName + ".zip", "fail");
            return; // Gracefully exit if the icon isn't found

        } catch (Exception e) {
            log.error("❌ Unexpected error while selecting Mapper tab for '{}': {}", projectName + ".zip", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception while selecting Mapper tab for project: " + projectName + ".zip", "fail");
            throw new RuntimeException(e); // Fail the test for any other error
        }

        log.info("⏳ Waiting for Mapper Content table to load...");
        // Ensure 'TableLocator' is a valid locator on the Mapper details page.
        wait.until(ExpectedConditions.presenceOfElementLocated(TableLocator));
        log.info("✅ Mapper Content table is present.");
    }

    public void validate_Mapper() throws InterruptedException {
        WebElement clmcheckbox = driver.findElement(Mapper_Column_selectall);
        if (!clmcheckbox.isSelected()) {
            driver.findElement(Mapper_Column).click();
            driver.findElement(Mapper_Column_selectall).click();
            driver.findElement(Mapper_Column).click();
        }
        log.info("👉 Selecting Mapper file checkbox...");
        wait.until(ExpectedConditions.elementToBeClickable(MapperCheckboxLocator));
        WebElement checkbox = driver.findElement(MapperCheckboxLocator);
        if (!checkbox.isSelected()) {
            driver.findElement(MapperCheckboxLocator).click();
        }
        log.info("✅ Mapper file checkbox selected.");
        Thread.sleep(1500);
    }

    public void Mapper_viewButton() throws InterruptedException {
        WebElement checkbox = driver.findElement(MapperCheckboxLocator);
        if (!checkbox.isSelected()) {
            log.info("👉 Checkbox is not selected before so selecting...");
            driver.findElement(MapperCheckboxLocator).click();
        }
        log.info("👉 Clicking View button...");
        clickElement(viewButton);
        Thread.sleep(2000);
    }

    public void Mapper_Use_Cases() throws InterruptedException {
        log.info("👉 Viewing Mapper Content: 'Use Cases'");
        clickMapperContent("Use Cases");
        Thread.sleep(1500);
        log.info("👉Clicked Use Cases...");
    }

    public void Mapper_Processes() throws InterruptedException {
        log.info("👉 Viewing Mapper Content: 'Processes'");
        clickMapperContent("Processes");
        Thread.sleep(1500);
        log.info("👉Clicked Processes...");
    }

    public void Mapper_Activities() throws InterruptedException {
        Thread.sleep(1500);
    }

    public void Mapper_Transitions() throws InterruptedException {
        log.info("👉 Viewing Mapper Content: 'Transitions'");
        clickMapperContent("Transition", "Transitions");
        Thread.sleep(1500);
        log.info("👉Clicked Transitions...");
    }

    public void Mapper_Field_Mappings() throws InterruptedException {
        log.info("👉 Viewing Mapper Content: 'Field Mappings'");
        clickMapperContent("Field Mappings");
        Thread.sleep(1500);
        log.info("👉Clicked Field Mappings...");
    }

    public void Mapper_Mapping_References() throws InterruptedException {
        log.info("👉 Viewing Mapper Content: 'Mapping References'");
        clickMapperContent("Mapping References");
        Thread.sleep(1500);
        log.info("👉Clicked Mapping References...");
    }

    public void DownloadMapperfile() {
        WebElement checkbox = driver.findElement(MapperCheckboxLocator);
        if (!checkbox.isSelected()) {
            log.info("👉 Checkbox is not selected before so selecting...");
            driver.findElement(MapperCheckboxLocator).click();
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
            takeScreenshotAndLogToExtentReport("Downloading Mapper Documents output", "pass");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Downloading Failed for Mapper Documents output", "fail");
        }
    }

    public void VerifyUsecase(String projectName) throws InterruptedException {
        this.currentProjectName = projectName;
        setPageSizeTo100();
        Mapper_Use_Cases();
        Path useCasesPath = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", projectName, projectName + "_Mapper_Usecases_Process");
        File useCasesDir = useCasesPath.toFile();
        if (!useCasesDir.exists() || !useCasesDir.isDirectory()) {
            log.warn("⚠️ Use cases SVG directory not found, skipping this validation step: {}", useCasesPath);
            return;
        }
        File[] svgFiles = useCasesDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".svg"));
        if (svgFiles == null || svgFiles.length == 0) {
            log.warn("⚠️ No .svg files found in directory, skipping validation: {}", useCasesPath);
            return;
        }
        log.info("Found {} Use case Marmaid Diagrams to process.", svgFiles.length);
        List<String> validationErrors = new ArrayList<>();
        for (File svgFile : svgFiles) {
            String baseFileName = svgFile.getName().substring(0, svgFile.getName().lastIndexOf('.'));
            Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
            try {
                log.info("Processing Use case marmaid diagram:: {}", baseFileName);

                WebElement useCaseLink = findLinkByPartialText(baseFileName, allProcessLinks);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", useCaseLink);
                log.info(" -> Clicked link for '{}'.", baseFileName);
                Thread.sleep(1000);

                cleanDownloadDirectory(downloadDirPath.toString(), ".svg");


                // First download attempt
                wait.until(ExpectedConditions.elementToBeClickable(downloadDiagramIconLocator)).click();
                log.info(" -> Clicked download icon. Attempt 1.");
                File downloadedFile = waitForFileToDownload(downloadDirPath.toString(), ".svg", 20, false);  // <- not final attempt

                // If the first attempt fails, try one more time
                if (downloadedFile == null) {
                    log.warn(" -> ⚠️ File not found on first attempt. Retrying download for '{}'.", baseFileName);
                    Thread.sleep(1000);

                    // Second download attempt
                    wait.until(ExpectedConditions.elementToBeClickable(downloadDiagramIconLocator)).click();
                    log.info(" -> Clicked download icon. Attempt 2.");
                    downloadedFile = waitForFileToDownload(downloadDirPath.toString(), ".svg", 20, true); // <- final attempt
                }

                // Final check after potential retry
                if (downloadedFile == null) {
                    String error = "VALIDATION FAILED: Could not find downloaded .svg file for " + baseFileName + " after 2 attempts.";
                    log.error(" -> ❌ " + error);
                    takeScreenshotAndLogToExtentReport("Could not find downloaded .svg file for " + baseFileName + " after 2 attempts.", "fail");
                    validationErrors.add(error);
                } else {
                    // Success: proceed with file comparison
                    if (!compareSvgFiles(svgFile, downloadedFile)) {
                        String error = "VALIDATION FAILED: SVG content for '" + baseFileName + "' does not match.";
                        log.error(" -> ❌ " + error);
                        takeScreenshotAndLogToExtentReport("VALIDATION FAILED: SVG content for '" + baseFileName + "' does not match", "fail");
                        validationErrors.add(error);
                    }
                }

                wait.until(ExpectedConditions.elementToBeClickable(closeDiagramViewButton)).click();
                log.info(" -> Closed marmaid diagram view.");
                Thread.sleep(1000);
            } catch (Exception e) {
                String error = "An exception occurred on Use case '" + baseFileName + "': " + e.getMessage();
                log.error("❌ " + error);
                takeScreenshotAndLogToExtentReport("An exception occurred Use case'" + baseFileName + "': " + e.getMessage(), "fail");
                validationErrors.add(error);
            }
        }
    }

    public void VerifyProcesses(String projectName) throws InterruptedException {
        this.currentProjectName = projectName;
        Mapper_Processes();
        setPageSizeTo100();
        Path processesPath = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", projectName, projectName + "_Mapper_Processes_Process");
        File processesDir = processesPath.toFile();
        if (!processesDir.exists() || !processesDir.isDirectory()) {
            log.warn("⚠️ Processes SVG directory not found, skipping validation: {}", processesPath);
            return;
        }
        File[] svgFiles = processesDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".svg"));
        if (svgFiles == null || svgFiles.length == 0) {
            log.warn("⚠️ No .svg files found in directory, skipping validation: {}", processesPath);
            return;
        }
        log.info("Found {} process marmaid diagrams to process.", svgFiles.length);
        List<String> validationErrors = new ArrayList<>();
        for (File svgFile : svgFiles) {
            String baseFileName = svgFile.getName().substring(0, svgFile.getName().lastIndexOf('.'));
            By allProcessLinks = By.xpath("//span[@class='btn-mermaid']");
            //By downloadDiagramIconLocator = By.xpath("(//button[1]//i[@class='fas fa-download'])[1]");
            By closeDiagramViewButton = By.xpath("(//button[5]//i[@class='fas fa-times'])[1]");
            Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
            try {
                log.info("Processing process marmaid diagram: {}", baseFileName);
                WebElement processLink = findLinkByPartialText(baseFileName, allProcessLinks);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].click();", processLink);
                log.info(" -> Clicked link for '{}'.", baseFileName);
                Thread.sleep(1000);

                cleanDownloadDirectory(downloadDirPath.toString(), ".svg");
                // First download attempt
                wait.until(ExpectedConditions.elementToBeClickable(downloadDiagramIconLocator)).click();
                log.info(" -> Clicked download icon. Attempt 1.");
                File downloadedFile = waitForFileToDownload(downloadDirPath.toString(), ".svg", 20, false);  // <- not final attempt

                // If the first attempt fails, try one more time
                if (downloadedFile == null) {
                    log.warn(" -> ⚠️ File not found on first attempt. Retrying download for '{}'.", baseFileName);
                    Thread.sleep(1000);

                    // Second download attempt
                    wait.until(ExpectedConditions.elementToBeClickable(downloadDiagramIconLocator)).click();
                    log.info(" -> Clicked download icon. Attempt 2.");
                    downloadedFile = waitForFileToDownload(downloadDirPath.toString(), ".svg", 20, true); // <- final attempt
                }

                // Final check after potential retry
                if (downloadedFile == null) {
                    String error = "VALIDATION FAILED: Could not find downloaded .svg file for " + baseFileName + " after 2 attempts.";
                    log.error(" -> ❌ " + error);
                    takeScreenshotAndLogToExtentReport("Could not find downloaded .svg file for " + baseFileName + " after 2 attempts.", "fail");
                    validationErrors.add(error);
                } else {
                    // Success: proceed with file comparison
                    if (!compareSvgFiles(svgFile, downloadedFile)) {
                        String error = "VALIDATION FAILED: SVG content for '" + baseFileName + "' does not match.";
                        log.error(" -> ❌ " + error);
                        takeScreenshotAndLogToExtentReport("VALIDATION FAILED: SVG content for  '" + baseFileName + "' does not match.", "fail");
                        validationErrors.add(error);
                    }
                }

                wait.until(ExpectedConditions.elementToBeClickable(closeDiagramViewButton)).click();
                log.info(" -> Closed marmaid diagram view.");
                Thread.sleep(1000);
            } catch (Exception e) {
                String error = "An exception occurred on process marmaid diagram '" + baseFileName + "': " + e.getMessage();
                log.error("❌ " + error);
                takeScreenshotAndLogToExtentReport("An exception occurred on process marmaid diagram'" + baseFileName + "': " + e.getMessage(), "fail");
                validationErrors.add(error);
            }
        }
        closeMapperWindow();
    }

    private WebElement findLinkByPartialText(String baseFileName, By allLinksLocator) {
        try {
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(allLinksLocator, 1));
        } catch (TimeoutException e) {
            log.warn("Timed out waiting for more than 1 link, trying to wait for just the first one...");
            wait.until(ExpectedConditions.presenceOfElementLocated(allLinksLocator));
        }
        List<WebElement> allLinks = driver.findElements(allLinksLocator);
        //log.info("Found {} total links on the page to check.", allLinks.size());
        for (WebElement link : allLinks) {
            String visibleLinkText = link.getText().trim();
            //log.info("--> Checking link with visible text: '{}'", visibleLinkText);
            if (visibleLinkText.isEmpty()) {
                continue; // Skip any links that have no visible text
            }
            String cleanedVisibleText = visibleLinkText;
            if (cleanedVisibleText.endsWith(" ...")) {
                cleanedVisibleText = cleanedVisibleText.substring(0, cleanedVisibleText.length() - 4);
            }
            if (baseFileName.startsWith(cleanedVisibleText)) {
                //log.info("✅ Found best match for '{}' with cleaned visible text '{}'", baseFileName, cleanedVisibleText);
                return link; // We found it!
            }
        }
        throw new NoSuchElementException("Could not find a visible link matching part of the name: " + baseFileName);
    }

    public void clickMapperContent(String... possibleTexts) {
        try {
            for (String text : possibleTexts) {
                log.info("🔍 Looking for Mapper button: {}", text);
                List<WebElement> elements = driver.findElements(By.xpath(".//a[normalize-space(text())='" + text + "']"));
                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                    wait.until(ExpectedConditions.elementToBeClickable(elements.get(0)));
                    log.info("👉 Clicking on Mapper button: {}", text);
                    elements.get(0).click();
                    log.info("✅ Successfully clicked the Mapper button: {}", text);
                    return;
                }
            }
            throw new RuntimeException("❌ None of the Mapper buttons were found: " + String.join(", ", possibleTexts));
        } catch (Exception e) {
            log.error("Error: Failed to click any Mapper button: {}. Exception: {}", String.join(", ", possibleTexts), e.getMessage());
        }
    }

    public void checkFile(String filename) throws IOException, InterruptedException {
        this.currentProjectName = filename;
        Mapper_viewButton();
        Path downloadDirPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles");
        Path expectedDirPath = Paths.get(System.getProperty("user.dir"), "commonFolder", "TestingData", filename, filename + "_Mapper_Files");
        File latestZip = getLatestZipFile(downloadDirPath.toString(), filename + "_Mapper_Files");
        if (latestZip == null) {
            System.out.println("No zip file found in the directory.");
            return;
        }
        Path extractedDir = Files.createTempDirectory("extractedZip");
        extractZipFile(latestZip, extractedDir.toFile());
        compareDirectories(extractedDir.toFile(), new File(expectedDirPath.toString()));
        log.info("👉 Viewing Mapper Content: 'Use Cases'");
        clickMapperContent("Use Cases");
        Thread.sleep(1500);
        log.info("👉Clicked Use Cases...");
    }

    public void closeMapperWindow() {
        By closeButtonLocator = By.xpath("//button[@class='btn-eye']");
        log.info("👉 Closing Mapper grid window");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeButtonLocator)).click();
            Thread.sleep(1500);
            // ✅ Success Screenshot
            takeScreenshotAndLogToExtentReport("Closing Mapper window", "pass");
        } catch (Exception e) {
            log.error("❌ Failed to close Mapper window", e);
            // ❌ Failure Screenshot
            takeScreenshotAndLogToExtentReport("Failed to close Mapper window", "fail");
        }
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
                    log.info("Missing directory in actual result: " + expectedFile.getAbsolutePath());
                    continue;
                }
                compareDirectories(actualFile, expectedFile);
            } else {
                // ✅ Only compare Excel files
                if (!expectedFile.getName().toLowerCase().endsWith(".csv")) {
                    log.info("⏭️ Skipping non-CSV file: " + expectedFile.getName());
                    continue;
                }
                if (!actualFile.exists()) {
                    log.info("❌ Missing file in actual result: " + expectedFile.getName());
                    continue;
                }
                String folderPath = expectedFile.getParentFile().getName();
                if (compareCsvFiles(expectedFile, actualFile)) {
                    processMatchingFile(expectedFile, folderPath);
                } else {
                    processMismatchedFile(expectedFile, folderPath);
                }
            }
        }
    }

    public void processMatchingFile(File expectedFile, String folderName) throws IOException, InterruptedException {
        String fileName = expectedFile.getName();
        if (fileName.contains("Use Cases")) {
            Mapper_Use_Cases();
            log.info("Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Connections Configurations", "pass");
        } else if (fileName.contains("Processes")) {
            Mapper_Processes();
            log.info("Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Confluent ConnectorsCheck", "pass");
        } else if (fileName.contains("Activities")) {
            Mapper_Activities();
            log.info("Matched: " + fileName);
            // takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> CFK Kafka Topics Resource", "pass");
        } else if (fileName.contains("Transitions")) {
            Mapper_Transitions();
            log.info("Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Shell Script", "pass");
        } else if (fileName.contains("Field Mappings")) {
            Mapper_Field_Mappings();
            log.info("Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Shell Script", "pass");
        } else if (fileName.contains("Mapping References")) {
            Mapper_Mapping_References();
            log.info("Matched: " + fileName);
            //takeScreenshotAndLogToExtentReport("File Content Matched: " + fileName + " -> Shell Script", "pass");
        }
        log.info("******************************************************************************************************");
    }

    public void processMismatchedFile(File expectedFile, String folderName) throws IOException, InterruptedException {
        String fileName = expectedFile.getName();
        if (fileName.contains("Use Cases")) {
            Mapper_Use_Cases();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " ", "fail");
        } else if (fileName.contains("Processes")) {
            Mapper_Processes();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " ", "fail");
        } else if (fileName.contains("Activities")) {
            Mapper_Activities();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " ", "fail");
        } else if (fileName.contains("Transitions")) {
            Mapper_Transitions();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " ", "fail");
        } else if (fileName.contains("Field Mappings")) {
            Mapper_Field_Mappings();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " ", "fail");
        } else if (fileName.contains("Mapping References")) {
            Mapper_Mapping_References();
            log.info("❌ Mismatched: " + fileName);
            takeScreenshotAndLogToExtentReport("File Content Mismatched: " + fileName + " ", "fail");
        }
        log.info("******************************************************************************************************");
    }

    public static boolean compareCsvFiles(File expectedFile, File actualFile) {
        try {
            List<String> expectedLines = Files.readAllLines(expectedFile.toPath());
            List<String> actualLines = Files.readAllLines(actualFile.toPath());
            int maxLines = Math.max(expectedLines.size(), actualLines.size());
            boolean mismatchFound = false;
            for (int i = 0; i < maxLines; i++) {
                String expectedLine = i < expectedLines.size() ? normalizeLine(expectedLines.get(i)) : "<NO LINE>";
                String actualLine = i < actualLines.size() ? normalizeLine(actualLines.get(i)) : "<NO LINE>";
                if (!expectedLine.equals(actualLine)) {
                    log.error("Mismatch at line " + (i + 1) + " in file: " + expectedFile.getName());
                    log.info("Expected: " + expectedLine);
                    log.info("Actual : " + actualLine);
                    log.info("--------------------------------------------------");
                    mismatchFound = true;
                }
            }
            return !mismatchFound;
        } catch (IOException e) {
            log.error("❌ Failed to read or compare CSV files: " + expectedFile.getName(), e);
            return false;
        }
    }

    public static String normalizeLine(String line) {
        if (line == null) return "";
        // Normalize spaces
        line = line.replaceAll("\\s+", " ").trim();
        // Replace dynamic project email like prj12345_name@psyncopate.com with a placeholder
        line = line.replaceAll("prj\\d+_[^\\s@]+@psyncopate\\.com", "__MASKED_EMAIL__");
        return line;
    }

    private File getLatestFileFromDir(String dirPath, String fileExtension) {
        File dir = new File(dirPath);
        // List all files that end with the specified extension
        File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(fileExtension));
        if (files == null || files.length == 0) {
            return null;
        }
        return Arrays.stream(files)
                .max(Comparator.comparingLong(File::lastModified))
                .orElse(null);
    }

    private boolean compareSvgFiles(File expectedFile, File actualFile) {
        log.info(" -> Comparing expected file [{}] with downloaded file [{}].", expectedFile.getName(), actualFile.getName());
        try {
            List<String> expectedLines = Files.readAllLines(expectedFile.toPath());
            List<String> actualLines = Files.readAllLines(actualFile.toPath());
            if (expectedLines.size() != actualLines.size()) {
                log.error(" -> Mismatch: Line counts differ. Expected: {}, Actual: {}.", expectedLines.size(), actualLines.size());
                return false;
            }
            Pattern dynamicIdPattern = Pattern.compile("id=\"flowchart-.*?-\\d+\"");
            for (int i = 0; i < expectedLines.size(); i++) {
                String expectedLine = expectedLines.get(i).trim();
                String actualLine = actualLines.get(i).trim();
                if (dynamicIdPattern.matcher(expectedLine).find()) {
                    //log.info(" -> Ignoring comparison for dynamic ID line {}.", i + 1);
                    continue; // Move to the next line
                }
                if (!expectedLine.equals(actualLine)) {
                    log.error(" -> Mismatch found at line {}.", i + 1);
                    log.error(" Expected: {}", expectedLine);
                    log.error(" Actual : {}", actualLine);
                    return false;
                }
            }
            log.info(" -> ✅ File content comparison successful.");
            return true;
        } catch (IOException e) {
            log.error(" -> ❌ Error comparing SVG files: {}", e.getMessage(), e);
            return false;
        }
    }

    private void cleanDownloadDirectory(String dirPath, String extension) {
        File dir = new File(dirPath);
        File[] filesToDelete = dir.listFiles((d, name) -> name.toLowerCase().endsWith(extension));
        if (filesToDelete != null) {
            //log.info(" -> Cleaning {} old file(s) from download directory...", filesToDelete.length);
            for (File file : filesToDelete) {
                file.delete();
            }
        }
    }

    public void setPageSizeTo100() {
        try {
            log.info("Attempting to set page size to 100...");
            // This calls the helper method you already have in your framework
            selectDropdownByVisibleText(dropdown_pageRecord, "100");
            Thread.sleep(2000); // Wait for the table to reload with new records
            log.info("✅ Successfully set page size to 100.");
        } catch (Exception e) {
            log.warn("⚠️ Could not set page size to 100. Some elements may be on other pages. Error: {}", e.getMessage());
        }
    }

    private File waitForFileToDownload(String dirPath, String extension, int timeoutInSeconds, boolean isFinalAttempt) throws InterruptedException {
        long endTime = System.currentTimeMillis() + (timeoutInSeconds * 1000L);
        File dir = new File(dirPath);

        while (System.currentTimeMillis() < endTime) {
            File[] matchingFiles = dir.listFiles((d, name) -> name.toLowerCase().endsWith(extension.toLowerCase()));
            if (matchingFiles != null && matchingFiles.length > 0) {
                File latestFile = getLatestFile(matchingFiles);
                if (latestFile != null && latestFile.length() > 0 && !isFileLocked(latestFile)) {
                    log.info(" -> ✅ Downloaded file found: {} ({} bytes)", latestFile.getName(), latestFile.length());
                    return latestFile;
                } else {
                    log.info("  ⏳ File found but still downloading or empty: {}", latestFile.getName());
                }
            }
            Thread.sleep(1000);
        }

        if (isFinalAttempt) {
            log.error("  ❌ Timed out after {} seconds waiting for file with extension '{}'", timeoutInSeconds, extension);
        } else {
            log.info("  ℹ️ Timed out after {} seconds waiting for file with extension '{}' (will retry)", timeoutInSeconds, extension);
        }

        logCurrentFilesInDirectory(dirPath, extension);
        return null;
    }

    private File getLatestFile(File[] files) {
        return Arrays.stream(files)
                .filter(File::isFile)
                .max(Comparator.comparingLong(File::lastModified))
                .orElse(null);
    }

    private boolean isFileLocked(File file) {
        try (RandomAccessFile raf = new RandomAccessFile(file, "rw");
             FileChannel channel = raf.getChannel();
             FileLock lock = channel.tryLock()) {
            return lock == null; // If lock can't be obtained, it's still in use
        } catch (Exception e) {
            return true; // Assume locked on error
        }
    }

    private void logCurrentFilesInDirectory(String dirPath, String extension) {
        File dir = new File(dirPath);
        File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(extension.toLowerCase()));
        if (files != null && files.length > 0) {
            log.info("📂 Current files with '{}' extension in '{}':", extension, dirPath);
            for (File f : files) {
                log.info(" - {} ({} bytes)", f.getName(), f.length());
            }
        } else {
            log.info("📂 No '{}' files found in '{}'", extension, dirPath);
        }
    }
}