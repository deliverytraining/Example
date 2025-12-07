package Locators;

import com.microsoft.playwright.Locator;

import Base.base;
public class Page1Objects extends base{
    static String link = "a";		//TagName
	/*
	 * Method to get element of create account Link and store it
	*/
	public static Locator link() {
		return page.locator(link);
	}
}
