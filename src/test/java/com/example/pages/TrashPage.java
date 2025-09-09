package com.example.pages;

import com.example.utils.BaseClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.time.Duration;

public class TrashPage extends BaseClass {

    private static Logger log = LoggerHelper.getLogger(TrashPage.class);

    public TrashPage(WebDriver driver) {
        this.driver = driver;
    }

    private By restoreConfirm = By.xpath("//button[@class='btn btn-danger']");
    private By restoreIcon = By.xpath("//button[@class='btn-restore']");

    private By projectCheckbox(String project) {
        return By.xpath("(//div[text()='" + project + "']/preceding::td/input[@type='checkbox'])[1]");
    }

    private By restore(String project) {
        return By.xpath("(//tr/td/div[text()='" + project + "'])[1]");
    }

    public void clickRestore(String project) throws InterruptedException {
        //JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        log.info("Locating restore button for project '{}'.", project);
        clickElement(restoreIcon);
        log.info("Restored project '{}'.", project);
        Thread.sleep(300); // wait for modal
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(restoreConfirm));
            WebElement confirmBtn = driver.findElement(restoreConfirm);
            if (confirmBtn.isDisplayed()) {
                log.info("Restore confirmation button is displayed, attempting click.");
                wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
                confirmBtn.click();
                log.info("Project '{}' is successfully restored.", project);
            } else {
                log.warn("Restore confirmation button is present but not displayed.");
            }
        } catch (TimeoutException te) {
            log.warn("Restore confirmation button not present — maybe no dialog needed.");
        } catch (NoSuchElementException ne) {
            log.warn("Restore confirmation button not found in DOM.");
        } catch (Exception e) {
            log.error("Unexpected error while handling restore confirm button: {}", e.getMessage(), e);
        }
        waitForElementToBeVisible(By.xpath("//div[text()='Successfully restored the project']"));
        takeScreenshotAndLogToExtentReport("Restoration of a project", "info");
        waitForElementToDisappear(By.xpath("//div[text()='Successfully restored the project']"));
    }

}

