package TestCase;

import Base.base;
import Pages.Page1;
import Pages.Page2;

class Demo {
	public static void main(String[] args) throws Exception {
		base.openBrowser();
		base.navigate();
		
		Page1.link("Create Account");
		
		if(Page2.url().endsWith("FormName=user_details"))
			 System.out.println("URL verification Pass"); 
		 else 
		     System.out.println("URL verification Fail");
		Page2.fullName("Venkatesh");
		Page2.mailId("vivek7983");
		Page2.checkAvailability();
		if(Page2.message().equals(" Yippie! The ID you've chosen is available."))
			 System.out.println("Id available Pass"); 
		 else 
		     System.out.println("Id available Fail");
		base.closeBrowser();

	}
}
