package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutFlowTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        driver.findElement(
                By.id(
                        "add-to-cart-sauce-labs-bike-light"))
                .click();

        driver.findElement(
                By.className(
                        "shopping_cart_link"))
                .click();

        driver.findElement(
                By.id("checkout"))
                .click();

        driver.findElement(
                By.id("first-name"))
                .sendKeys("Bhagya");

        driver.findElement(
                By.id("last-name"))
                .sendKeys("QA");

        driver.findElement(
                By.id("postal-code"))
                .sendKeys("110001");

        driver.findElement(
                By.id("continue"))
                .click();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains(
                                "checkout-step-two"));
    }

    @Test
    public void finishOrderTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        driver.findElement(
                By.id(
                        "add-to-cart-sauce-labs-bike-light"))
                .click();

        driver.findElement(
                By.className(
                        "shopping_cart_link"))
                .click();

        driver.findElement(
                By.id("checkout"))
                .click();

        driver.findElement(
                By.id("first-name"))
                .sendKeys("Bhagya");

        driver.findElement(
                By.id("last-name"))
                .sendKeys("QA");

        driver.findElement(
                By.id("postal-code"))
                .sendKeys("110001");

        driver.findElement(
                By.id("continue"))
                .click();

        driver.findElement(
                By.id("finish"))
                .click();

        String text =
                driver.findElement(
                        By.className(
                                "complete-header"))
                        .getText();

        Assert.assertTrue(
                text.contains(
                        "Thank you"));
    }
}