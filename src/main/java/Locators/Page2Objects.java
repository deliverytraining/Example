package Locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import Base.base;

public class Page2Objects extends base{
	static String fullName = "//input[@placeholder='Enter your full name']";
	static String mailId = "//input[@placeholder='Enter Rediffmail ID']";
	static String checkAvailability = "//input[@value='Check availability']";
	static String message = "//input[@value='Check availability']/ancestor-or-self::*//span[@class='success']";
	//static String message1 = "//input[@value='Check availability']/ancestor-or-self::*//div[@id='check_availability']";
		
	public static Locator fullNameTextbox() {
		return page.locator(fullName);
	}

	public static Locator mailIdTextbox() {
		return page.locator(mailId);
	}

	public static Locator checkAvailabilityButton() {
		return page.locator(checkAvailability);
	}

	public static Locator checkAvailabilitymessage() {
		return page.locator(message);
	}

}
