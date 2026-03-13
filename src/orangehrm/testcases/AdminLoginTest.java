package orangehrm.testcases;

import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import orangehrm.library.Loginpage;
import utils.AppUtils;

public class AdminLoginTest extends AppUtils {

	@Test
	public void checkadminLogin() {
		
		Loginpage lp = PageFactory.initElements(driver, Loginpage.class);
				lp.login("Admin", "Qedge123!@#");
				boolean res = lp.isAdminModuleDisplayed();
				Assert.assertTrue(res);
				lp.logout();
		
	}
	
	
	
}
