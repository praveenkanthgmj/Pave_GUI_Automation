
package com.example.stepdefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.Logger;
import testUtilities.LoggerHelper;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Hooks {
    public static ExtentReports extentReports;
    public static ExtentTest scenarioTest;
    private static ExtentSparkReporter spark;
    private static boolean isReportInitialized = false;


    private Logger log = LoggerHelper.getLogger(Hooks.class);

    static {
        // This runs once when the Hooks class is loaded
        String runId = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        System.setProperty("RUN_ID", runId);
        System.out.println("📁 Log file will be: logs/automation-" + runId + ".log");
    }

    @Before
    public void setUp(Scenario scenario) {
        if (!isReportInitialized) {
            log.info("========================================================================");
            log.info("███████╗████████╗ █████╗ ██████╗ ████████╗");
            log.info("██╔════╝╚══██╔══╝██╔══██╗██╔══██╗╚══██╔══╝");
            log.info("███████╗   ██║   ███████║██████╔╝   ██║   ");
            log.info("╚════██║   ██║   ██╔══██║██╔══██╗   ██║   ");
            log.info("███████║   ██║   ██║  ██║██║  ██║   ██║   ");
            log.info("╚══════╝   ╚═╝   ╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝   ");
            log.info("========================================================================");


            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            spark = new ExtentSparkReporter("Reports/PAVE_Report_" + timeStamp + ".html");
            extentReports = new ExtentReports();
            extentReports.attachReporter(spark);
            isReportInitialized = true;
            System.out.println("ExtentReports initialized once.");
        }

        scenarioTest = extentReports.createTest(scenario.getName());
        System.out.println("ExtentTest initialized for scenario: " + scenario.getName());
    }
}

