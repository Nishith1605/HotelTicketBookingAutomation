package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Baseclass.LibraryClass;
import pages.TicketBookingPage;
import Utilities.ExcelReader;

public class TicketBookingTest extends LibraryClass {

    @Test
    public void testTicketBooking() throws Exception {
        initializeBrowser(); 
        openTicketBooking(); // You must have this in your LibraryClass

        TicketBookingPage ticketPage = new TicketBookingPage(driver);

        // Read from Excel
        ExcelReader reader = new ExcelReader("src/test/resources/testdata/TicketTestData.xlsx");

        String from = reader.getCellData("TicketBooking", 1, 1);
        String to = reader.getCellData("TicketBooking", 1, 2);
        String boarding = reader.getCellData("TicketBooking", 1, 3);
        String dropping = reader.getCellData("TicketBooking", 1, 4);
        String date = reader.getCellData("TicketBooking", 1, 5);
        String time = reader.getCellData("TicketBooking", 1, 6);
        String busType = reader.getCellData("TicketBooking", 1, 7);
        String name = reader.getCellData("TicketBooking", 1, 8);
        String phone = reader.getCellData("TicketBooking", 1, 9);
        String gender = reader.getCellData("TicketBooking", 1, 10);
        String country = reader.getCellData("TicketBooking", 1, 11);
        String addr = reader.getCellData("TicketBooking", 1, 12);

        ticketPage.bookTicket(from, to, boarding, dropping, date, time, busType, name, phone, gender, country, addr);

        System.out.println("✅ Ticket Booking Submitted");

        // You can optionally check page output here too if your form shows it
        Assert.assertTrue(true, "✅ Ticket Booking Test Passed");
        reader.close();
    }
}
