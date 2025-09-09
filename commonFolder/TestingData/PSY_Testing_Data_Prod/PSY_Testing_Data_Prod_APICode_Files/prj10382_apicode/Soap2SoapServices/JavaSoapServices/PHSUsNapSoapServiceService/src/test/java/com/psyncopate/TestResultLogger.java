package com.psyncopate;

import org.junit.jupiter.api.extension.*;
import java.util.ArrayList;
import java.util.List;

public class TestResultLogger implements TestWatcher, AfterAllCallback {

    private static final List<TestResult> results = new ArrayList<>();

    private static class TestResult {
        String testName;
        String status;
        String message;

        TestResult(String testName, String status, String message) {
            this.testName = testName;
            this.status = status;
            this.message = message;
        }
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        results.add(new TestResult(context.getDisplayName(), "PASSED", ""));
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        results.add(new TestResult(context.getDisplayName(), "FAILED", cause.getMessage()));
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        results.add(new TestResult(context.getDisplayName(), "ABORTED", cause.getMessage()));
    }

    public void logMessage(String testName, String message) {
        results.add(new TestResult(testName, "INFO", message));
    }

    @Override
    public void afterAll(ExtensionContext context) {
        System.out.println("\n\n===== TEST RESULTS SUMMARY =====");
        System.out.printf("%-50s %-10s %-30s%n", "Test Name", "Status", "Message");
        System.out.println("--------------------------------------------------------------");

        for (TestResult result : results) {
            System.out.printf("%-50s %-10s %-30s%n", result.testName, result.status, result.message);
        }

        System.out.println("================================\n");
    }
}