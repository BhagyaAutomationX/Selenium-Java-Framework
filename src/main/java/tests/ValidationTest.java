package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class ValidationTest extends BaseTest {

    @Test
    public void lockedUserTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "locked_out_user",
                "secret_sauce");

        String error =
                driver.findElement(
                        By.cssSelector("h3"))
                        .getText();

        Assert.assertTrue(
                error.contains(
                        "locked out"));
    }

    @Test
    public void footerTextTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        String footer =
                driver.findElement(
                        By.className(
                                "footer_copy"))
                        .getText();

        Assert.assertTrue(
                footer.contains(
                        "Sauce Labs"));
    }

    @Test
    public void socialMediaTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        Assert.assertTrue(
                driver.findElement(
                        By.className(
                                "social_twitter"))
                        .isDisplayed());
    }

    @Test
    public void browserBackTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        driver.navigate().back();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("saucedemo"));
    }

    @Test
    public void sessionPersistenceTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        driver.navigate().refresh();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("inventory"));
    }
}