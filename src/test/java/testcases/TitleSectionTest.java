package testcases;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.TestBase;
import screens.HomeScreen;
import screens.LoginScreen;
import utilities.ScrollUtil1;

public class TitleSectionTest extends TestBase {

    private LoginScreen login;

    private HomeScreen home;

    @BeforeTest
    public void init() {

        setUp();

        login = new LoginScreen(driver);

        home = new HomeScreen(driver);

    }

    @Test
    public void validateTitle() {

        login.clickGetStartedBtn()
             .chooseTopics(4)
             .clickContinue().skipLogin();

        try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        // Uncomment if your ChooseTopicsScreen returns HomeScreen
        // .skipLogin();

        home.gotoTitleSection(2);
        takeScreenshot();
        
        try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        ScrollUtil1.scrollUp(2, driver);
        try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        ScrollUtil1.scrollDown(2, driver);

    }

    @AfterTest
    public void tearDown() {

        quit();

    }

}