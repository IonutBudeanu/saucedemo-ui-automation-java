package com.saucedemo.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class MenuSteps {
    private final TestContext ctx = new TestContext();

    @When("I open the burger menu")
    public void openMenu() {
        ctx.inventory().openMenu();
    }

    @When("I close the burger menu")
    public void closeMenu() {
        ctx.inventory().closeMenu();
    }

    @Then("the menu item {string} should exist")
    public void menuItemShouldExist(String item) {
        assertThat(ctx.inventory().menuItemExists(item)).isTrue();
    }

    @When("I click menu item {string}")
    public void iClickMenuItem(String item) {
        ctx.inventory().clickMenuItem(item);
    }

    @Then("I should be on a url containing {string}")
    public void iShouldBeOnUrlContaining(String fragment) {
        assertThat(ctx.driver().getCurrentUrl()).containsIgnoringCase(fragment);
    }

    @Then("I should return to the login page")
    public void iShouldReturnToLoginPage() {
        assertThat(ctx.driver().getCurrentUrl()).contains("saucedemo.com");
        assertThat(ctx.driver().getPageSource()).contains("login-button");
    }

    @Then("the cart count should be {int}")
    public void cartCountShouldBe(int count) {
        assertThat(ctx.inventory().getCartCount()).isEqualTo(count);
    }
}
