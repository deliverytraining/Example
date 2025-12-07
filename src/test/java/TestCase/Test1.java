package TestCase;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Base.base;
import Pages.Page1;
import Pages.Page2;
public class Test1 {
	@BeforeTest()
	public void before() throws Exception
	{
		base.openBrowser();
		base.navigate();
	}
	@Test(priority = 1)
	public void link()
	{
		Page1.link("Create Account");
		boolean result = Page2.url().endsWith("FormName=user_details");
	    Assert.assertTrue(result, "URL not ends with FormName=user_details");
	}
	@Test(priority = 2)
	public void checkAvailability()
	{
		Page2.fullName("Venkatesh");
		Page2.mailId("vivek7983");
		Page2.checkAvailability();
		Assert.assertEquals(Page2.message(), " Yippie! The ID you've chosen is available.");
	}
	@AfterTest()
	public void after()
	{
		base.closeBrowser();
	}
}
