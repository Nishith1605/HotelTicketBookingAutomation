package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.Reusablefunctions;

public class HotelBookingPage {

    WebDriver driver;
    Reusablefunctions util;

    public HotelBookingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        util = new Reusablefunctions(driver); // Initialize util
    }

    @FindBy(id = "firstName")
    public WebElement firstName;

    @FindBy(id = "lastName")
    public WebElement lastName;

    @FindBy(id = "email")
    public WebElement email;

    @FindBy(id = "phone")
    public WebElement phone;

    @FindBy(name = "Room Type")
    public WebElement roomType;

    @FindBy(id = "guest")
    public WebElement guestCount;

    @FindBy(id = "checkIn")
    public WebElement checkInDate;

    @FindBy(id = "checkOut")
    public WebElement checkOutDate;

    @FindBy(id = "myRange")
    public WebElement priceSlider;

    @FindBy(id = "yes")
    public WebElement pickupYes;

    @FindBy(id = "rating")
    public WebElement rating;

    @FindBy(name = "location")
    public WebElement location;

    @FindBy(id = "message")
    public WebElement message;

    @FindBy(id = "submit")
    public WebElement submitButton;
    
 // Output Section
    @FindBy(id = "output1")
    WebElement outputSection;

    @FindBy(xpath = "//div[@id='output1']//tr[1]/td[2]")
	public
    WebElement outputFirstName;

    @FindBy(xpath = "//div[@id='output1']//tr[2]/td[2]")
    WebElement outputLastName;

    @FindBy(xpath = "//div[@id='output1']//tr[3]/td[2]")
    WebElement outputEmail;

    @FindBy(xpath = "//div[@id='output1']//tr[4]/td[2]")
    WebElement outputPhone;

    @FindBy(xpath = "//div[@id='output1']//tr[5]/td[2]")
    WebElement outputRoomType;

    @FindBy(xpath = "//div[@id='output1']//tr[6]/td[2]")
    WebElement outputGuests;

    @FindBy(xpath = "//div[@id='output1']//tr[7]/td[2]")
    WebElement outputCheckIn;

    @FindBy(xpath = "//div[@id='output1']//tr[8]/td[2]")
    WebElement outputCheckOut;

    @FindBy(xpath = "//div[@id='output1']//tr[9]/td[2]")
    WebElement outputPrice;

    @FindBy(xpath = "//div[@id='output1']//tr[10]/td[2]")
    WebElement outputPickup;

    @FindBy(xpath = "//div[@id='output1']//tr[11]/td[2]")
    WebElement outputRating;

    @FindBy(xpath = "//div[@id='output1']//tr[12]/td[2]")
    WebElement outputLocation;

    @FindBy(xpath = "//div[@id='output1']//tr[13]/td[2]")
    WebElement outputMessage;

    
    
    public void bookHotel(String fName, String lName, String mail, String ph,
            String rType, String guest, String checkIn, String checkOut,
            String ratingVal, String loc, String msg) {

	util.enterText(firstName, fName);
	util.enterText(lastName, lName);
	util.enterText(email, mail);
	util.enterText(phone, ph);
	util.selectDropDown(roomType, rType);     // Dropdown selection
	util.enterText(guestCount, guest);
	util.enterText(checkInDate, checkIn);
	util.enterText(checkOutDate, checkOut);
	util.clickElement(priceSlider);           // Just clicking slider for now
	util.clickElement(pickupYes);
	util.scrollIntoView(rating);          // Assuming default "Yes" for pickup
	util.selectDropDown(rating, ratingVal);   // Select rating
	util.selectDropDown(location, loc);       // Select location
	util.enterText(message, msg);
	util.scrollIntoView(submitButton);	
	util.clickElement(submitButton);          // Submit the form
	}
    
    public boolean verifyBookingDetails(String fName, String lName, String mail, String ph,
            String rType, String guest, String checkIn, String checkOut,
            String ratingVal, String loc, String msg) {
    	System.out.println("First Name - Expected: " + fName + " | Actual: " + outputFirstName.getText());
        System.out.println("Last Name - Expected: " + lName + " | Actual: " + outputLastName.getText());
        System.out.println("Email - Expected: " + mail + " | Actual: " + outputEmail.getText());
        System.out.println("Phone - Expected: " + ph + " | Actual: " + outputPhone.getText());
        System.out.println("Room Type - Expected: " + rType + " | Actual: " + outputRoomType.getText());
        System.out.println("Guests - Expected: " + guest + " | Actual: " + outputGuests.getText());
        System.out.println("Check-In - Expected: " + checkIn + " | Actual: " + outputCheckIn.getText());
        System.out.println("Check-Out - Expected: " + checkOut + " | Actual: " + outputCheckOut.getText());
        System.out.println("Rating - Expected: " + ratingVal + " | Actual: " + outputRating.getText());
        System.out.println("Location - Expected: " + loc + " | Actual: " + outputLocation.getText());
        System.out.println("Message - Expected: " + msg + " | Actual: " + outputMessage.getText());
        
        
        return outputFirstName.getText().trim().equalsIgnoreCase(fName)
            && outputLastName.getText().trim().equalsIgnoreCase(lName)
            && outputEmail.getText().trim().equalsIgnoreCase(mail)
            && outputPhone.getText().trim().equalsIgnoreCase(ph)
            && outputRoomType.getText().trim().equalsIgnoreCase(rType)
            && outputGuests.getText().trim().equalsIgnoreCase(guest)
            && outputCheckIn.getText().trim().equalsIgnoreCase(checkIn)
            && outputCheckOut.getText().trim().equalsIgnoreCase(checkOut)
            && outputRating.getText().trim().equalsIgnoreCase(ratingVal)
            && outputLocation.getText().trim().equalsIgnoreCase(loc)
            && outputMessage.getText().trim().equalsIgnoreCase(msg);
    }

}

