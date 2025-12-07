package Base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.BrowserType.LaunchOptions;
public class base {
	public static Playwright playwright;
	public static Browser browser;
	public static BrowserContext context;
	public static Page page;	
	/*
	 * Open the browser based on the choice
	 */
	public static void openBrowser() throws Exception {
		try {
			playwright = Playwright.create();
			browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
			context = browser.newContext();
			page = context.newPage();
		} catch (Exception e) {
			System.out.println("Browser - openBrowser");
		}
	}
	/*
	 * Pauses the URL of the application
	 */
	public static void navigate() throws Exception {
		try {
			page.navigate("https://www.rediff.com/");
		} catch (Exception e) {
			System.out.println("Browser - navigate" + e);
		}
	}
	/*
	 * Closes the Browser
	 */
	public static void closeBrowser() {
		try {
			page.close();
			context.close();
			browser.close();
			playwright.close();
		} catch (Exception e) {
			System.out.println("Browser - closeBrowser");
		}
	}
}
