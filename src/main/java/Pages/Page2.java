package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;

import Base.base;
import Locators.Page2Objects;

public class Page2 extends base{
	public static String url() {
		return page.url();
	}

	public static void fullName(String data) {
		try {
			Page2Objects.fullNameTextbox().fill(data);
		} catch (Exception e) {
			System.out.println("Page2 - Full Name" + e);
		}
	}

	public static void mailId(String data) {
		try {
			Page2Objects.mailIdTextbox().fill(data);
		} catch (Exception e) {
			System.out.println("Page2 - Mail Id" + e);
		}
	}

	public static void checkAvailability() {
		try {
			Thread.sleep(5000);
			Page2Objects.checkAvailabilityButton().click();
		} catch (Exception e) {
			System.out.println("Page2 - CheckAvailability" + e);
		}
	}

	public static String message() {
		String msg = null;
		try {
			msg = Page2Objects.checkAvailabilitymessage().textContent();
			System.out.println(msg);
			} catch (Exception e) {
			System.out.println("Page2 - Mail Id" + e);
		}
		return msg;
	}
}
