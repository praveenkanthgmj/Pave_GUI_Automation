package com.example.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.io.File;
import java.nio.file.Paths;
import java.util.HashMap;

public class DriverManager {
    private static DriverManager instance;
    private WebDriver driver;

    private DriverManager() {
    } // Private constructor to prevent direct instantiation

    public static DriverManager getInstance() {

        if (instance == null) {
            instance = new DriverManager();
        }
        return instance;
    }

    public WebDriver getDriver(String browser) {
        if (driver == null) {
            // Declare once, use for all browsers
            String downloadPath = Paths.get(System.getProperty("user.home"), "Downloads", "SeleniumFiles").toString();
            new File(downloadPath).mkdirs(); // Ensure folder exists

            switch (browser.toLowerCase()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();

                    ChromeOptions chromeOptions = new ChromeOptions();
                    HashMap<String, Object> chromePrefs = new HashMap<>();

                    chromePrefs.put("profile.default_content_settings.popups", 0);
                    chromePrefs.put("download.prompt_for_download", false);
                    chromePrefs.put("download.default_directory", downloadPath);
                    chromePrefs.put("download.directory_upgrade", true);
                    chromePrefs.put("safebrowsing.enabled", true);
                    chromePrefs.put("profile.default_content_setting_values.automatic_downloads", 1);

                    chromeOptions.setExperimentalOption("prefs", chromePrefs);
                    chromeOptions.addArguments("start-maximized");
                    chromeOptions.addArguments("--disable-features=DownloadBubble");

                    driver = new ChromeDriver(chromeOptions);
                    break;

                case "firefox":
                    WebDriverManager.firefoxdriver().setup();

                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    // Set preferences for Firefox
                    firefoxOptions.addPreference("browser.download.folderList", 2); // 0=desktop, 1=default "Downloads", 2=custom folder
                    firefoxOptions.addPreference("browser.download.dir", downloadPath);
                    firefoxOptions.addPreference("browser.download.useDownloadDir", true);
                    firefoxOptions.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/octet-stream,application/pdf,image/jpeg,text/csv"); // Add MIME types you want to auto-download

                    driver = new FirefoxDriver(firefoxOptions);
                    driver.manage().window().maximize(); // Maximizing is handled separately for Firefox
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();

                    EdgeOptions edgeOptions = new EdgeOptions();
                    HashMap<String, Object> edgePrefs = new HashMap<>();

                    edgePrefs.put("profile.default_content_settings.popups", 0);
                    edgePrefs.put("download.prompt_for_download", false);
                    edgePrefs.put("download.default_directory", downloadPath);
                    edgePrefs.put("download.directory_upgrade", true);
                    edgePrefs.put("safebrowsing.enabled", true);
                    edgePrefs.put("profile.default_content_setting_values.automatic_downloads", 1);

                    edgeOptions.setExperimentalOption("prefs", edgePrefs);
                    edgeOptions.addArguments("start-maximized");
                    edgeOptions.addArguments("--disable-features=msDownloadsHub");

                    driver = new EdgeDriver(edgeOptions);
                    break;

                case "safari":
                    driver = new SafariDriver();
                    break;

                default:
                    throw new IllegalArgumentException("Unsupported browser: " + browser);
            }
        }
        return driver;
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
