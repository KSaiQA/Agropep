package com.testing.pepsico.utils;

import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.context.TestInformation;
import com.testing.pepsico.config.Config;
import org.slf4j.Logger;

import java.io.InputStream;

import static com.testing.pepsico.utils.Marshalling.YAML;
import static java.lang.Thread.currentThread;
import static org.slf4j.LoggerFactory.getLogger;


public final class FileUtil {

    private static final Logger LOGGER = getLogger(FileUtil.class);
    private static String TEST_DATA_PATH = System.getProperty("user.dir") + "/src/test/java/com/testing/pepsico/data/";
    public static final String PRE_BEGIN = "<pre style='overflow-y:auto'>";
    public static final String PRE_END = "</pre>";
    public static final String B_BEGIN = "<b>";
    public static final String B_END = "</b>";
    public static final String BR = "<br>";
    public static final String NEW_LINE = "\n";

    public static Config readConfig() {
        LOGGER.info("Reading mobile framework configuration file...");
        InputStream inputStream = currentThread().getContextClassLoader().getResourceAsStream("config-web.yml");
        return YAML.from(inputStream, Config.class);
    }

    public static Config readConfigAPI(){
        LOGGER.info("Reading API framework configuration file...");
        InputStream inputStream = currentThread().getContextClassLoader().getResourceAsStream("config-api.yml");
        return YAML.from(inputStream, Config.class);
    }
    
    public static String fileName() {
        TestInformation testInformation = TestContext.get().getTestInformation();

        return new StringBuilder().append(TEST_DATA_PATH).append("/").append(testInformation.getFeatureName()).append("/").append(testInformation.getScenarioName()).append(".json").toString();
    }

    public static String getTestFilePath(String subFolder, String sequence) {

        return new StringBuilder().append(TEST_DATA_PATH).append("testId").append("/").append(subFolder).append("/")
                .append(sequence).append(".json").toString();
    }
}
