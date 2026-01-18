package com.saucedemo.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


import static org.assertj.core.api.Assertions.assertThat;

public class AuthSteps {
    private final TestContext ctx = new TestContext();

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        ctx.login().open(ctx.baseUrl());
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithCredentials(String user, String pass) {
        ctx.login().login(user, pass);
        assertThat(ctx.inventory().isAt()).isTrue();
    }

    @Then("I should land on the inventory page")
    public void iShouldLandOnInventory() {
        assertThat(ctx.inventory().isAt()).isTrue();
    }

    @Then("I should see a login error containing {string}")
    public void iShouldSeeLoginErrorContaining(String fragment) {
        String msg = ctx.login().getError();
        assertThat(msg).containsIgnoringCase(fragment);
    }
}
