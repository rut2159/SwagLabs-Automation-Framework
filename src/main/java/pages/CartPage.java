package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    private By cartItemsNames = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductInCart(String productName) {
        List<WebElement> itemsInCart = driver.findElements(cartItemsNames);
        for (WebElement item : itemsInCart) {
            if (item.getText().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}