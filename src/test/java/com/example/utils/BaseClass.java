package com.example.utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.example.stepdefinitions.Hooks;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;

public class BaseClass {
    public WebDriver driver;
    protected WebDriverWait wait;
    private DriverManager driverManager;
    private Properties configProperties;
    private Actions actions;
    private static BaseClass instance;
    public static String URL;
    public static String environment;
    private Logger log ;
    // Constructor to initialize DriverManager, WebDriverWait, and load config properties
    public BaseClass() {
         log = LoggerHelper.getLogger(BaseClass.class);
        environment=System.getenv().getOrDefault("TESTRUNNER_ENV","PROD");
        driverManager = DriverManager.getInstance();
        loadConfigProperties();// Use singleton instance
        initializeDriver(); // Initialize WebDriverWait
        this.actions = new Actions(driver);
    }

    public WebElement waitForElementToBeVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static BaseClass getInstance() {
        if (instance == null) {
            instance = new BaseClass();
        }
        return instance;
    }

    // Wait for element to be clickable
    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Method to load configuration from the config.properties file
    private void loadConfigProperties() {
        configProperties = new Properties();
        try (InputStream input = new FileInputStream("src/main/resources/config.properties")) {
            configProperties.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private String getBrowserFromConfig() {
        return configProperties.getProperty("browser", "edge"); // Default to "chrome" if not found
    }

    // Method to initialize WebDriver using DriverManager
    public void initializeDriver() {

        String browser = getBrowserFromConfig(); // Get browser from properties
        driver = driverManager.getDriver(browser); // Initialize WebDriver with selected browser
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();// Explicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    // Method to navigate to a URL
    public void navigateTo(String url) throws InterruptedException {
        driver.get(url);
    }

    public String getConfigProperty(String key) {
        return configProperties.getProperty(key, ""); // Default to empty string if key not found
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    // Method to click an element with explicit wait
    public void clickElement(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        element.click();
    }

    public void clickElementWithRetry(By locator) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement element = driver.findElement(locator);
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", element);
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale Element, retrying... Attempt: " + (attempts + 1));
            }
            attempts++;
        }
    }


    // Method to send keys to an element with explicit wait
    public void sendKeys(By locator, String text) {
        WebElement element = waitForElementToBeVisible(locator);
        element.sendKeys(text);
    }


    // Select a dropdown option by value
    public void selectDropdownByValue(By locator, String value) {
        WebElement dropdownElement = waitForElementToBeVisible(locator);
        Select select = new Select(dropdownElement);
        select.selectByValue(value);
    }

    // Select a dropdown option by index
    public void selectDropdownByIndex(By locator, int index) {
        WebElement dropdownElement = waitForElementToBeVisible(locator);
        Select select = new Select(dropdownElement);
        select.selectByIndex(index);
    }

    public void takeScreenshotAndLogToExtentReport(String screenshotName,String status) {
        try {
            String reportFolder = "Reports/";
            String screenshotDir = reportFolder + "screenshots/";
            new File(screenshotDir).mkdirs();

            // Sanitize and timestamp
            String safeMessage = screenshotName.replaceAll("[^a-zA-Z0-9\\-_]", "_");
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date());
            String screenshotFileName = safeMessage + "_" + timestamp + ".png";
            String screenshotPath = screenshotDir + screenshotFileName;

            // Capture and save screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(screenshotPath);
            FileUtils.copyFile(src, dest);

            // Use relative path in Extent Report
            String relPath = "screenshots/" + screenshotFileName;
            if(status.toLowerCase().contains("pass")){
                // Log to Extent Report
                Hooks.scenarioTest.pass(screenshotName,
                        MediaEntityBuilder.createScreenCaptureFromPath(relPath).build());
            } else if (status.toLowerCase().contains("fail")) {
                // Log to Extent Report
                Hooks.scenarioTest.fail(screenshotName,
                        MediaEntityBuilder.createScreenCaptureFromPath(relPath).build());
            }
            else {
                // Log to Extent Report
                Hooks.scenarioTest.info(screenshotName,
                        MediaEntityBuilder.createScreenCaptureFromPath(relPath).build());
            }


        } catch (Exception e) {
            System.out.println("❌ Error capturing screenshot: " + e.getMessage());
        }
    }


