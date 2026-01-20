package com.saucedemo.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

public class CartCheckoutSteps {
    private final TestContext ctx = new TestContext();

    @When("I add all products to the cart")
    public void addAllProducts() {
        int invCount = ctx.inventory().getInventoryCount();
        ctx.inventory().addAllItemsToCart();
        assertThat(ctx.inventory().getCartCount()).isEqualTo(invCount);
    }

    @When("I open the cart")
    public void openCart() {
        ctx.inventory().openCart();
        assertThat(ctx.cart().isAt()).isTrue();
    }

    @Then("the cart should contain {int} items")
    public void cartShouldContain(int expected) {
        new WebDriverWait(ctx.driver(), Duration.ofSeconds(10))
                .until(d -> ctx.cart().getCartItemCount() == expected);

        assertThat(ctx.cart().getCartItemCount()).isEqualTo(expected);
    }

    @When("I remove all items from the cart")
    public void removeAllFromCart() {
        ctx.cart().removeAllItems();
    }

    @When("I start checkout")
    public void startCheckout() {
        ctx.cart().startCheckout();
        assertThat(ctx.checkout1().isAt()).isTrue();
    }

    @When("I enter checkout info first name {string}, last name {string}, zip {string}")
    public void enterCheckoutInfo(String fn, String ln, String zip) {
        ctx.checkout1().fill(fn, ln, zip);
    }

    @When("I continue checkout")
    public void continueCheckout() {
        ctx.checkout1().continueCheckout();
    }

    @Then("I should see a checkout error containing {string}")
    public void checkoutErrorContaining(String fragment) {
        assertThat(ctx.checkout1().getError()).containsIgnoringCase(fragment);
    }

    @Then("I should be on checkout overview")
    public void shouldBeOnOverview() {
        assertThat(ctx.checkout2().isAt()).isTrue();
    }

    @When("I finish the order")
    public void finishOrder() {
        ctx.checkout2().finish();
    }

    @Then("I should see an order confirmation message containing {string}")
    public void confirmationContains(String fragment) {
        assertThat(ctx.complete().isAt()).isTrue();
        assertThat(ctx.complete().getConfirmationMessage()).containsIgnoringCase(fragment);
    }

    @When("I remove all items from inventory")
    public void removeAllFromInventory() {
        ctx.inventory().removeAllItemsFromInventory();
    }
}
