package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.Reusablefunctions;
public class TicketBookingPage {

    WebDriver driver;
    Reusablefunctions util;

    public TicketBookingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        util = new Reusablefunctions(driver);
    }

    // Booking Details
    @FindBy(id = "from")
    public WebElement fromLocation;

    @FindBy(id = "to")
    public WebElement toLocation;

    @FindBy(id = "boarding")
    public WebElement boardingPoint;

    @FindBy(id = "dropping")
    public WebElement droppingPoint;

    @FindBy(id = "date")
    public WebElement travelDate;

    @FindBy(id = "Time")
    public WebElement travelTimeDropdown;

    @FindBy(id = "bus")
    public WebElement busTypeDropdown;

    // Personal Details
    @FindBy(id = "name")
    public WebElement passengerName;

    @FindBy(id = "phone")
    public WebElement phoneNumber;

    @FindBy(id = "male")
    public WebElement genderMale;

    @FindBy(id = "female")
    public WebElement genderFemale;

    @FindBy(id = "other")
    public WebElement genderOther;

    @FindBy(id = "country")
    public WebElement countryDropdown;

    @FindBy(id = "address")
    public WebElement address;

    // Submit Button
    @FindBy(id = "submit")
    public WebElement submitButton;

    // ✅ Method to fill and submit the ticket booking form
    public void bookTicket(String from, String to, String boarding, String dropping, String date, String time,
                           String busType, String name, String phone, String gender, String country, String addr) {

        util.enterText(fromLocation, from);
        util.enterText(toLocation, to);
        util.enterText(boardingPoint, boarding);
        util.enterText(droppingPoint, dropping);
        util.enterText(travelDate, date);
        util.selectDropDown(travelTimeDropdown, time);
        util.selectDropDown(busTypeDropdown, busType);
        util.enterText(passengerName, name);
        util.enterText(phoneNumber, phone);

        // Handle gender selection
        switch (gender.toLowerCase()) {
            case "male":
                util.clickElement(genderMale);
                break;
            case "female":
                util.clickElement(genderFemale);
                break;
            case "other":
                util.clickElement(genderOther);
                break;
        }

        util.selectDropDown(countryDropdown, country);
        util.enterText(address, addr);
        util.clickElement(submitButton);
    }
}
