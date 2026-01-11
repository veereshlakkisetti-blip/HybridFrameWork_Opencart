package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    // Removed static to prevent session sharing issues between classes
    public WebDriver driver; 
    public Logger logger;
    public Properties p;


            @BeforeClass(groups = { "Sanity", "Regression", "Master" })
        @Parameters({"os", "browser"})
        public void setup(String os, String br) { // Removed 'throws IOException' to handle locally

            // --- These lines were moved from the class body into this method ---
            try (FileReader file = new FileReader("./src/test/resources/config.properties")) {
                p = new Properties();
                p.load(file);
            } catch (IOException e) {
                System.err.println("FATAL: config.properties file not found or cannot be read.");
                throw new SkipException("Configuration file missing, skipping suite.", e);
            }
            
            try {
                logger = LogManager.getLogger(this.getClass());
            } catch (Exception e) {
                System.out.println("Log4j initialization failed, continuing without detailed logs.");
            }
            // ------------------------------------------------------------------

            String executionEnv = p.getProperty("execution_env", "remote"); 

            if(executionEnv.equalsIgnoreCase("remote")) {
                // ... (Your remote setup logic goes here, ensures 'driver' is set) ...
            }
            else if(executionEnv.equalsIgnoreCase("remote")) {
                // ... (Your local setup logic goes here, ensures 'driver' is set) ...
                 switch(br.toLowerCase()) {
                    case "chrome": driver = new ChromeDriver(); break;
                    case "edge": driver = new EdgeDriver(); break;
                    case "firefox": driver = new FirefoxDriver(); break;
                    default:
                        logger.fatal("No local browser match: " + br);
                        throw new SkipException("Invalid browser parameter.");
                }
            }

            if (driver != null) {
                driver.manage().deleteAllCookies();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                driver.get(p.getProperty("appURL")); 
                driver.manage().window().maximize();
            } else {
                throw new RuntimeException("WebDriver failed to initialize.");
            }
        }

        @AfterClass(groups = { "Sanity", "Regression", "Master" })
        public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }

        // ... (rest of your helper methods like randomString, captureScreen...)
    
    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphaNumeric() {
        String str = RandomStringUtils.randomAlphabetic(3);
        String num = RandomStringUtils.randomNumeric(3);
        return (str + "@" + num);
    }

    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        
        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        
        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }
}
