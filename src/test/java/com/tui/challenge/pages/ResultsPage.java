package com.tui.challenge.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class ResultsPage extends BasePage {
    private final By allTab = resourceId("top_app_bar_all_tab");
    private final By hotelsTab = resourceId("top_app_bar_hotels_tab");
    private final By holidaysTab = resourceId("top_app_bar_holidays_tab");
    private final By firstName = resourceId("content_card_hotel_name_0");
    private final By firstDestination = resourceId("content_card_destination_0");
    private final By firstRating = resourceId("content_card_rating_0");
    private final By firstBoardType = resourceId("content_card_board_type_0");
    private final By firstPrice = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"content_card_price_button_0\")"
            + ".childSelector(new UiSelector().className(\"android.widget.TextView\"))");
    private final By secondName = AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().resourceId(\"search_result_content_screen_root\"))"
            + ".scrollIntoView(new UiSelector().resourceId(\"content_card_hotel_name_1\"))");

    public void openAll() {
        tap(allTab);
    }

    public void openHotels() {
        tap(hotelsTab);
    }

    public void openHolidays() {
        tap(holidaysTab);
    }

    public void waitForAllTabSelected() {
        waitForAttribute(allTab, "selected", "true");
    }

    public void waitForFirstName(String name) {
        waitForAttribute(firstName, "text", name);
    }

    public String secondName() {
        return textOf(secondName);
    }

    public String firstDestination() {
        return textOf(firstDestination);
    }

    public String firstRating() {
        return textOf(firstRating);
    }

    public String firstBoardType() {
        return textOf(firstBoardType);
    }

    public String firstPrice() {
        return textOf(firstPrice);
    }
}
