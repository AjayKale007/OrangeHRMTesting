package FunctionalTesting;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.ITestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.baseClass.AdminBase;
import com.crm.fileUtility.ReadFromExcel;
import com.crm.pom.Admin;
@Listeners(com.crm.Listners.AdminListners.class)
public class AdminModule extends AdminBase {
	
	@Test
	public void tc_o1() {
	    Admin admin = new Admin(driver);
	    admin.clickAdminMenu();
	    assertTrue(admin.getSearchButton().isEnabled(),
	            "Search button is not enabled");

	}
	  @Test
	    public void tc_01_adminSearchUsingExcelData() throws InterruptedException, EncryptedDocumentException, IOException {

		   Admin admin = new Admin(driver);
		   
	        String username = ReadFromExcel.readForAdmin(1,1,"Admin");
	        String empName  = ReadFromExcel.readForAdmin(1,2,"Admin");
	        String role     = ReadFromExcel.readForAdmin(1,3,"Admin");
	        String status   = ReadFromExcel.readForAdmin(1,4,"Admin");
	          
	        admin.clickAdminMenu();
	        Thread.sleep(2000);

	        admin.enterSearchUsername(username);

	        if (role.equalsIgnoreCase("Admin")) {
	            admin.selectUserRoleAdmin();
	        }

	        admin.enterEmployeeName(empName);

	        if (status.equalsIgnoreCase("Enabled")) {
	            admin.selectStatusEnabled();
	        }
	        
	       

	        admin.clickSearchButton();
	        Thread.sleep(3000);
	    }
}
