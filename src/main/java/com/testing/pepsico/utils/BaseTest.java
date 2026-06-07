package com.testing.pepsico.utils;

import com.testing.pepsico.reporting.ExtentReportManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.Map;

public class BaseTest {

    private static final Logger logger = LogManager.getLogger("log4j2");
    private static final String RESULT = "ActualResult";
    private static final String FAILED = "FAILED";
    private static final String PASSED = "PASSED";
    private static final String SKIPPED = "Skipped";
    public static final String REPORTS="\\Reports\\";
    public static final String currentDateTime=new SimpleDateFormat("yyyy-MMM-dd hh-mm-ss").format(new Date());
    public static final String RUN="\\RUN_"+currentDateTime+"\\";

    protected static final String ActualStstusCode = "actualStstusCode";
    protected static final String ExpectedStstusCode = "expectedStstusCode";
    protected static String RESPONSEBODY = "ResponseBody";
    protected static String GetResponseBody="";
    protected String ststusCode ="";
    protected static int dataRowNo = 3;

    boolean skip = false;
    int k                          	;

    protected static boolean passed = false;
    protected int noOfPass = 0;
    protected int noOfFail = 0;
    protected int noOfSkip = 0;
    protected String sheetName = "";//change
    protected String className="";

    public Xls_Reader xls;
    public static Map<String, Object> dataFromJsonFile;
    public static Map<String, Object> dataFromJsonJoyFile;
    public static Map<String, Object> dataFromJsonJoyRegisterFile;


    @SuppressWarnings("unchecked")
    @BeforeTest
    public void init() {
        dataRowNo = 3;
        //k++;
        String env = System.getProperty("env") == null ? "QA" : System.getProperty("env");
        // System.out.println("Print Env"+"/" + env + "/AppDataFile.json");
        logger.info("Print Env"+"/" + env + "/AppDataFile.json");
        try {
            dataFromJsonFile = JsonUtils.getJsonDataAsMap("/" + env + "/AppDataFile.json");
            Map<String, Object> appDataFile = dataFromJsonFile;
            Map<String, Object> joyDataFile = (Map<String, Object>) appDataFile.get("joy");
            dataFromJsonJoyFile = joyDataFile;
            dataFromJsonJoyRegisterFile = (Map<String, Object>) joyDataFile.get("register");
        } catch (IOException e) {
            e.printStackTrace();
        }
        String testDataPath = "./src/test/resources/TestData/TestDataRepo.xlsx";
        xls = new Xls_Reader(testDataPath);

    }
    public  void isTestcaseExecutable(Hashtable<String, String> inputData) throws Exception {

        /************** Check Point **************/

        k++;
        //dataRowNo++;

        // System.out.println("Test:"+ this.getClass().getSimpleName());
        logger.info("Test:"+ this.getClass().getSimpleName());
        if (!TestUtil.isExecutable(this.getClass().getSimpleName(), xls)
                || (!inputData.get("Runmode").equals("Y")))
        {
            skip = true;
            ExtentReportManager.logSkipDetails("Skipping the Testcase as RunMode for Testcase " + k + "is not given as Y");
            xls.setCellData(this.getClass().getSimpleName(), RESULT, dataRowNo, "Skipped");
            noOfSkip++;
            throw new SkipException("Skipping the test");
        }
    }

    @AfterTest
    public void close() throws Exception {
        ExtentReportManager.logPassDetails(this.getClass().getSimpleName() +": Test Executed Successfully");
    }

    @AfterMethod
    public void setData() {
        xls.setCellData1(this.getClass().getSimpleName(), ActualStstusCode , dataRowNo, ststusCode ,this.getClass().getSimpleName());
        xls.setCellData1(this.getClass().getSimpleName(), RESPONSEBODY , dataRowNo, GetResponseBody ,this.getClass().getSimpleName());
        if (!skip && !passed) {
            xls.setCellData1(this.getClass().getSimpleName(), RESULT, dataRowNo, FAILED,this.getClass().getSimpleName());
            dataRowNo++;
        }
        if (!skip && passed) {
            xls.setCellData1(this.getClass().getSimpleName(), RESULT, dataRowNo, PASSED,this.getClass().getSimpleName());
            dataRowNo++;
        }
        if (skip) {
            xls.setCellData1(this.getClass().getSimpleName(), RESULT, dataRowNo, SKIPPED,this.getClass().getSimpleName());
            dataRowNo++;
        }
        skip = false;
        passed = false;
    }

    @DataProvider(name = "getData")
    public Object[][] getData() {
        // System.out.println("Sheet Name: "+this.getClass().getSimpleName());
        // System.out.println("Class Name: "+this.getClass().getSimpleName());
        logger.info("Sheet Name: "+this.getClass().getSimpleName());
        return XLS_Reading_Util.getData1(this.getClass().getSimpleName(),xls, this.getClass().getSimpleName());
    }



}
