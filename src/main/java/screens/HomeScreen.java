package screens;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import base.ScreenBase;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AndroidFindBys;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class HomeScreen extends ScreenBase {

    @AndroidFindBys({
            @AndroidBy(id = "flipboard.app:id/sliding_title_strip_container"),
            @AndroidBy(id = "flipboard.app:id/sliding_title_text_view")
    })
    private List<WebElement> title;

    @AndroidFindBy(id = "flipboard.app:id/bottom_nav_view_icon")
    private List<WebElement> bottomNavigation;

    public HomeScreen(AppiumDriver driver) {

        super(driver);

        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
                this);

    }

    /**
     * Select title section
     */
    public void gotoTitleSection(int sectionCount) {

        if (sectionCount > 0 && sectionCount <= title.size()) {

            title.get(sectionCount - 1).click();

        } else {

            throw new IllegalArgumentException(
                    "Invalid title index : " + sectionCount);

        }

    }

    /**
     * Select bottom navigation
     */
    public void selectBottomPanel(int screenNo) {

        if (screenNo > 0 && screenNo <= bottomNavigation.size()) {

            bottomNavigation.get(screenNo - 1).click();

        } else {

            throw new IllegalArgumentException(
                    "Invalid bottom navigation index : " + screenNo);

        }

    }

}