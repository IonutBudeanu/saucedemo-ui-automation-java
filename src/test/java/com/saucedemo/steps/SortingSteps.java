package com.saucedemo.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class SortingSteps {
    private final TestContext ctx = new TestContext();

    @When("I select sort option {string}")
    public void selectSortOption(String option) {
        ctx.inventory().selectSortOption(option);
    }

    @Then("items should be sorted by name ascending")
    public void sortedByNameAsc() {
        assertThat(ctx.inventory().isSortedByNameAsc()).isTrue();
    }

    @Then("items should be sorted by name descending")
    public void sortedByNameDesc() {
        assertThat(ctx.inventory().isSortedByNameDesc()).isTrue();
    }

    @Then("items should be sorted by price ascending")
    public void sortedByPriceAsc() {
        assertThat(ctx.inventory().isSortedByPriceAsc()).isTrue();
    }

    @Then("items should be sorted by price descending")
    public void sortedByPriceDesc() {
        assertThat(ctx.inventory().isSortedByPriceDesc()).isTrue();
    }
}
