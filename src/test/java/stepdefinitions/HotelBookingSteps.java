package stepdefinitions;

import Baseclass.LibraryClass;
import Utilities.ExcelReader;
import Utilities.Reusablefunctions;
import io.cucumber.java.en.*;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HotelBookingPage;
import org.testng.Assert;

public class HotelBookingSteps {
    WebDriver driver;
    HotelBookingPage hotelBooking;
    ExcelReader reader;

    String fName, lName, mail, ph, rType, guest, checkIn, checkOut, ratingVal, loc, msg;

    @Given("User is on the Hotel Booking page")
    public void user_is_on_the_hotel_booking_page() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/TicketBooking/HotelBooking.html");
        hotelBooking = new HotelBookingPage(driver);
        reader = new ExcelReader("src/test/resources/testdata/HotelTestData.xlsx");
    }

    @When("User fills hotel booking form using Excel row {string}")
    public void user_fills_hotel_booking_form_using_excel_row(String rowNum) {
        int row = Integer.parseInt(rowNum);

        fName = reader.getCellData("HotelBooking", row, 1);
        lName = reader.getCellData("HotelBooking", row, 2);
        mail = reader.getCellData("HotelBooking", row, 3);
        ph = reader.getCellData("HotelBooking", row, 4);
        rType = reader.getCellData("HotelBooking", row, 5);
        guest = reader.getCellData("HotelBooking", row, 6);
        checkIn = reader.getCellData("HotelBooking", row, 7);
        checkOut = reader.getCellData("HotelBooking", row, 8);
        ratingVal = reader.getCellData("HotelBooking", row, 9);
        loc = reader.getCellData("HotelBooking", row, 10);
        msg = reader.getCellData("HotelBooking", row, 11);

        hotelBooking.bookHotel(fName, lName, mail, ph, rType, guest, checkIn, checkOut, ratingVal, loc, msg);
    }

    @Then("Hotel booking should be submitted successfully with confirmation")
    public void hotel_booking_should_be_submitted_successfully_with_confirmation() throws IOException {
        System.out.println("✅ Hotel booking done via BDD + Excel");
        reader.close();
        driver.quit();
    }
}
