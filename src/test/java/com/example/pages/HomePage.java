package com.example.pages;
import com.example.utils.ConfigReader;
import com.example.utils.BaseClass;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.io.File;
import java.time.Duration;

public class HomePage extends BaseClass {
    private static Logger log = LoggerHelper.getLogger(HomePage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    // Locators
    private By pageTitle = By.xpath("//span[text()='syncopate TIBCO Modernization Suite']");
    private By profileIcon = By.xpath("//button[@class='nav-link']");
    private By trashIcon = By.xpath("//span[@class='trash-icon-text']");
    private By buttonClose = By.xpath("(//div/h1/following::button[@class='btn-close'])[2]");
    private By finalmigrateButton = By.className("btn1");
    private By hoverableSideBar = By.className("xsl-icon");
    private By selectFiles = By.cssSelector("input[type=file]");
    private By migrateButton = By.xpath("//span[text()='Migrate']");
    private By successMessageLocator = By.xpath("//div[contains(text(),'1 File')]");
    private By buttonReplace = By.xpath("//button[text()='Replace']");
    private By dwnldButton = By.xpath("//button[@class='cloud-download'][1]");
    private By btnZipDownload = By.xpath("//button[@class='cloud-download'][2]");
    private By closeButton = By.xpath("//button[@class='close-button btn']");
    private By btnLineageCount = By.xpath("//div[text()='Lineage Count']");
    private By btnLineCount = By.xpath("//div[text()='Line Count']");
    private By xmlButton = By.xpath("//a[text()='XML Transformer']");
    private By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private By btnUserGuide = By.xpath("//div/img[@alt='Help Icon']");
    private By lblUserGuide = By.xpath("//h1[text()='Migration Made Easy!']");
    private By Kafka_Column = By.xpath("//button[contains(text(),'Columns')]");
    private By Kafka_Column_selectall = By.xpath("(//label[contains(text(),'Select All')])[1]");
    private static By viewButton = By.xpath("//button[@class='btn-view']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(300)); // Initialize WebDriverWait
        //this.URL = driver.getCurrentUrl();
    }

    public static final String COMMON_DIRECTORY = System.getProperty("user.dir") + File.separator + "commonFolder" + File.separator;

    static {
        File file = new File(COMMON_DIRECTORY);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public void getPageTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));
        try {
            // ✅ Use ConfigReader.getBaseUrl() instead of getProperty("url")
            String appUrl = ConfigReader.getBaseUrl().replace("/login", "/");
            wait.until(ExpectedConditions.urlToBe(appUrl));
            log.info("✅ Sign-in successful: Navigated to expected URL.");
        } catch (TimeoutException e) {
            throw new RuntimeException("Sign-in failed or session timed out.");
        }

