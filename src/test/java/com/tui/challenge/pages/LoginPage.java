package com.tui.challenge.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By username = resourceId("username_input_field");
    private final By password = resourceId("password_input_field");
    private final By visibilityToggle = resourceId("password_input_field_visibility_button");
    private final By showPasswordIcon = AppiumBy.accessibilityId("Show password");
    private final By hidePasswordIcon = AppiumBy.accessibilityId("Hide password");
    private final By calendarIcon = resourceId("date_of_birth_field_calendar_icon");
    private final By previousMonth = AppiumBy.accessibilityId("Change to previous month");
    private final By fifteenth = AppiumBy.androidUIAutomator("new UiSelector().textContains(\" 15, \")");
    private final By confirmDate = resourceId("date_of_birth_dialog_confirm_button");
    private final By submit = resourceId("login_form_submit_button");
    private final By usernameError = resourceId("username_input_field_error");
    private final By passwordError = resourceId("password_input_field_error");
    private final By dateOfBirthError = resourceId("date_of_birth_field_error");

    public void enterUsername(String value) {
        type(username, value);
    }

    public void enterPassword(String value) {
        type(password, value);
    }

    public void selectPastDateOfBirth() {
        tap(calendarIcon);
        tap(previousMonth);
        tap(fifteenth);
        tap(confirmDate);
    }

    public void togglePasswordVisibility() {
        tap(visibilityToggle);
    }

    public String maskedPasswordText() {
        waitFor(showPasswordIcon);
        return textOf(password);
    }

    public void waitForVisiblePassword(String value) {
        waitFor(hidePasswordIcon);
        waitForAttribute(password, "text", value);
    }

    public void submit() {
        tap(submit);
    }

    public String usernameError() {
        return textOf(usernameError);
    }

    public String passwordError() {
        return textOf(passwordError);
    }

    public String dateOfBirthError() {
        return textOf(dateOfBirthError);
    }

    public boolean hasUsernameError() {
        return isPresent(usernameError);
    }

    public boolean hasPasswordError() {
        return isPresent(passwordError);
    }
}
