package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Timesheet {
	 WebDriver driver;

	    @FindBy(xpath = "//h6[text()='Timesheets']")
	    private WebElement pageHeader;

	    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
	    private WebElement employeeName;

	  
	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement viewButton;

	    // Reset Button
	    @FindBy(xpath = "//button[text()=' Reset ']")
	    private WebElement resetButton;

	    @FindBy(xpath = "//div[contains(@class,'orangehrm-paper-container')]")
	    private WebElement timesheetTable;

	    @FindBy(xpath = "//span[contains(@class,'oxd-input-field-error-message')]")
	    private WebElement errorMessage;
	    
	    public Timesheet(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }


	    public boolean isPageDisplayed() {
	        return pageHeader.isDisplayed();
	    }

	    public void enterEmployeeName(String name) {
	        employeeName.sendKeys(name);
	    }

	    public void clickView() {
	        viewButton.click();
	    }

	    public void clickReset() {
	        resetButton.click();
	    }

	    public boolean isTimesheetDisplayed() {
	        return timesheetTable.isDisplayed();
	    }

	    public boolean isErrorDisplayed() {
	        return errorMessage.isDisplayed();
	    }

}
