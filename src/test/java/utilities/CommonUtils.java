package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class CommonUtils {

//	private static AppiumDriver driver;
	private static AndroidDriver driver;
	
    private static final Properties prop = new Properties();

    public static void loadAndroidProperties(String fileName) {

        try (FileInputStream fis = new FileInputStream(

                System.getProperty("user.dir")
                        + "/src/test/resources/properties/"
                        + fileName)) {

            prop.load(fis);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public static AndroidDriver getAndroidDriver() {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName(prop.getProperty("platform.name"));

            options.setPlatformVersion(
                    prop.getProperty("platform.version"));

            options.setDeviceName(
                    prop.getProperty("device.name"));

            options.setAutomationName(
                    prop.getProperty("automation.name"));

            options.setAppPackage(
                    prop.getProperty("base.pkg"));

            options.setAppActivity(
                    prop.getProperty("application.activity"));

            String app = prop.getProperty("application.path");

            if (app != null && !app.isBlank()) {

                options.setApp(app);

            }

            URL url = URI.create(prop.getProperty("appium.server.url")).toURL();

            driver = new AndroidDriver(url, options);

            driver.manage().timeouts().implicitlyWait(

                    Duration.ofSeconds(

                            Integer.parseInt(

                                    prop.getProperty("implicit.wait"))));

            return driver;

        }

        catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

    public static AppiumDriver getIOSDriver() {

        return driver;

    }

}
