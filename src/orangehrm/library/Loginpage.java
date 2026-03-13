package orangehrm.library;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage {

	//object repository
	
	@FindBy(id ="txtUsername")
	WebElement uid_element;
	
	@FindBy(name= "txtPassword")
	WebElement pwd_element;
	
	@FindBy(xpath = "//*[@value='LOGIN']")
	WebElement login_element;
	
	@FindBy(linkText = "Admin")
	WebElement adminlink;
	
	@FindBy(partialLinkText = "Welcome")
	WebElement welcomelink;
	
	@FindBy(linkText = "Logout")
	WebElement logoutlink;
	
	
	//Functions
	public void login(String uid, String pwd) {
		
	
	uid_element.sendKeys(uid);
	pwd_element.sendKeys(pwd);
	login_element.click();
	}
	public boolean isAdminModuleDisplayed() {
		if (adminlink.isDisplayed()) {
			return true;
		}else {
			return false;
		}
	}
	public void logout() {
		welcomelink.click();
		logoutlink.click();
	}
}
