package com.testing.pepsico.listeners;

import com.testing.pepsico.reporting.ExtentReportManager;
import com.testing.pepsico.reporting.ScreenShot;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static com.aventstack.extentreports.Status.*;
import static java.lang.String.format;
import static java.util.stream.Collectors.joining;
import static org.apache.commons.text.StringEscapeUtils.escapeHtml4;

public class ExtentReportSetup implements ITestListener {
    private static final String BR = "<br>";
    private static final Logger logger = LoggerFactory.getLogger(ExtentReportSetup.class);
    private static final ThreadLocal<List<String>> MESSAGES_TEMP = new InheritableThreadLocal<>();
    public static ThreadLocal<ExtentReports> extentReports = new ThreadLocal<>();
    public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public void onStart(ITestContext context) {
    }

    public void onFinish(ITestContext context) {
    }

    public void onTestStart(ITestResult result) {
    }

    public void onTestFailure(ITestResult result) {
        ExtentReportManager.logFailureDetails(result.getThrowable().getMessage());
        String stackTrace = Arrays.toString(result.getThrowable().getStackTrace());
        stackTrace = stackTrace.replaceAll(",", "<br>");
        String formmatedTrace = "<details>\n" + "    <summary>Click Here To See Exception Logs</summary>\n" + "    "
                + stackTrace + "\n" + "</details>\n";
        ExtentReportManager.logExceptionDetails(formmatedTrace);
    }

    public void pass(boolean escape, String message, Object... args) {
        writeMessage(extentTest.get(), PASS, message, escape, args);
    }

    public void warn(boolean escape, String message, Object... args) {
        writeMessage(extentTest.get(), WARNING, message, escape, args);
    }

    public void skip(boolean escape, String message, Object... args) {
        writeMessage(extentTest.get(), SKIP, message, escape, args);
    }

    public void fail(boolean escape, String message, Object... args) {
        writeMessage(extentTest.get(), FAIL, message, escape, args);
    }

    public void info(boolean escape, String message, Object... args) {
        writeMessage(extentTest.get(), INFO, message, escape, args);
    }

    public void storeTemporalMessage(String message) {
        if (MESSAGES_TEMP.get() == null) {
            MESSAGES_TEMP.set(new ArrayList<>());
        }
        MESSAGES_TEMP.get().add(message);
    }

    public String getTemporalMessages() {
        String message = MESSAGES_TEMP.get().stream().collect(joining(BR));
        clearTemporalMessages();
        return message;
    }

    public void clearTemporalMessages() {
        if (MESSAGES_TEMP.get() != null && !MESSAGES_TEMP.get().isEmpty()) {
            MESSAGES_TEMP.get().clear();
        }
    }

    String writeMessage(ExtentTest extentTest, Status status, String text, boolean escape, Object... args) {
        final AtomicReference<String> atomicMessage = new AtomicReference<>();
        final String message = args.length > 0 ? format(text, args) : text;
        final String messageEscaped = escapeHtml4(message);
        if (escape) {
            atomicMessage.set(messageEscaped);
        } else {
            atomicMessage.set(message);
        }
        String screenshotName = atomicMessage.get().trim();
        ScreenShot.capture(screenshotName);
        extentTest.log(status, atomicMessage.get(), MediaEntityBuilder.createScreenCaptureFromPath("screenshots/"+screenshotName+".png", screenshotName).build());//ScreenShot.capture(message.trim())).build());
        //extentTest.log(status, atomicMessage.get(), MediaEntityBuilder.createScreenCaptureFromPath("screenshots/"+screenshotName+".png",ScreenShot.capture(screenshotName)).build());//ScreenShot.capture(message.trim())).build());
        //extentTest.log(INFO, MediaEntityBuilder.createScreenCaptureFromPath("screenshots/"+TestContext.get().getScenarioName()+".png",ScreenShot.capture(TestContext.get().getScenarioName())).build());

        if (FAIL.equals(status) && !text.contains("bug".toLowerCase())) {
          extentTest.addScreenCaptureFromPath(ScreenShot.capture("TDB-ScenarioName"));
        }
        return messageEscaped;
    }


}