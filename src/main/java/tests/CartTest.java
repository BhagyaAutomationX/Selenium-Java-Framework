package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class CartTest extends BaseTest {

    @Test(retryAnalyzer =
    listeners.Retry.class)
    public void addProductToCartTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        driver.findElement(
                By.id(
                        "add-to-cart-sauce-labs-backpack"))
                .click();

        String cartCount =
                driver.findElement(
                        By.className(
                                "shopping_cart_badge"))
                        .getText();

        Assert.assertEquals(
                cartCount,
                "1");
    }

    @Test
    public void removeProductTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        driver.findElement(
                By.id(
                        "add-to-cart-sauce-labs-backpack"))
                .click();

        driver.findElement(
                By.id(
                        "remove-sauce-labs-backpack"))
                .click();

        Assert.assertTrue(
                driver.findElements(
                        By.className(
                                "shopping_cart_badge"))
                        .size() == 0);
    }

    @Test
    public void cartNavigationTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        driver.findElement(
                By.className(
                        "shopping_cart_link"))
                .click();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("cart"));
    }
}