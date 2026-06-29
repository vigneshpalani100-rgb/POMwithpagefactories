package base;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.appium.java_client.android.AndroidDriver;
import utilities.AppiumServer;
import utilities.CommonUtils;
import utilities.DriverManager;

public class TestBase {

	  protected AndroidDriver driver;

	    public static final String LOAD_PROPERTY_FILE = "Android_Flipboard.properties";

	    protected static final Logger log =
	            LogManager.getLogger(TestBase.class);
	    
	    
	    public void takeScreenshot() {

	    	Date d = new Date();
	    	String fileName = d.toString().replace(":", "_").replace(" ","_")+".jpg";
			
	    	File scrFile=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    	try {
	    	FileUtils.copyFile(scrFile, new File(System.getProperty("user.dir")+"\\reports\\"+fileName));
	    	}catch(IOException e) {
	    		e.printStackTrace();
	    	}
	    }

	    public void setUp() {

//	        if (driver == null) {
	    	
	    	if (DriverManager.getDriver() == null) {
	            AppiumServer.start();

            log.info("Appium Server Started");
//
//	            if (LOAD_PROPERTY_FILE.startsWith("Android")) {

	                CommonUtils.loadAndroidProperties(LOAD_PROPERTY_FILE);

	                driver = CommonUtils.getAndroidDriver();
	                DriverManager.setDriver(driver);

	                log.info("Android Driver Created");

	            } else {

	                driver = DriverManager.getDriver();

	        }

	    }

	    public void quit() {

	        if (driver != null) {

	            driver.quit();

	            driver = null;          // Reset driver reference

	            DriverManager.unload(); // Remove ThreadLocal driver

	            log.info("Driver Closed");
	        }

	        AppiumServer.stop();

	        log.info("Appium Server Stopped");
	    }
	}

