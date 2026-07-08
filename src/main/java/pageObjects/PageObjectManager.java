package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager 
{
	//Created OrangeHRMLoginPage variable
	//public GenericUtility genericutility;
	public LoginPage loginpage;
	//public AddUserPage adduserpage; 
	//public NewCandidatePage newcandidatepage;
	//public LeavePage leavepage;
	
	//Created local WebDriver
	public WebDriver driver;
	
	public PageObjectManager(WebDriver driver)	
	{
		this.driver= driver;
	}
	/*
	public GenericUtility getgenericutility()
	{
		genericutility = new GenericUtility(driver);
		return genericutility;
	}*/
	
	public LoginPage getloginPage()
	{
		loginpage = new LoginPage(driver);
		return loginpage;
	}
	
	/*
	public AddUserPage getAddUserPage()
	{
		adduserpage = new AddUserPage(driver);
		return adduserpage;
	}
	
	public NewCandidatePage getNewCandidatePage()
	{
		newcandidatepage = new NewCandidatePage(driver);
		return newcandidatepage;
	}
	
	public LeavePage getLeavePage()
	{
		leavepage = new LeavePage(driver);
		return leavepage;
	}*/
	
}
