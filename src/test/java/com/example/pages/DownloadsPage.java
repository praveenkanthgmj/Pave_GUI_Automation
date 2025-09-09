package com.example.pages;

import com.example.utils.BaseClass;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.time.Duration;

public class DownloadsPage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(DownloadsPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    // --- Locators for Downloads Page ---
    private By dropdownMenuButton = By.xpath("//button[@id='dropdownMenuButton']");
    private By downloadsLink = By.xpath("//button[descendant::img[@alt='Downloads Icon']]");
    private By downloadSuccessPopup = By.xpath("//div[text()='File downloaded successfully.']");
    private By downloadsPageHeader = By.xpath("//span[@class='ag-header-cell-text' and normalize-space()='Download ID']");

    public DownloadsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(300));
    }

    //@Step("Navigating to the main Downloads page")
    public void navigateToDownloadsPage() {
        log.info("👉 Navigating to the Downloads page...");
        driver.findElement(dropdownMenuButton).click();

        wait.until(ExpectedConditions.elementToBeClickable(downloadsLink)).click();
        log.info("👉 Downloads button Clicked...");
        //wait.until(ExpectedConditions.visibilityOfElementLocated(downloadsPageHeader));
        log.info("✅ Successfully navigated to the Downloads page.");
    }

    //@Step("Finding and downloading {fileType} file for project: {projectName} with expected ID: {expectedProjectId}")
    public void findAndDownloadFile(String projectName, String fileType, String expectedProjectId) {
        // --- Setup for the advanced polling loop ---
        final Duration maxWaitTime = Duration.ofMinutes(10);
        final Duration pollingInterval = Duration.ofSeconds(15);
        final long startTime = System.currentTimeMillis();

        boolean statusFound = false;
        String actualFileName = null;

        log.info("⏳ Checking every {} seconds for status 'Success' (max wait: {})...", pollingInterval.toSeconds(), maxWaitTime);

        // --- Main Polling Loop ---
        while (Duration.ofMillis(System.currentTimeMillis() - startTime).compareTo(maxWaitTime) < 0) {
            try {
                // First, locate the correct row using Project ID and Type to ensure we're watching the right element
                String rowXpath = String.format(
                        "//tr[td[3][normalize-space()='%s'] and td[4][normalize-space()='%s']]",
                        expectedProjectId,
                        fileType
                );
                // Define the locator for the status cell (6th column) within that specific row
                By statusLocator = By.xpath(rowXpath + "/td[6]");

                // Extract the filename (5th column) from the same row
                actualFileName = driver.findElement(By.xpath(rowXpath + "/td[5]")).getText().trim();

                // Use a short, intelligent wait to check for the "Success" text
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
                if (shortWait.until(ExpectedConditions.textToBePresentInElementLocated(statusLocator, "Success"))) {
                    log.info("✅ Status is now 'Success' for file: '{}'", actualFileName);
                    // takeScreenshotAndLogToExtentReport("✅ Verification of successful execution", "pass");
                    statusFound = true;
                    break; // Exit the main while loop
                }
            } catch (TimeoutException ignored) {
                // This is expected if the status is not yet "Success" after the 10-second shortWait.
            } catch (NoSuchElementException e) {
                log.info("Row for Project ID '{}' and Type '{}' not yet visible.", expectedProjectId, fileType);
            }

            // If status was not found, refresh and wait for the next polling interval
            log.info("🔄 Status not 'Success' yet. Refreshing page and waiting {} seconds...", pollingInterval.toSeconds());
            driver.navigate().refresh();
            try {
                Thread.sleep(pollingInterval.toMillis());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                Assert.fail("Test was interrupted while waiting for download status.");
            }
        }

        if (!statusFound) {
            Assert.fail("Timeout: Download for Project ID '" + expectedProjectId + "' did not succeed within " + maxWaitTime.toMinutes() + " minutes.");
        }

        // --- Proceed with Download ---
        log.info("Proceeding to download the file: '{}'", actualFileName);
        String finalRowXpath = String.format(
                "//tr[td[3][normalize-space()='%s'] and td[5][contains(., '%s')]]",
                expectedProjectId,
                actualFileName
        );
        WebElement targetRow = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.xpath(finalRowXpath)));
        targetRow.click();
        log.info("👉 Selected row for Project ID '{}' and File '{}'", expectedProjectId, actualFileName);

        By globalDownloadButton = By.xpath("//button[contains(@class,'cloud-download') and not(@disabled)]");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(globalDownloadButton)).click();
        log.info("👉 Clicked the global download button for '{}'.", actualFileName);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(downloadSuccessPopup));
        log.info("✅ File downloaded successfully message confirmed.");
    }

}