        log.info("Action: Verifying page title...");
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
        String title = driver.findElement(pageTitle).getText();
        Assert.assertEquals("syncopate TIBCO Modernization Suite", title);
        log.info("Result: ✅ Page title verified successfully.");
        waitForMillis(1500);
    }




    public void clickTrash() {
        log.info("Action: Clicking trash icon...");
        try {
            waitForElementToBeVisible(profileIcon);
            scrollElementIntoView(profileIcon);
            hoverOverElement(profileIcon);
            log.info("✅ Hovered over profile icon.");
            waitForMillis(1000);
            scrollElementIntoView(trashIcon);
            log.info("Attempting to click Trash icon...");
            clickElement(trashIcon);
            log.info("✅ Trash icon clicked successfully.");
        } catch (Exception e) {
            log.error("❌ Error: Failed to click trash icon. {}", e.getMessage());
        }
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Trash']")));
            waitForMillis(1000);
        } catch (Exception e) {
            log.warn("⚠️ Warning: Trash page not confirmed.");
        }
    }

    public void uploadProject(String project) {
        log.info("Action: Uploading project file: {}", project);
        Actions actions = new Actions(driver);
        try {
            actions.moveToElement(driver.findElement(hoverableSideBar)).perform();
            log.info("✅ Sidebar hovered.");
            wait.until(ExpectedConditions.elementToBeClickable(migrateButton)).click();
            log.info("✅ Migrate button clicked.");
            WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(selectFiles));
            fileInput.sendKeys(COMMON_DIRECTORY + project);
            log.info("✅ File selected for upload.");
            boolean isReplaceVisible = driver.findElements(buttonReplace).size() > 0;
            if (isReplaceVisible) {
                wait.until(ExpectedConditions.elementToBeClickable(buttonReplace)).click();
                log.info("Action: Replacing existing file...");
                wait.until(ExpectedConditions.elementToBeClickable(finalmigrateButton)).click();
                wait.until(ExpectedConditions.presenceOfElementLocated(successMessageLocator));
                takeScreenshotAndLogToExtentReport("Uploading project to suite", "pass");
                wait.until(ExpectedConditions.invisibilityOfElementLocated(successMessageLocator));
                wait.until(ExpectedConditions.presenceOfElementLocated(buttonClose)).click();
                log.info("✅ File replaced successfully.");
            } else {
                driver.findElement(finalmigrateButton).click();
                wait.until(ExpectedConditions.presenceOfElementLocated(successMessageLocator));
                takeScreenshotAndLogToExtentReport("Uploading project to suite", "pass");
                wait.until(ExpectedConditions.invisibilityOfElementLocated(successMessageLocator));
                wait.until(ExpectedConditions.presenceOfElementLocated(buttonClose)).click();
                log.info("✅ File uploaded successfully.");
            }
            By statusLocator = By.xpath("(//tr[1])[2]/td/div[text()='Success']");
            Duration maxWaitTime = Duration.ofMinutes(10);
            Duration pollingInterval = Duration.ofSeconds(15);
            long startTime = System.currentTimeMillis();
            boolean statusFound = false;
            log.info("⏳ Checking every 15 seconds for status 'Success' (max 10 minutes)...");
            while (Duration.ofMillis(System.currentTimeMillis() - startTime).compareTo(maxWaitTime) < 0) {
                try {
                    WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    if (shortWait.until(ExpectedConditions.textToBePresentInElementLocated(statusLocator, "Success"))) {
                        log.info("✅ Status is now 'Success'");
                        takeScreenshotAndLogToExtentReport("✅ Verification of successful execution", "pass");
                        statusFound = true;
                        break;
                    }
                } catch (TimeoutException ignored) {
                }
                log.info("🔄 Status not 'Success' yet. Refreshing page and waiting 15 seconds...");
                driver.navigate().refresh();
                try {
                    Thread.sleep(pollingInterval.toMillis());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            if (!statusFound) {
                log.error("❌ Status did not become 'Success' within 10 minutes.");
                takeScreenshotAndLogToExtentReport("❌ Status did not become 'Success' in 10 minutes", "fail");
            }
        } catch (Exception e) {
            log.error("❌ Unexpected error during file upload: {}", e.getMessage(), e);
            takeScreenshotAndLogToExtentReport("❌ Exception during file upload: " + e.getMessage(), "fail");
        }
    }

    public void clickSchemaContent(String SchemaContent) {
        try {
            log.info("Action: Verifying visibility of SchemaContent button: {}", SchemaContent);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='tab-buttons']/child::button[text()='" + SchemaContent + "']")));
            log.info("Action: Clicking the SchemaContent button: {}", SchemaContent);
            driver.findElement(By.xpath("//div[@class='tab-buttons']/child::button[text()='" + SchemaContent + "']")).click();
            log.info("✅ Successfully clicked the SchemaContent button: {}", SchemaContent);
        } catch (Exception e) {
            log.error("Error: Failed to click SchemaContent button: {}. Exception: {}", SchemaContent, e.getMessage());
        }
    }

    public void clickAcceleratorTab(String projectName) throws InterruptedException {
        log.info("🔍 Result: Project '{}' found.", projectName);
        try {
            By successIconLocator = By.xpath("(//div[text()='\" + projectName + \".zip\" + \"']/following::span[1]//img)[1]");
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName);
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            Thread.sleep(1500);
            takeScreenshotAndLogToExtentReport("Verification of Kafka Config Generator output", "info");
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName);
            Thread.sleep(1500);
        }
        By schemaTableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
        log.info("⏳ Waiting for Schema Content table to load...");
        wait.until(ExpectedConditions.presenceOfElementLocated(schemaTableLocator));
        Thread.sleep(1500);
        By kafkaCheckboxLocator = By.xpath("//tr/td/div[text()='Success']/preceding::td/input[@type='checkbox']");
        log.info("👉 Selecting Kafka file checkbox...");
        wait.until(ExpectedConditions.elementToBeClickable(kafkaCheckboxLocator));
        driver.findElement(kafkaCheckboxLocator).click();
        log.info("✅ Kafka file checkbox selected.");
        Thread.sleep(1500);
        log.info("👉 Clicking View button...");
        clickElement(viewButton);
        Thread.sleep(1500);
        log.info("👉 Viewing Schema Content: 'CFK Kafka Topics Resource'");
        clickSchemaContent("CFK Kafka Topics Resource");
        takeScreenshotAndLogToExtentReport("Verification of CFK Kafka Topics Resource", "pass");
        Thread.sleep(1500);
        log.info("👉 Viewing Schema Content: 'Shell Script'");
        clickSchemaContent("Shell Script");
        Thread.sleep(1500);
        log.info("👉 Viewing Schema Content: 'Flink Jobs'");
        clickSchemaContent("Flink Jobs");
        Thread.sleep(1500);
        By closeButtonLocator = By.xpath("//button[@class='close-button btn']");
        log.info("👉 Closing Schema Content modal...");
        wait.until(ExpectedConditions.elementToBeClickable(closeButtonLocator)).click();
        Thread.sleep(1500);
        log.info("✅ Download button is clickable.");
        log.info("👉 Clicking Download button...");
        clickElement(dwnldButton);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            takeScreenshotAndLogToExtentReport("Downloading Kafka config generator's output", "pass");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport(" Download was not successful: Success message not displayed.", "fail");
        }
    }

    public void selectKafkatab(String projectName) throws InterruptedException {
        log.info("🔍 Result: Project '{}' found.", projectName);
        try {
            By successIconLocator = By.xpath("(//div[text()='" + projectName + "']/following::td[2]/div/span[1]/img[@class='status-icon'][1])[1]");
            log.info("⏳ Waiting for Success Icon to be clickable...");
            wait.until(ExpectedConditions.elementToBeClickable(successIconLocator));
            log.info("👉 Clicking Success Icon for '{}'...", projectName);
            driver.findElement(successIconLocator).click();
            log.info("✅ Success Icon Clicked.");
            Thread.sleep(1500);
            takeScreenshotAndLogToExtentReport("Verification of Kafka Config Generator output", "pass");
        } catch (NoSuchElementException e) {
            log.warn("⚠️ Status for the project '{}' is FAILED or NOT APPLICABLE.", projectName);
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        By schemaTableLocator = By.xpath("//table[@class='table table-hover table-borderless custom-table']");
        log.info("⏳ Waiting for Schema Content table to load...");
        wait.until(ExpectedConditions.presenceOfElementLocated(schemaTableLocator));
        Thread.sleep(1500);
    }

    public void Kafka_validate_queandTopic() throws InterruptedException {
        driver.findElement(Kafka_Column).click();
        driver.findElement(Kafka_Column_selectall).click();
        By kafkaCheckboxLocator = By.xpath("//tr/td/div[text()='Success']/preceding::td/input[@type='checkbox']");
        log.info("👉 Selecting Kafka file checkbox...");
        wait.until(ExpectedConditions.elementToBeClickable(kafkaCheckboxLocator));
        driver.findElement(kafkaCheckboxLocator).click();
        log.info("✅ Kafka file checkbox selected.");
        Thread.sleep(1500);
        By No_ofTopic = By.xpath("//*[@class='table-group-divider']/tr/td[8]/div");
        String No_ofTopic_CountInstring = driver.findElement(No_ofTopic).getText();
        By No_ofQueue = By.xpath("//*[@class='table-group-divider']/tr/td[9]/div");
        String No_ofQueue_CountInstring = driver.findElement(No_ofQueue).getText();
        int Exp_totalQueuesTopics = Integer.parseInt(No_ofTopic_CountInstring) + Integer.parseInt(No_ofQueue_CountInstring);
        log.info("👉 Expected Total Queues & Topics :" + Exp_totalQueuesTopics);
        By Act_TotalQueAndTopicValue = By.xpath("//*[@class='table-group-divider']/tr/td[10]/div");
        String Act_TotalQueAndTopicValuestring = driver.findElement(Act_TotalQueAndTopicValue).getText();
        int Act_totalQueuesTopics = Integer.parseInt(Act_TotalQueAndTopicValuestring);
        log.info("👉 Actual Total Queues & Topics :" + Exp_totalQueuesTopics);
        try {
            Assert.assertEquals(Act_totalQueuesTopics, Exp_totalQueuesTopics);
            log.info("✅ Actual and Expected value equal");
        } catch (Exception e) {
            log.error("Exception occurred" + e);
        }
    }

    public void Kafka_viewButton() throws InterruptedException {
        log.info("👉 Clicking View button...");
        clickElement(viewButton);
        Thread.sleep(1500);
    }

    public void clickAccelerator(String acc) {
        try {
            WebElement successIcon = findElement(By.xpath("//a[text()='" + acc + "']"));
            wait.until(ExpectedConditions.elementToBeClickable(successIcon));
            successIcon.click();
            log.info("✅ Icon clicked for '{}'.", acc);
        } catch (NoSuchElementException e) {
            log.warn("❌ Accelerator for the project '{}' is FAILED or NOT APPLICABLE.", acc);
        }
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table[@class='table table-hover table-borderless custom-table']")));
    }

    public void clickAvroSchemaFile() throws InterruptedException {
        takeScreenshotAndLogToExtentReport("Verification of Avro schema content", "pass");
        By checkboxLocator = By.xpath("//td/div[text()='CustomerExceptionRequest.xsd']");
        wait.until(ExpectedConditions.elementToBeClickable(checkboxLocator)).click();
        log.info("✅ Checkbox clicked.");
        clickElement(viewButton);
        log.info("🖱️ Clicked on view button");
        Thread.sleep(1500);
        clickSchemaTabSafe("XSD Content");
        clickSchemaTabSafe("Avro Schema");
        clickSchemaTabSafe("Lineage");
        clickSchemaTabSafe("Usage");
        takeScreenshotAndLogToExtentReport("Verification of Schema Avro Content", "pass");
        clickElement(closeButton);
        log.info("🖱️ Clicked on close button");
        Thread.sleep(2000);
        log.info("👉 Clicking Download button...");
        clickElement(dwnldButton);
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
            takeScreenshotAndLogToExtentReport("Downloading Schema Avro Content", "pass");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Downloading Schema Avro Content", "fail");
        }
    }

    public void clickSchemaTabSafe(String tabName) {
        try {
            log.info("Action: Trying to click '{}' tab...", tabName);
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement tabElement = shortWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(@class,'tab')]//button[normalize-space(text())='" + tabName + "']")
            ));
            tabElement.click();
            log.info("✅ Clicked '{}' tab successfully.", tabName);
            Thread.sleep(500);
        } catch (TimeoutException e) {
            log.warn("⚠️ '{}' tab not found, skipping...", tabName);
        } catch (Exception e) {
            log.warn("⚠️ Unexpected error while clicking '{}': {}", tabName, e.getMessage());
        }
    }

    public void clickXsltfile() {
        takeScreenshotAndLogToExtentReport("Verification of XSLT Content", "info");
        log.info("Double-clicking Line Count button...");
        doubleClickElement(btnLineCount);
        waitForMillis(1000);
        log.info("Locating XSLT file checkbox...");
        WebElement checkbox = driver.findElement(By.xpath("//tr[1]/td/input[@type='checkbox']"));
        wait.until(ExpectedConditions.elementToBeClickable(checkbox));
        checkbox.click();
        waitForMillis(2000);
        log.info("👉 Clicking Download button...");
        clickElement(dwnldButton);
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            takeScreenshotAndLogToExtentReport("Downloading XSLT Content", "info");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
        }
        log.info("Clicking XSLT file checkbox...");
        wait.until(ExpectedConditions.elementToBeClickable(checkbox));
        checkbox.click();
        waitForMillis(1000);
        log.info("Clicking 'Show Difference' button...");
        WebElement showDiff = driver.findElement(By.xpath("//button[@class='btn-show-difference']"));
        wait.until(ExpectedConditions.elementToBeClickable(showDiff));
        showDiff.click();
        waitForMillis(1500);
        log.info("Taking screenshot: XSLT Show Difference...");
        takeScreenshotAndLogToExtentReport("Original and converted XSLTs comparison", "info");
        waitForMillis(1000);
        log.info("Clicking XML Transformer button...");
        clickElement(xmlButton);
        waitForMillis(1000);
        log.info("Taking screenshot: XML Transformer...");
        takeScreenshotAndLogToExtentReport("XML Transformation ", "info");
        waitForMillis(1000);
        log.info("Clicking back arrow...");
        WebElement backButton = driver.findElement(By.xpath("//i[@class='fa fa-arrow-left fa-3x']"));
        wait.until(ExpectedConditions.elementToBeClickable(backButton));
        backButton.click();
        waitForMillis(1000);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table[@class='table table-hover table-borderless custom-table']")));
        log.info("Returned to main table view.");
    }

    public void clickConnectorConfig() {
        takeScreenshotAndLogToExtentReport("Verification of Connector Config Generator output", "info");
        try {
            log.info("Locating and clicking the 'Success' row checkbox...");
            WebElement connectorCheckBox = driver.findElement(By.xpath("//td/div[text()='Success']/preceding::td/input[@type='checkbox']"));
            connectorCheckBox.click();
            waitForMillis(1000);
            log.info("Clicking the View button...");
            clickElement(viewButton);
            waitForMillis(1000);
            clickSchemaContentSafe("Connection Configurations");
            clickSchemaContentSafe("Confluent Connectors");
            clickSchemaContentSafe("CFK Kafka Topics Resource");
            clickSchemaContentSafe("Shell Script");
            log.info("Taking screenshot of config files view...");
            takeScreenshotAndLogToExtentReport("Connector YAML file verification", "info");
            waitForMillis(1000);
            log.info("Clicking Close button...");
            clickElement(closeButton);
            waitForMillis(1000);
            log.info("Scrolling to Download button...");
            scrollElementIntoView(dwnldButton);
            waitForMillis(1000);
            log.info("Clicking Download button...");
            safeClick(dwnldButton);
            waitForMillis(1000);
            log.info("👉 Clicking Download button...");
            clickElement(dwnldButton);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
            try {
                WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
                log.info("✅ Download success message appeared: {}", successMsgElement.getText());
                takeScreenshotAndLogToExtentReport("Downloading connector config generator content", "pass");
                wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
                log.info("✅ Download success message disappeared.");
            } catch (TimeoutException e) {
                log.error("❌ Download was not successful: Success message not displayed.");
                takeScreenshotAndLogToExtentReport("Downloading connector config generator content", "fail");
            }
            waitForMillis(1000);
            log.info("✅ Connector config demo completed successfully.");
        } catch (Exception e) {
            log.error("❌ Error during connector config interaction: {}", e.getMessage());
        }
    }

    public void clickAPI() {
        takeScreenshotAndLogToExtentReport("Verification of API code generation page", "info");
        WebElement checkbox = driver.findElement(By.xpath("//td/div[text()='Success']/preceding::td/input[@type='checkbox']"));
        checkbox.click();
        log.info("👉 Clicking Download button...");
        clickElement(dwnldButton);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            WebElement successMsgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message appeared: {}", successMsgElement.getText());
            wait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success message disappeared.");
            takeScreenshotAndLogToExtentReport("Downloading API code generation output", "pass");
        } catch (TimeoutException e) {
            log.error("❌ Download was not successful: Success message not displayed.");
            takeScreenshotAndLogToExtentReport("Downloading API code generation output", "fail");
        }
    }

    // public void backToHome() {
    //     waitForElementToBeClickable(pageTitle);
    //     clickElement(pageTitle);
    // }

    public void backToHome() {
        waitForElementToBeVisible(pageTitle);
        waitForElementToBeClickable(pageTitle);
        clickElement(pageTitle);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    private void clickSchemaContentSafe(String label) {
        try {
            log.info("Action: Clicking '{}'", label);
            clickSchemaContent(label);
            waitForMillis(1000);
        } catch (Exception e) {
            log.warn("⚠️ Could not click '{}'. Skipping...", label);
        }
    }

    public void clickUserGuideIcon() {
        clickElement(btnUserGuide);
        String originalWindow = driver.getWindowHandle();
// Wait until a new window opens
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver -> driver.getWindowHandles().size() > 1);
// Switch to the new window
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
// Validate the URL directly
        String expectedUrl = "https://docs.transformation.psyncopate.io/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        waitForMillis(2000);
    }

    public boolean isDisplayed() {
        return isDisplayed(lblUserGuide);
    }

    public void displayPopup() {
        try {
            // Verify we are still on the expected page before showing popup
            String expectedUrl = "https://docs.transformation.psyncopate.io/";
            if (!driver.getCurrentUrl().equals(expectedUrl)) {
                System.out.println("Popup skipped: User already navigated away.");
                return;
            }
    
            // Wait for <body> to exist
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
    
            // Inject popup
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                    "if (document && document.body) {" +
                            "let popup = document.createElement('div');" +
                            "popup.innerHTML = '✔️ Successfully Completed the TIBCO Modernization Suite Validation';" +
                            "popup.style.position = 'fixed';" +
                            "popup.style.top = '20px';" +
                            "popup.style.left = '50%';" +
                            "popup.style.transform = 'translateX(-50%)';" +
                            "popup.style.backgroundColor = '#d4edda';" +
                            "popup.style.color = '#155724';" +
                            "popup.style.padding = '15px 25px';" +
                            "popup.style.borderRadius = '8px';" +
                            "popup.style.fontSize = '16px';" +
                            "popup.style.boxShadow = '0 2px 6px rgba(0,0,0,0.2)';" +
                            "popup.style.zIndex = '9999';" +
                            "document.body.appendChild(popup);" +
                            "setTimeout(() => popup.remove(), 15000);" +
                    "}"
            );
        } catch (Exception e) {
            System.err.println("Could not display JavaScript popup. Error: " + e.getMessage());
        }
    }
}