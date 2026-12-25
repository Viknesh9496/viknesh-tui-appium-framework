package com.tui.challenge.steps;

import com.tui.challenge.data.TestData;
import com.tui.challenge.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {
    private LoginPage loginPage;

    @Given("the user is on the login screen")
    public void theUserIsOnTheLoginScreen() {
        loginPage = new LoginPage();
    }

    @Given("the user has logged in")
    public void theUserHasLoggedIn() {
        theUserIsOnTheLoginScreen();
        theUserLogsIn();
    }

    @When("the user logs in with valid details")
    public void theUserLogsIn() {
        theUserEntersCredentials();
        loginPage.selectPastDateOfBirth();
        loginPage.submit();
    }

    @When("the user enters a username and password")
    public void theUserEntersCredentials() {
        loginPage.enterUsername(TestData.get("/validUser/username"));
        theUserEntersAPassword();
    }

    @When("the user enters a password")
    public void theUserEntersAPassword() {
        loginPage.enterPassword(TestData.get("/validUser/password"));
    }

    @When("the user submits the form")
    public void theUserSubmitsTheForm() {
        loginPage.submit();
    }

    @When("the user taps the password visibility button")
    public void theUserTapsTheVisibilityButton() {
        loginPage.togglePasswordVisibility();
    }

    @Then("the password is masked")
    public void passwordIsMasked() {
        Assert.assertNotEquals(loginPage.maskedPasswordText(), TestData.get("/validUser/password"),
                "Password should be masked");
    }

    @Then("the password is visible")
    public void passwordIsVisible() {
        loginPage.waitForVisiblePassword(TestData.get("/validUser/password"));
    }

    @Then("all three fields show the required error")
    public void allFieldsAreRequired() {
        String required = TestData.get("/errors/required");
        Assert.assertEquals(loginPage.usernameError(), required);
        Assert.assertEquals(loginPage.passwordError(), required);
        Assert.assertEquals(loginPage.dateOfBirthError(), required);
    }

    @Then("only the date of birth shows the required error")
    public void onlyDateOfBirthIsRequired() {
        Assert.assertEquals(loginPage.dateOfBirthError(), TestData.get("/errors/required"));
        Assert.assertFalse(loginPage.hasUsernameError(), "Username error should not be shown");
        Assert.assertFalse(loginPage.hasPasswordError(), "Password error should not be shown");
    }
}
