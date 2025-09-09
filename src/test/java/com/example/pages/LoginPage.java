package com.example.pages;

import com.example.context.TestContext;
import com.example.utils.BaseClass;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testUtilities.LoggerHelper;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class LoginPage extends BaseClass {

    private final WebDriverWait wait;
    private final Logger log = LoggerHelper.getLogger(LoginPage.class);
    private final TestContext testContext;

    private final By deleteSuccess = By.xpath("//div[text()='Successfully deleted the project']");
    private final By downloadSuccess = By.xpath("//div[text()='File downloaded successfully.']");
    private final By deleteConfirm = By.xpath("//button[text()='Delete']");
    private final By deleteButton = By.xpath("//button[@class='btn-delete']");
    private final By downloadButton = By.xpath("//button[@class='cloud-download']");

    private final By lblLogin = By.xpath("//button[@class='login-btn microsoft-btn']");

    // Columns
    private final By Tab_Column = By.xpath("//button[contains(text(),'Columns')]");
    private final By Tab_Column_selectall = By.xpath("(//label[contains(text(),'Select All')])[1]/input");
    private final By projectsHeader = By.xpath("//div[contains(text(),'Project ID')]");
    private final By loader = By.cssSelector(".loading-spinner");

    // Search
    private final By search = By.xpath("//form[@class='search-form']/child::input[2]");
    private final By searchBar = By.id("searchBar");
    private final By searchBtn = By.xpath("//input[@type='submit' and @value='Search']");
    private final By searchInput = By.id("searchBar");
    private final By resultRow = By.xpath("//table//tr[1]");

    private By projectCheckbox(String project) {
        String xpathTemplate = "//div[contains(text(), '%s')]/ancestor::tr//input[@type='checkbox']";
        return By.xpath(String.format(xpathTemplate, project));
    }

    private By projectRow(String projectId) {
        String xpathTemplate = "//div[text()='%s']";
        return By.xpath(String.format(xpathTemplate, projectId));
    }

    public LoginPage(WebDriver driver, TestContext testContext) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(500));
        this.testContext = testContext;
    }

    /** Display popup message */
    public void displayPopup() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            js.executeScript(
                    "if (document && document.body) {" +
                            "let popup = document.createElement('div');" +
                            "popup.innerText = '⚠️ Please complete the sign-in process within a minute';" +
                            "popup.style.position = 'fixed';" +
                            "popup.style.top = '20px';" +
                            "popup.style.left = '50%';" +
                            "popup.style.transform = 'translateX(-50%)';" +
                            "popup.style.backgroundColor = '#ffc107';" +
                            "popup.style.color = '#000';" +
                            "popup.style.padding = '15px 25px';" +
                            "popup.style.borderRadius = '8px';" +
                            "popup.style.fontSize = '16px';" +
                            "popup.style.boxShadow = '0 2px 6px rgba(0,0,0,0.2)';" +
                            "popup.style.zIndex = '9999';" +
                            "document.body.appendChild(popup);" +
                            "setTimeout(() => popup.remove(), 5000);" +
                            "}"
            );
        } catch (Exception e) {
            log.error("Could not display popup on LoginPage. Error: {}", e.getMessage());
        }
    }

    /** Search Project */
    public void searchProject(String projectName) {
        boolean columnsVisible = false;
        int maxAttempts = 2;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            log.info("Attempt {}/{}: Revealing all columns...", attempt, maxAttempts);

            wait.until(ExpectedConditions.elementToBeClickable(Tab_Column)).click();
            WebElement selectAllCheckbox = wait.until(ExpectedConditions.elementToBeClickable(Tab_Column_selectall));

            if (!selectAllCheckbox.isSelected()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectAllCheckbox);
            }

            wait.until(ExpectedConditions.elementToBeClickable(Tab_Column)).click();

            try {
                By projectIdHeader = By.xpath("//th[normalize-space()='Project ID']");
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(d -> d.findElement(projectIdHeader).isDisplayed());
                columnsVisible = true;
                break;
            } catch (Exception e) {
                log.warn("Verification failed on attempt {}. Retrying...", attempt);
            }
        }

        if (!columnsVisible) {
            throw new AssertionError("Failed to reveal all columns after " + maxAttempts + " attempts.");
        }

        WebElement searchBarElement = wait.until(ExpectedConditions.elementToBeClickable(searchBar));
        searchBarElement.clear();
        searchBarElement.sendKeys(projectName + ".zip");

        wait.until(ExpectedConditions.elementToBeClickable(search)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));
    }

    /** Delete project and extract ID */
    public String deleteProjectAndExtractId(String project) {
        log.info("▶️ Starting delete/extract process for project: {}", project);
        String extractedPrjId;

        try {
            // Search Project
            WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(searchBar));
            searchInput.clear();
            searchInput.sendKeys(project);
            wait.until(ExpectedConditions.elementToBeClickable(search)).click();

            // Reveal Columns
            wait.until(ExpectedConditions.elementToBeClickable(Tab_Column)).click();
            WebElement selectAllCheckbox = wait.until(ExpectedConditions.elementToBeClickable(Tab_Column_selectall));
            if (!selectAllCheckbox.isSelected()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectAllCheckbox);
            }
            wait.until(ExpectedConditions.elementToBeClickable(Tab_Column)).click();

            // Extract Project ID
            By prjIdLocator = By.xpath("//div[text()='" + project + ".zip']/ancestor::tr//div[starts-with(text(), 'prj')]");
            WebElement prjIdElement = wait.until(ExpectedConditions.visibilityOfElementLocated(prjIdLocator));
            extractedPrjId = prjIdElement.getText();
            testContext.extractedPrjId = extractedPrjId;

            // Select and Delete
            WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(projectCheckbox(project)));
            checkbox.click();

            wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
            wait.until(ExpectedConditions.elementToBeClickable(deleteConfirm)).click();

            wait.until(ExpectedConditions.presenceOfElementLocated(deleteSuccess));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(deleteSuccess));

        } catch (Exception e) {
            throw new RuntimeException("Failed to delete/extract project: " + project, e);
        }

        return extractedPrjId;
    }

    /** Restore Project */
    public void searchAndSelectProjectInRestore(String projectId) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(Tab_Column)).click();
            wait.until(ExpectedConditions.elementToBeClickable(Tab_Column_selectall)).click();
            wait.until(ExpectedConditions.elementToBeClickable(Tab_Column)).click();

            WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(searchBar));
            searchInput.clear();
            searchInput.sendKeys(projectId);
            wait.until(ExpectedConditions.elementToBeClickable(search)).click();

            scrollElementIntoView(projectRow(projectId));
            wait.until(ExpectedConditions.elementToBeClickable(projectRow(projectId))).click();

        } catch (Exception e) {
            throw new RuntimeException("Failed to restore project: " + projectId, e);
        }
    }

    /** Download Project */
    public void downloadProject(String project) {
        try {
            WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(projectCheckbox(project)));
            checkbox.click();

            scrollElementIntoView(downloadButton);
            clickElement(downloadButton);

            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement successMsg = shortWait.until(ExpectedConditions.visibilityOfElementLocated(downloadSuccess));
            log.info("✅ Download success: {}", successMsg.getText());
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(downloadSuccess));

        } catch (Exception e) {
            throw new RuntimeException("Failed to download project: " + project, e);
        }
    }

    /** Extract Project ID */
    public String extractProjectId(String projectName) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(projectsHeader));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));

            WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
            searchBox.clear();
            searchBox.sendKeys(projectName + Keys.ENTER);

            List<WebElement> rows = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//table//tr"))
            );
            if (rows.size() <= 1) throw new RuntimeException("No rows found for: " + projectName);

            List<WebElement> headers = rows.get(0).findElements(By.tagName("th"));
            int projectIdColIndex = -1;
            for (int i = 0; i < headers.size(); i++) {
                if (headers.get(i).getText().trim().equalsIgnoreCase("Project ID")) {
                    projectIdColIndex = i + 1;
                    break;
                }
            }
            if (projectIdColIndex == -1) throw new RuntimeException("'Project ID' column not found");

            WebElement matchingRow = rows.stream()
                    .skip(1)
                    .filter(r -> r.getText().contains(projectName))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("No row found for: " + projectName));

            String projectId = matchingRow.findElement(By.xpath("./td[" + projectIdColIndex + "]")).getText().trim();
            log.info("✅ Extracted Project ID: {}", projectId);
            return projectId;

        } catch (Exception e) {
            try {
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileUtils.copyFile(src, new File("target/screenshots/search_failure.png"));
            } catch (IOException ignored) {}
            throw new RuntimeException("Failed to extract Project ID for " + projectName, e);
        }
    }
}
