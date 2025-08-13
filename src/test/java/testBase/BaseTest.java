package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class BaseTest {
	
	public static WebDriver driver;
	
	public Properties p;
	
	public Logger logger;
	
	@Parameters({"os","browser"})
	
	@BeforeClass(groups = {"Sanity", "Regression", "Master"})
	
	public void setup(String os,String browser) throws IOException
	{
		FileReader file = new FileReader("C:\\workspace\\Automation\\CBA\\src\\test\\resources\\config.properties");
		p= new Properties();
		p.load(file);
		logger=LogManager.getLogger(this.getClass());
		
	/*	switch (browser.toLowerCase())
		{
		case "chrome":driver = new ChromeDriver();break;
		case "firefox":driver =new FirefoxDriver();break;
		
		default:System.out.println("invalid browser");
		return;
		 
		} */
		
		String executionEnv = p.getProperty("execution_env", "local").toLowerCase().trim();
		
		if(executionEnv.equals("remote"))
		{
			try
			{
				switch (browser.toLowerCase()) {
                case "chrome": {
                    ChromeOptions options = new ChromeOptions();
                    if (os.equalsIgnoreCase("windows")) options.setPlatformName("windows");
                    else if (os.equalsIgnoreCase("mac")) options.setPlatformName("mac");
                    else if (os.equalsIgnoreCase("linux")) options.setPlatformName("linux");
                    else throw new RuntimeException("Unsupported OS: " + os);

                    driver = new RemoteWebDriver(URI.create("http://localhost:4444/wd/hub").toURL(), options);
                    break;
                }
                case "firefox": {
                    FirefoxOptions options = new FirefoxOptions();
                    if (os.equalsIgnoreCase("windows")) options.setPlatformName("windows");
                    else if (os.equalsIgnoreCase("mac")) options.setPlatformName("mac");
                    else if (os.equalsIgnoreCase("linux")) options.setPlatformName("linux");
                    else throw new RuntimeException("Unsupported OS: " + os);

                    driver = new RemoteWebDriver(URI.create("http://localhost:4444/wd/hub").toURL(), options);
                    break;
                }
                case "edge": {
                    EdgeOptions options = new EdgeOptions();
                    if (os.equalsIgnoreCase("windows")) options.setPlatformName("windows");
                    else if (os.equalsIgnoreCase("mac")) options.setPlatformName("mac");
                    else if (os.equalsIgnoreCase("linux")) options.setPlatformName("linux");
                    else throw new RuntimeException("Unsupported OS: " + os);

                    driver = new RemoteWebDriver(URI.create("http://localhost:4444/wd/hub").toURL(), options);
                    break;
                }
                default:
                    throw new RuntimeException("Unsupported browser for remote: " + browser);
            }

            logger.info("Remote WebDriver initialized: " + browser + " on " + os);
			}
			catch (Exception e) {
                logger.error("Failed to initialize remote WebDriver", e);
                throw new RuntimeException(e);
            }
		}
		else if (executionEnv.equals("local")) {
            // Local setup
            switch (browser.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                default:
                    throw new RuntimeException("Unsupported browser for local: " + browser);
            }

            logger.info("Local WebDriver initialized: " + browser);

        } else {
            throw new RuntimeException("Invalid execution_env in config: " + executionEnv);
        }

        if (driver == null) {
            throw new RuntimeException("WebDriver is null. Setup failed.");
        }
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(p.getProperty("url"));
		
		logger.info("Web Driver initated");
		
		 try {
	            Thread.sleep(10000); // 👈 Wait for 10 seconds so session is visible in Grid UI
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	        
	}

	@AfterClass(groups = {"Sanity", "Regression", "Master"})
	public void teatdown()
	{
	driver.quit();
	logger.info("Test execution completed");
	}
	
	public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhss").format(new Date());
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir") + "\\Screenshot\\" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }
}
