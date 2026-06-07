package com.testing.pepsico.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.testing.pepsico.logging.Logging;
import org.openqa.selenium.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static java.nio.file.Files.createDirectories;
import static java.nio.file.Files.deleteIfExists;
import static org.apache.commons.io.FileDeleteStrategy.FORCE;

public class ExtentManager implements Logging {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ExtentManager.class);

    private static ExtentReports extent;
    private static Platform platform;
    private static String reportFileName = "Report-latest.html";
    private static String macPath = System.getProperty("user.dir")+ "/extent-report";
    private static String windowsPath = System.getProperty("user.dir")+ "\\extent-report";
    private static String macReportFileLoc = macPath + "/" + reportFileName;
    private static String winReportFileLoc = windowsPath + "\\" + reportFileName;
    private final static Path reportDirectory = Paths.get("extent-report");
    private final static Path screenshotsDirectory = Paths.get("extent-report/screenshots");
 
    public static ExtentReports getInstance() {
        if (extent == null)
            createInstance();
        return extent;
    }
 
    //Create an extent report instance
    public static ExtentReports createInstance() {
        platform = getCurrentPlatform();
        String fileName = getReportFileLocation(platform);
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter(fileName);
        // Deprecated
        // ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter(fileName);
        // htmlReporter.config().setTestViewChartLocation(ChartLocation.BOTTOM);
        // htmlReporter.config().setChartVisibilityOnOpen(true);
        htmlReporter.config().setTheme(Theme.STANDARD);
        htmlReporter.config().setDocumentTitle(fileName);
        htmlReporter.config().setEncoding("utf-8");
        htmlReporter.config().setReportName(fileName);
 
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
 
        return extent;
    }
 
    //Select the extent report file location based on platform
    private static String getReportFileLocation(Platform platform) {
        String reportFileLocation = null;
        switch (platform) {
            case MAC:
                reportFileLocation = macReportFileLoc;
                createReportPath(macPath);
                System.out.println("ExtentReport Path for MAC: " + macPath + "\n");
                break;
            case WINDOWS:
                reportFileLocation = winReportFileLoc;
                createReportPath(windowsPath);
                System.out.println("ExtentReport Path for WINDOWS: " + windowsPath + "\n");
                break;
            default:
                System.out.println("ExtentReport path has not been set! There is a problem!\n");
                break;
        }
        return reportFileLocation;
    }
 
    //Create the report path if it does not exist
    private static void createReportPath(String path) {
    	try {
            if (reportDirectory.toFile().exists()) {
                Files.walk(reportDirectory).map(Path::toFile).filter(File::isFile).forEach(fileToDelete -> {
                    try {
                        FORCE.delete(fileToDelete);
                    } catch (IOException e) {
                    	LOGGER.error("Could not delete file: %s", e.getLocalizedMessage());
                    }
                });
                deleteIfExists(screenshotsDirectory);
            }
            createDirectories(screenshotsDirectory);
        } catch (IOException e) {
        	LOGGER.error("Could not create directory for test reporting!", e);
        }
    }
 
    //Get current platform
    private static Platform getCurrentPlatform() {
        if (platform == null) {
            String operSys = System.getProperty("os.name").toLowerCase();
            if (operSys.contains("win")) {
                platform = Platform.WINDOWS;
            } else if (operSys.contains("nix") || operSys.contains("nux")
                    || operSys.contains("aix")) {
                platform = Platform.LINUX;
            } else if (operSys.contains("mac")) {
                platform = Platform.MAC;
            }
        }
        return platform;
    }
}

