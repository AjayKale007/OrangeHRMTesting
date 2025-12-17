package FunctionalTesting;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.baseClass.LoginBase;
import com.crm.fileUtility.ReadFromExcel;
import com.crm.pom.Login;

@Listeners(com.crm.Listners.LoginListners.class)
public class LoginModule extends LoginBase implements ITestListener{
	
	@Test
	public void tc_01() {
	Login log = new Login(driver);
	boolean output = log.isUsernameEnabled();
	assertTrue(output,"username is diabled and defect is found");
		
	}
	@Test
	public void tc_02() throws EncryptedDocumentException, IOException {
		Login log = new Login(driver);
		String wrongUser = ReadFromExcel.readExcel(1,1,"login");
		String wrongPass= ReadFromExcel.readExcel(1,2,"login");
		
		log.enterUsername(wrongUser);
		log.enterPassword(wrongPass);
		log.clickLogin();
		List<WebElement> errorBox = driver.findElements(By.xpath("//div[contains(@class,'oxd-alert-content oxd-alert-content--error')]"));
		System.out.println(errorBox.isEmpty());
		assertFalse(errorBox.isEmpty(),
	    "Error message not displayed for invalid login - Defect found");

		
	}

}
