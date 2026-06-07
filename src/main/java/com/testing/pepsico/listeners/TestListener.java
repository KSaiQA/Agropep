package com.testing.pepsico.listeners;

import com.testing.pepsico.annotations.Bug;
import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.reporting.ExtentManager;
import com.testing.pepsico.utils.FileUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.testing.pepsico.annotations.TestCase;
import com.testing.pepsico.context.Context;
import com.testing.pepsico.reporting.ScreenShot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

import static com.aventstack.extentreports.Status.*;
import static java.lang.String.format;
import static java.util.stream.Collectors.joining;
import static org.apache.commons.lang3.StringUtils.SPACE;
import static org.apache.commons.text.StringEscapeUtils.escapeHtml4;

public class TestListener implements ITestListener {

	private static final String BR = "<br>";
	private static final String SPACE_IN_HTML = "&nbsp;";
	private static final String B_BEGIN = "<b>";
	private static final String B_END = "</b>";
	private static final ThreadLocal<List<String>> MESSAGES_TEMP = new InheritableThreadLocal<>();

	// Extent Report Declarations
	private static ExtentReports extent = ExtentManager.createInstance();
	private static ThreadLocal<ExtentTest> EXTENT_TEST = new ThreadLocal<>();

	@Override
	public synchronized void onStart(ITestContext context) {
		TestContext.set(new Context());
		TestContext.get().setConfig(FileUtil.readConfig());
//		printBanner();
		System.out.println("********** TEST EXECUTION STARTED! **********");
	}

	@Override
	public synchronized void onFinish(ITestContext context) {
		System.out.println("********** TEST EXECUTION FINISHED! **********");
		extent.flush();
	}

	@Override
	public synchronized void onTestStart(ITestResult result) {
		if (TestContext.get() == null) {
			TestContext.set(new Context());
			TestContext.get().setConfig(FileUtil.readConfig());
		}
		String methodName = result.getMethod().getMethodName();
		String testName = result.getTestClass().getRealClass().getSimpleName();
//		System.out.println((methodName + " started!"));
		ExtentTest extentTest = extent.createTest(methodName, testName);
		EXTENT_TEST.set(extentTest);
		assignTestCases(extentTest, result);
		assignCategories(extentTest, result);
		assignBugs(extentTest, result);
	}

	@Override
	public synchronized void onTestSuccess(ITestResult result) {
//		System.out.println((result.getMethod().getMethodName() + " passed!"));
		EXTENT_TEST.get().pass("Test passed");
	}

	@Override
	public synchronized void onTestFailure(ITestResult result) {
//		System.out.println((result.getMethod().getMethodName() + " failed!"));
		Bug bugs = result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(Bug.class);
		if (bugs != null) {
			this.fail(false, "This failure may be related to the following bug(s): %s",
					Stream.of(bugs.ids()).collect(joining(",")));
		}
		EXTENT_TEST.get().fail("Test failed");
	}

	@Override
	public synchronized void onTestSkipped(ITestResult result) {
//		System.out.println((result.getMethod().getMethodName() + " skipped!"));
		EXTENT_TEST.get().skip(result.getThrowable());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
//		System.out.println(("onTestFailedButWithinSuccessPercentage for " + result.getMethod().getMethodName()));
	}

	public void pass(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), PASS, message, escape, args);
	}

	public void warn(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), WARNING, message, escape, args);
	}

	public void skip(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), SKIP, message, escape, args);
	}

	public void fail(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), FAIL, message, escape, args);
	}

	public void error(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), FAIL, message, escape, args);
	}

	public void info(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), INFO, message, escape, args);
	}

	public void fatal(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), FAIL, message, escape, args);
	}

	public void debug(boolean escape, String message, Object... args) {
		writeMessage(EXTENT_TEST.get(), INFO, message, false, args);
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

		extentTest.log(status, atomicMessage.get());
		String screenshotName = atomicMessage.get().trim();
		if (FAIL.equals(status) && !text.contains("bug".toLowerCase())) {
			 // try {
			    extentTest.log(status, atomicMessage.get(), MediaEntityBuilder.createScreenCaptureFromPath("screenshots/"+screenshotName+".png",ScreenShot.capture(screenshotName)).build());
				//extentTest.addScreenCaptureFromPath(ScreenShot.capture(""));
			 // } catch (IOException e) {
			 // }
		}
		return messageEscaped;
	}

	private void printBanner() {
		Scanner hemp = null;
		try {
			hemp = new Scanner(new File(System.getProperty("user.dir") + "\\src\\main\\resources\\banner.txt"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		while (hemp.hasNextLine()) {
			System.out.println(hemp.nextLine());
		}
	}

	private void assignCategories(ExtentTest extentTest, ITestResult result) {
		List<String> categories = Arrays.asList(result.getMethod().getGroups());
		if (categories != null) {
			categories.stream().map(category -> category).forEach(
					category -> extentTest.assignCategory(category.replace(SPACE, SPACE_IN_HTML).toUpperCase()));
		}
		assignExtraCategories(extentTest);
	}

	private void assignTestCases(ExtentTest extentTest, ITestResult result) {
		TestCase testCases = result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(TestCase.class);
		StringBuffer sb = new StringBuffer();
		if (testCases != null) {
			sb.append("TC     ");
			Stream.of(testCases.ids()).map(testCase -> B_BEGIN + testCase.toUpperCase() + B_END + SPACE + SPACE)
					.forEach(testCase -> sb.append(testCase.replace(SPACE, SPACE_IN_HTML)));
		}
		appendDescription(extentTest, sb.toString());
	}

	private void assignBugs(ExtentTest extentTest, ITestResult result) {
		Bug bugs = result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(Bug.class);
		StringBuffer sb = new StringBuffer();
		if (bugs != null) {
			sb.append("BUG ");
			Stream.of(bugs.ids()).map(bug -> B_BEGIN + bug.toUpperCase() + B_END + SPACE + SPACE)
					.forEach(bug -> sb.append(bug.replace(SPACE, SPACE_IN_HTML)));
		}
		appendDescription(extentTest, sb.toString());
	}

	private void assignExtraCategories(ExtentTest extentTest) {
		extentTest.assignCategory(TestContext.get().getConfig().getBrowser().toUpperCase());
	}

	private void appendDescription(ExtentTest test, String description) {
		if (!description.isEmpty()) {
			StringBuilder sb = new StringBuilder();
			sb.append(test.getModel().getDescription()).append(BR).append(description);
			test.getModel().setDescription(sb.toString().replace(SPACE, SPACE_IN_HTML));
		}
	}

}
