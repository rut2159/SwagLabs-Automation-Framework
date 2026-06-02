package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.Random;

public class ProductsPage {
    private WebDriver driver;
    private By pageTitle = By.className("title");
    private By cartButton = By.className("shopping_cart_link");
    private By allProductNames = By.className("inventory_item_name");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public void addToCartByName(String productName) {
        String dynamicXpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item_description']//button";
        driver.findElement(By.xpath(dynamicXpath)).click();
    }

    public String addRandomProductToCart() {
        List<WebElement> products = driver.findElements(allProductNames);
        Random random = new Random();
        int randomIndex = random.nextInt(products.size());
        WebElement randomProduct = products.get(randomIndex);
        String randomProductName = randomProduct.getText();
        addToCartByName(randomProductName);
        return randomProductName;
    }

    public void goToCart() {
        driver.findElement(cartButton).click();
    }
}