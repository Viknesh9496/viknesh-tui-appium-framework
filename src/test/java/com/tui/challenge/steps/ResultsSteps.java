package com.tui.challenge.steps;

import com.tui.challenge.data.TestData;
import com.tui.challenge.pages.ResultsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ResultsSteps {
    private ResultsPage results;

    private ResultsPage results() {
        if (results == null) {
            results = new ResultsPage();
        }
        return results;
    }

    @When("the user opens the All tab")
    public void openAll() {
        results().openAll();
    }

    @When("the user opens the Hotels tab")
    public void openHotels() {
        results().openHotels();
    }

    @When("the user opens the Holidays tab")
    public void openHolidays() {
        results().openHolidays();
    }

    @Then("the All tab is selected")
    public void allTabIsSelected() {
        results().waitForAllTabSelected();
    }

    @Then("both a hotel and a holiday are listed")
    public void hotelAndHolidayAreListed() {
        results().waitForFirstName(TestData.get("/hotel/nameInAllTab"));
        Assert.assertEquals(results().secondName(), TestData.get("/holiday/nameInAllTab"));
    }

    @Then("the first listing is the expected hotel")
    public void firstListingIsHotel() {
        results().waitForFirstName(TestData.get("/hotel/name"));
    }

    @Then("the first listing is the expected holiday")
    public void firstListingIsHoliday() {
        results().waitForFirstName(TestData.get("/holiday/name"));
    }

    @Then("the first listing shows name, destination, rating, board type and price")
    public void firstListingShowsDetails() {
        results().waitForFirstName(TestData.get("/hotel/name"));
        Assert.assertTrue(results().firstDestination().startsWith("in "), "Destination is missing");
        Assert.assertEquals(results().firstRating(), TestData.get("/hotel/rating"));
        Assert.assertEquals(results().firstBoardType(), TestData.get("/hotel/boardType"));
        Assert.assertEquals(results().firstPrice(), TestData.get("/hotel/price"));
    }
}
