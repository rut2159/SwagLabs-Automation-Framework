package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class EndToEndOrderTest extends BaseTest {

    @Test
    public void testAddSpecificProductToCart() {
        loginPage.login("standard_user", "secret_sauce");
        String productToBuy = "Sauce Labs Backpack";
        productsPage.addToCartByName(productToBuy);
        productsPage.goToCart();
        Assertions.assertTrue(cartPage.isProductInCart(productToBuy), "המוצר לא מופיע בעגלה!");
        cartPage.clickCheckout();
        checkoutInformationPage.enterCheckoutInfo("Israel", "Israeli", "12345");
        checkoutOverviewPage.clickFinish();
        String successMessage = checkoutOverviewPage.getConfirmationMessage();
        Assertions.assertEquals("Thank you for your order!", successMessage, "ההזמנה נכשלה או שהודעת ההצלחה לא נכונה");
    }

    @Test
    public void testAddRandomProductToCart() {
        loginPage.login("standard_user", "secret_sauce");
        String chosenProduct = productsPage.addRandomProductToCart();
        System.out.println("המוצר שהוגרל אוטומטית והתווסף לעגלה הוא: " + chosenProduct);
        productsPage.goToCart();
        Assertions.assertTrue(cartPage.isProductInCart(chosenProduct), "המוצר האקראי לא מופיע בעגלה!");
        cartPage.clickCheckout();
        checkoutInformationPage.enterCheckoutInfo("John", "Doe", "67890");
        checkoutOverviewPage.clickFinish();
        String successMessage = checkoutOverviewPage.getConfirmationMessage();
        Assertions.assertEquals("Thank you for your order!", successMessage, "הרכישה האקראית נכשלה!");
    }
}