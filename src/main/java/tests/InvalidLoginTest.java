package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLoginTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "wrong",
                "wrong");

        String error =
                driver.findElement(
                        By.cssSelector("h3"))
                        .getText();

        Assert.assertTrue(
                error.contains(
                        "Epic sadface"));
    }
}