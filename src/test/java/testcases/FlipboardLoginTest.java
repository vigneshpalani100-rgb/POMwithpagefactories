package testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;

import base.TestBase;
import screens.ChooseTopicsScreen;
import screens.LoginScreen;

public class FlipboardLoginTest extends TestBase {

    private LoginScreen login;

    private ChooseTopicsScreen topicScreen;

    @BeforeMethod

    public void init() {

        setUp();

        login = new LoginScreen(driver);

        topicScreen = new ChooseTopicsScreen(driver);

    }

    @Test(priority = 1)

    public void validateGetStartedButton() {

        login.clickGetStartedBtn();
        Assert.fail("Failing the test");
    }

    @Test(priority = 2)

    public void chooseTopicsTest() {

    	 login.clickGetStartedBtn();
        topicScreen

                .chooseTopics(4)

                .clickContinue();

    }

    @AfterMethod(alwaysRun = true)

    public void tearDown() {

        quit();

    }

}
