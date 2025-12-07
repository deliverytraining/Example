package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import Base.base;
import Locators.Page1Objects;

public class Page1 extends base{
	/*
	 * Invoking method to get element of create account link
	 */
	public static void link (String text) {
		try {
			Locator element = Page1Objects.link();
			for (int i = 0; i <= element.count(); i++) {
				if (element.nth(i).textContent().equalsIgnoreCase(text)) {
					element.nth(i).click();
					break;
				}
			}
		} catch (Exception e) {
			System.out.println("Page1 - Create Account Link");
		}
	}

}
