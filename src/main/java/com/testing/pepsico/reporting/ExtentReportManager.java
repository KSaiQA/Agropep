package com.testing.pepsico.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.testing.pepsico.listeners.ExtentReportSetup;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ExtentReportManager {
    public static ExtentReports extentReports;
    public static final String currentDateTime = new SimpleDateFormat("yyyy-MMM-dd hh-mm-ss").format(new Date());
    public static final String RUN = "RUN_" + currentDateTime;

    public static ExtentReports createInstance(String fileName, String reportName, String documentTitle) {
        ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(fileName);
        extentSparkReporter.config().setReportName(reportName);
        extentSparkReporter.config().setDocumentTitle(documentTitle);
        extentSparkReporter.config().setTheme(Theme.DARK);
        extentSparkReporter.config().setEncoding("utf-8");
        extentReports = new ExtentReports();
        extentReports.attachReporter(extentSparkReporter);
        return extentReports;
    }

    public static String getReportNameWithTimeStamp() {
        return "TestReport_" + currentDateTime + ".html";
    }

    public static String getScreenshotFolderPath() {
        return RUN + "/screenshots";
    }

    public static String getReportNameWithTimeStamp(String reportName) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss");
        LocalDateTime localDateTime = LocalDateTime.now();
        String formattedTime = dateTimeFormatter.format(localDateTime);
        return reportName + formattedTime + ".html";

    }

    public static void logPassDetails(String log) {

        ExtentReportSetup.extentTest.get().pass(MarkupHelper.createLabel(log,
                ExtentColor.GREEN));
    }

    public static void logFailureDetails(String log) {

        ExtentReportSetup.extentTest.get().fail(MarkupHelper.createLabel(log,
                ExtentColor.RED));
    }

    public static void logSkipDetails(String log) {

        ExtentReportSetup.extentTest.get().skip(MarkupHelper.createLabel(log,
                ExtentColor.ORANGE));
    }

    public static void logExceptionDetails(String log) {
        ExtentReportSetup.extentTest.get().fail(log);
    }

    public static void logInfoDetails(String log) {
        ExtentReportSetup.extentTest.get().info(MarkupHelper.createLabel(log,
                ExtentColor.GREY));
    }

    public static void logWarningDetails(String log) {

        ExtentReportSetup.extentTest.get().warning(MarkupHelper.createLabel(log,
                ExtentColor.YELLOW));
    }

    public static void logJson(String json) {

        ExtentReportSetup.extentTest.get().info(MarkupHelper.createCodeBlock(json,
                CodeLanguage.JSON));

    }
}