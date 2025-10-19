package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass 
{
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
		
	@BeforeClass(groups= {"Regression","Master","Sanity","datadriven"})
	@Parameters({"os", "browser"})
	public void setup(@Optional("windows") String os, @Optional("chrome") String br) throws IOException {
	    try {
	        // Load config.properties file
	        FileReader file = new FileReader(System.getProperty("user.dir") + "/src/test/resources/config.properties");
	        p = new Properties();
	        p.load(file);

	        // Remote or local execution	
	        if (p.getProperty("execution_env").trim().equalsIgnoreCase("remote"))
	        {
	            DesiredCapabilities capabilities = new DesiredCapabilities();

	            if (os.equalsIgnoreCase("windows")) {
	            	capabilities.setPlatform(Platform.WIN11);
	            } else if (os.equalsIgnoreCase("mac")) {
	                capabilities.setPlatform(Platform.MAC);
	            } else {
	                System.out.println("No matching OS");
	                return;
	            }

	            switch (br.toLowerCase()) {
	                case "chrome":
	                    capabilities.setBrowserName("chrome");
	                    break;
	                case "edge":
	                    capabilities.setBrowserName("MicrosoftEdge");
	                    break;
	                default:
	                    System.out.println("No matching browser");
	                    return;
	            }

	            try {
	                driver = new RemoteWebDriver(new URL("http://192.168.0.116:4444/ui/#/sessions"), capabilities);
	            } catch (Exception e) {
	                e.printStackTrace();
	                return;
	            }
	        }

	        // Local execution
	        if (p.getProperty("execution_env").equalsIgnoreCase("local")) 
	        {
	    	    switch (br.toLowerCase()) {
	    	        case "chrome":
	    	            driver = new ChromeDriver();
	    	            break;
	    	        case "edge":
	    	            System.setProperty("webdriver.edge.driver", "C:\\WebDrivers\\Edge\\msedgedriver.exe");
	    	            driver = new EdgeDriver();
	    	            break;
	    	        default:
	    	            System.out.println("Invalid browser");
	    	            return;
	    	    }
	        }

	        // Initialize logger
	        logger = LogManager.getLogger(this.getClass());

	        driver.manage().deleteAllCookies();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get(p.getProperty("appURL"));
	        driver.manage().window().maximize();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	} // <-- This was missing

	@AfterClass (groups= {"Regression","Master","Sanity","datadriven"})
	public void tearDown() {
	    driver.quit();
	}
    
	public String randomString() {
    	String generatdString = RandomStringUtils.randomAlphabetic(5);
    	return generatdString;
	}
    
	public String randomNumber() {
    	String generatdNumber = RandomStringUtils.randomNumeric(10);
    	return generatdNumber;
	}

	public String randomAlphaNumberic() {
    	String generatdString = RandomStringUtils.randomAlphabetic(5);
    	String generatdNumber = RandomStringUtils.randomNumeric(10);
    	return (generatdString + "@" + generatdNumber);
	}
    
	public static String captureScreen(String tname) throws IOException {
	    String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	    TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
	    File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
	    String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
	    File targetFile = new File(targetFilePath);
	    sourceFile.renameTo(targetFile);
	    return targetFilePath;
	}
}