package screens;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.Status;

import base.ScreenBase;
import extentlisteners.ExtentListeners;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ChooseTopicsScreen extends ScreenBase {

    @AndroidFindBy(id = "flipboard.app:id/topic_picker_topic_row_topic_tag")
    private List<WebElement> topics;

    @AndroidFindBy(id = "flipboard.app:id/topic_picker_continue_button")
    private WebElement pickerContinueButton;

    @AndroidFindBy(id="flipboard.app:id/account_login_buttons_skip")
    public WebElement skipButton;

    public ChooseTopicsScreen(AppiumDriver driver) {

        super(driver);

        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
                this);

    }

    /**
     * Select first n topics
     */
    public ChooseTopicsScreen chooseTopics(int topicsCount) {

        int count = Math.min(topicsCount, topics.size());

        for (int i = 0; i < count; i++) {

            topics.get(i).click();
            if (ExtentListeners.testReport.get() != null) {
                ExtentListeners.testReport.get().log(
                        Status.INFO,
                        "Selecting topic : " + topics.get(i).getText());
            }
        }

        return this;
    }

    /**
     * Continue
     */
    public ChooseTopicsScreen clickContinue() {


        pickerContinueButton.click();
	return this;
    }


  public HomeScreen skipLogin() {


    skipButton.click();
    return new HomeScreen(driver);
  }
	}


