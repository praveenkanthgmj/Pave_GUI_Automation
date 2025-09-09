package com.example.runner;

import com.example.stepdefinitions.Hooks;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.apache.logging.log4j.Logger;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import testUtilities.LoggerHelper;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.example.stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json"
        },
        monochrome = true, // Makes console output readable
        dryRun = false, // true = checks if step definitions are missing

        tags = "@Validate" //mention the test tag name
)
public class RunCucumberTest {
    static Logger log = LoggerHelper.getLogger(RunCucumberTest.class);

    @BeforeClass
    public static void beforeAll() {
        //archiveAndClearLogFile();
        // Prevent system from sleeping by simulating small mouse movements
        new Thread(() -> {
            try {
                Robot robot = new Robot();
                while (true) {
                    robot.mouseMove(1, 1);  // move slightly
                    robot.mouseMove(0, 0);  // return
                    Thread.sleep(300000);   // every 5 minutes
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        log.info("🟢 System keep-awake thread started.");
    }

    @AfterClass
    public static void afterAll() {

        Hooks.extentReports.flush();
        //System.out.println("ExtentReports flushed.");
        String logFilePath = "logs/automation.log"; // IMPORTANT: Change this to your actual log file path
        generateErrorSummaryFromFile(logFilePath);
        log.info("========================================================================");
        log.info("███████╗███╗   ██╗██████╗ ");
        log.info("██╔════╝████╗  ██║██╔══██╗");
        log.info("█████╗  ██╔██╗ ██║██║  ██║");
        log.info("██╔══╝  ██║╚██╗██║██║  ██║");
        log.info("███████╗██║ ╚████║██████╔╝");
        log.info("╚══════╝╚═╝  ╚═══╝╚═════╝ ");
        log.info("========================================================================");
        archiveAndClearLogFile();
    }

    private static void generateErrorSummaryFromFile(String logFilePath) {
        List<String> foundErrors = new ArrayList<>();
        try {
            // Read all lines from the specified log file
            List<String> allLines = Files.readAllLines(Paths.get(logFilePath));

            for (String line : allLines) {
                // Find lines that contain the error marker
                if (line.contains("] ERROR ")) {
                    // Split the line at the hyphen to separate metadata from the message
                    String[] parts = line.split(" - ", 2);
                    if (parts.length == 2) {
                        String header = parts[0]; // The part with timestamp, level, etc.
                        String message = parts[1]; // The actual error message

                        // Extract the class name (it's the word right after "ERROR")
                        String[] headerParts = header.split("\\s+");
                        // A safety check to prevent an ArrayOutOfBoundsException on malformed lines
                        if (headerParts.length > 4) {
                            String className = headerParts[4];
                            // Build the formatted error string
                            foundErrors.add(String.format("[%s] %s", className, message));
                        }
                    }
                }
            }
        } catch (IOException e) {
            log.error("Could not read log file to generate error summary: " + e.getMessage());
            return; // Exit if the log file can't be read
        }

        // If errors were found, print the error summary
        if (!foundErrors.isEmpty()) {
            log.info("===================================================================================================================");
            log.info("============================================ E R R O R   S U M M A R Y ============================================");
            log.info("===================================================================================================================");

            for (String error : foundErrors) {
                log.error(error); // Log each error found in the file
            }
            // NEW: If no errors were found, print a success message
        } else {
            log.info("===================================================================================================================");
            log.info("======================================= N O   E R R O R S   F O U N D =============================================");
            log.info("===================================================================================================================");
            log.info("All good to go! No errors were found in the log file. 👍");
        }
    }

    private static void archiveAndClearLogFile() {
        String logDir = "logs";
        String logFileName = "automation.log";
        Path sourceFile = Paths.get(logDir, logFileName);

        // Only run this logic if the log file from a previous run exists
        if (Files.exists(sourceFile)) {
            try {
                // 1. Define the archive sub-directory and create it if it doesn't exist
                Path archiveDir = Paths.get(logDir, "archive");
                if (!Files.exists(archiveDir)) {
                    Files.createDirectories(archiveDir);
                }

                // 2. Create a timestamp for the new filename
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
                String timestamp = LocalDateTime.now().format(formatter);
                String archiveFileName = "automation_" + timestamp + ".log";
                Path destinationFile = archiveDir.resolve(archiveFileName);

                // 3. Copy the existing log to the new archive file
                Files.copy(sourceFile, destinationFile);
                log.info("Log file archived to: " + destinationFile);

                // 4. Empty the original log file for the new test run
                Files.newBufferedWriter(sourceFile, StandardOpenOption.TRUNCATE_EXISTING).close();
                log.info("Cleared original log file for the new run.");

            } catch (IOException e) {
                log.error("Could not archive and clear log file: " + e.getMessage());
            }
        }
    }
}