    // Method to quit the driver
    public void quitDriver() {
        driverManager.quitDriver();
    }

    // Method to select a dropdown option by visible text
    public void selectDropdownByVisibleText(By locator, String visibleText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement dropdownElement = wait.until(ExpectedConditions.visibilityOf(driver.findElement(locator)));
        Select select = new Select(dropdownElement);
        select.selectByVisibleText(visibleText);
    }

    // Method to check if an element is displayed on the page
    public boolean isDisplayed(By locator) {
        WebElement element = findElement(locator);
        return element.isDisplayed();
    }

    // Method to get the text of an element
    public String getText(By locator) {
        WebElement element = findElement(locator);
        return element.getText();
    }

    // Method to scroll to an element
    public void scrollToElement(By locator) {
        WebElement element = findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Additional wait methods (optional)
    public void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitForAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
    }

    public void scrollElementIntoView(By locator) {
        WebElement element = findElement(locator);
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            System.out.println("Element scrolled into view: " + element);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error scrolling the element into view: " + element);
        }
    }

    public void hoverOverElement(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            // Scroll into view first (sometimes needed)
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            waitForMillis(500);

            // Perform hover
            Actions actions = new Actions(driver);
            actions.moveToElement(element).pause(Duration.ofSeconds(1)).perform(); // Add pause to trigger hover events

            System.out.println("✅ Hovered over element: " + locator.toString());
        } catch (Exception e) {
            System.out.println("❌ Failed to hover over element: " + locator.toString());
            e.printStackTrace();
        }

    }

    public void waitForMillis(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Double-click an element
    public void doubleClickElement(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        actions.doubleClick(element).perform();
    }

    // Right-click (context-click) on an element
    public void rightClickElement(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        actions.contextClick(element).perform();
    }

    // Drag and drop an element from source to target
    public void dragAndDrop(By sourceLocator, By targetLocator) {
        WebElement sourceElement = waitForElementToBeVisible(sourceLocator);
        WebElement targetElement = waitForElementToBeVisible(targetLocator);
        actions.dragAndDrop(sourceElement, targetElement).perform();
    }

    // Drag and drop an element by offset
    public void dragAndDropByOffset(By locator, int xOffset, int yOffset) {
        WebElement element = waitForElementToBeVisible(locator);
        actions.dragAndDropBy(element, xOffset, yOffset).perform();
    }

    // Click and hold an element
    public void clickAndHoldElement(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        actions.clickAndHold(element).perform();
    }

    // Release an element after click and hold
    public void releaseElement(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        actions.release(element).perform();
    }

    // Send keyboard keys to an element
    public void sendKeysWithActions(By locator, Keys key) {
        WebElement element = waitForElementToBeVisible(locator);
        actions.sendKeys(element, key).perform();
    }

    // Press a key on the keyboard (without element focus)
    public void pressKey(Keys key) {
        actions.sendKeys(key).perform();
    }

    public List<String> getElementsText(By locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
            return elements.stream()
                    .map(element -> element.getText().trim())
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Unable to get text from elements: " + e.getMessage());
            return List.of();
        }
    }

    public void safeClick(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        int attempts = 0;

        while (attempts < 3) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

                // Scroll into view
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

                element.click();
                return;
            } catch (ElementClickInterceptedException e) {
                System.out.println("Click intercepted. Retrying... attempt " + (attempts + 1));
                attempts++;
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            } catch (Exception e) {
                System.out.println("Other exception: " + e.getMessage());
                attempts++;
            }
        }

        // Last resort: JS click
        try {
            WebElement element = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            System.out.println("Clicked using JS as fallback.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click element: " + locator.toString(), e);
        }
    }


}
