package dibimbing.core;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.*;

import java.util.Properties;

public class BaseTest {

    private static final Logger log = LogManager.getLogger(BaseTest.class);
    protected static Properties config;

    @BeforeSuite(alwaysRun = true)
    public void loadConfig() {
        if (config == null) {
            String env = System.getProperty("env"); // Bisa di overwrite dengan command -Penv
            env = (env == null || env.isEmpty()) ? "staging" : env;
            config = ConfigReader.loadProperties(env);
            log.info("Loaded config for env: {}", env);
        }
    }

    @BeforeTest(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        DriverManager.initDriver(browser);
        DriverManager.getDriver().manage().window().maximize();
    }

    @AfterTest(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    public static String getConfig(String key) {
        return config.getProperty(key);
    }
}
