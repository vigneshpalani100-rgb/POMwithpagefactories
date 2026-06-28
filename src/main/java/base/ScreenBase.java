package base;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class ScreenBase {

	   protected static AppiumDriver driver;
	    protected WebDriverWait wait;

	    public ScreenBase(AppiumDriver driver) {

	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    }

	    /**
	     * Hide Android keyboard
	     */
	    public void hideKeyboard() {

	        try {
	            ((AndroidDriver) driver).hideKeyboard();
	        } catch (Exception e) {
	            System.out.println("Keyboard is already hidden.");
	        }

	    }

	    /**
	     * Press Enter key
	     */
	    public void enter() {

	        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.ENTER));

	    }

	}


