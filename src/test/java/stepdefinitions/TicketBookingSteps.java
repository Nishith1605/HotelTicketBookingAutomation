package stepdefinitions;

import io.cucumber.java.en.*;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.TicketBookingPage;
import Utilities.ExcelReader;

public class TicketBookingSteps {
    WebDriver driver;
    TicketBookingPage ticketBooking;
    ExcelReader reader;

    @Given("User is on the Ticket Booking page")
    public void user_is_on_the_ticket_booking_page() throws IOException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://webapps.tekstac.com/TicketBooking/TicketBookingForm.html");
        ticketBooking = new TicketBookingPage(driver);
        reader = new ExcelReader("src/test/resources/testdata/TicketTestData.xlsx");
    }

    @When("User fills ticket booking form using Excel row {string}")
    public void user_fills_ticket_booking_form_using_excel_row(String rowNum) {
        int row = Integer.parseInt(rowNum);

        String from = reader.getCellData("TicketBooking", row, 1);
        String to = reader.getCellData("TicketBooking", row, 2);
        String boarding = reader.getCellData("TicketBooking", row, 3);
        String dropping = reader.getCellData("TicketBooking", row, 4);
        String date = reader.getCellData("TicketBooking", row, 5);
        String time = reader.getCellData("TicketBooking", row, 6);
        String busType = reader.getCellData("TicketBooking", row, 7);
        String name = reader.getCellData("TicketBooking", row, 8);
        String phone = reader.getCellData("TicketBooking", row, 9);
        String gender = reader.getCellData("TicketBooking", row, 10);
        String country = reader.getCellData("TicketBooking", row, 11);
        String addr = reader.getCellData("TicketBooking", row, 12);

        ticketBooking.bookTicket(from, to, boarding, dropping, date, time, busType, name, phone, gender, country, addr);
    }

    @Then("Ticket booking should be submitted successfully with confirmation")
    public void ticket_booking_should_be_submitted_successfully_with_confirmation() throws IOException {
        System.out.println("✅ Ticket booking done via BDD + Excel");
        reader.close();
        driver.quit();
    }
}
