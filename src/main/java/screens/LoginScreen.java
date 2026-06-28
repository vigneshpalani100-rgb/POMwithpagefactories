package screens;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import base.ScreenBase;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class LoginScreen extends ScreenBase {

    @AndroidFindBy(id = "flipboard.app:id/first_launch_get_started_button")
    private WebElement continueButton;

    public LoginScreen(AppiumDriver driver) {

        super(driver);

        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
                this);

    }

    public ChooseTopicsScreen clickGetStartedBtn() {

        continueButton.click();

        return new ChooseTopicsScreen(driver);

    }

}

