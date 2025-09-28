package testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Baseclass.LibraryClass;
import pages.HotelBookingPage;
import Utilities.Reusablefunctions;
import Utilities.ExcelReader;

public class HotelBookingTest extends LibraryClass {

    @Test
    public void testHotelBooking() throws Exception {
        initializeBrowser(); // Launch browser
        openHotelBooking();  // Open Hotel Booking page

        HotelBookingPage hotelPage = new HotelBookingPage(driver);
        Reusablefunctions util = new Reusablefunctions(driver);

        // Read from Excel
        ExcelReader reader = new ExcelReader("src/test/resources/testdata/HotelTestData.xlsx");

        String fName = reader.getCellData("HotelBooking", 1, 1);
        String lName = reader.getCellData("HotelBooking", 1, 2);
        String mail = reader.getCellData("HotelBooking", 1, 3);
        String ph = reader.getCellData("HotelBooking", 1, 4);
        String rType = reader.getCellData("HotelBooking", 1, 5);
        String guest = reader.getCellData("HotelBooking", 1, 6);
        String checkIn = reader.getCellData("HotelBooking", 1, 7);
        String checkOut = reader.getCellData("HotelBooking", 1, 8);
        String ratingVal = reader.getCellData("HotelBooking", 1, 9);
        String loc = reader.getCellData("HotelBooking", 1, 10);
        String msg = reader.getCellData("HotelBooking", 1, 11);

        hotelPage.bookHotel(fName, lName, mail, ph, rType, guest, checkIn, checkOut, ratingVal, loc, msg);
        System.out.println("✅ Submitted");

        util.scrollIntoView(hotelPage.outputFirstName);
        util.takescreenshot("HotelBookingOutput.png");

        boolean result = hotelPage.verifyBookingDetails(fName, lName, mail, ph, rType, guest, checkIn, checkOut, ratingVal, loc, msg);

        if (result) {
            System.out.println("✅ Hotel Booking Test Passed");
        } else {
            System.out.println("❌ Hotel Booking Test Failed");
        }

        Assert.assertTrue(result);
        reader.close();
    }
    @AfterMethod
    public void takeScreenshotOnFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            try {
                String testName = result.getName();
                String path = "./screenshots/" + testName + ".png";
                Reusablefunctions rf = new Reusablefunctions(driver);
                rf.takescreenshot(path);
                System.out.println("Screenshot captured for failed test: " + testName);
            } catch (IOException e) {
                System.out.println("Failed to capture screenshot: " + e.getMessage());
            }
}
}
}
