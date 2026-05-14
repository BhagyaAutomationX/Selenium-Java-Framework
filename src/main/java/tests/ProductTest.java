package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductPriceTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        String price =
                driver.findElement(
                        By.className(
                                "inventory_item_price"))
                        .getText();

        Assert.assertTrue(
                price.contains("$"));
    }

    @Test
    public void verifyTitleTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        String title =
                driver.getTitle();

        Assert.assertTrue(
                title.contains("Swag"));
    }

    @Test
    public void sortAZTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        Select select =
                new Select(
                        driver.findElement(
                                By.className(
                                        "product_sort_container")));

        select.selectByVisibleText(
                "Name (A to Z)");

        Assert.assertTrue(true);
    }

    @Test
    public void sortLowHighTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        Select select =
                new Select(
                        driver.findElement(
                                By.className(
                                        "product_sort_container")));

        select.selectByVisibleText(
                "Price (low to high)");

        Assert.assertTrue(true);
    }

    @Test
    public void verifyProductsCountTest() {

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "standard_user",
                "secret_sauce");

        int count =
                driver.findElements(
                        By.className(
                                "inventory_item"))
                        .size();

        Assert.assertEquals(
                count,
                6);
    }
}