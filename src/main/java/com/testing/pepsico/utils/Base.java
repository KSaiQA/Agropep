package com.testing.pepsico.utils;

import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.environment.TestEnvironment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.Map;

@SuppressWarnings("unchecked")
public class Base {
    private static final Logger logger = LogManager.getLogger("log4j2");

    public static Map<String, Object> dataFromJsonFile;
    public static Map<String, Object> dataFromJsonRegistrationData;
    public static Map<String, Object> dataFromJsonRegisterSucess;
    public static Map<String, Object> dataFromJsonKz;
    public static Map<String, Object> dataFromJsonPTR;

    static {
        String env = "";
        if (TestEnvironment.get("TEST_ENV").isPresent()) {
            env = TestEnvironment.get("TEST_ENV").get();
        } else {
            env = TestContext.get().getConfig().getEnvironment() == null ? "DEV" : TestContext.get().getConfig().getEnvironment();
        }
        logger.info("Print Env" + "/" + env + "/AppDataFile.json");
        try {
            dataFromJsonFile = JsonUtils.getJsonDataAsMap("/" + env + "/AppDataFile.json");
            dataFromJsonRegistrationData = JsonUtils.getJsonDataAsMap("/" + env + "/RegisterData.json");
            Map<String, Object> appDataFile = dataFromJsonFile;
            dataFromJsonRegisterSucess = (Map<String, Object>) Base.dataFromJsonRegistrationData.get("register_sucess");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, Object> getDataFromProject() {
        String project = TestContext.get().getTestInformation().getProject(); 
        return null;
    }
}
