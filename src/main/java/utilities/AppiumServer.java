package utilities;

import java.io.File;


import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;


public class AppiumServer {

	private static AppiumDriverLocalService service;
	
    public static void start() {

    	if (service != null && service.isRunning()) {
            return;
        }
        File logDir = new File(System.getProperty("user.dir"), "logs");

        if (!logDir.exists()) {
            logDir.mkdirs();
        }

        File logFile = new File(logDir, "appium.log");

        AppiumServiceBuilder builder = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .withLogFile(logFile);

        service = AppiumDriverLocalService.buildService(builder);
        service.start();
    }

    public static void stop() {
        if (service != null && service.isRunning()) {
            service.stop();
        }
    }

    public static String getUrl() {
        return service.getUrl().toString();
    }
}