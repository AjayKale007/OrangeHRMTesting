package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Requirement {
	WebDriver driver;

	@FindBy(xpath = "//h6[text()='Candidates']")
	private WebElement pageHeader;
	    
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement candidateName;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement searchButton;

	@FindBy(xpath = "//button[text()=' Reset ']")
	private WebElement resetButton;

	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement addButton;
	   
	@FindBy(xpath = "//div[@class='orangehrm-container']")
	private WebElement candidatesTable;

	@FindBy(xpath = "//span[contains(@class,'oxd-input-field-error-message')]")
	private WebElement errorMessage;
	    
	public Requirement(WebDriver driver) {
	    this.driver = driver;
	    PageFactory.initElements(driver, this);
	}
 
	    public boolean isPageLoaded() {
	    	
	        return pageHeader.isDisplayed();
	    }

	    public void enterCandidateName(String name) {
	        candidateName.sendKeys(name);
	    }

	    public void clickSearch() {
	        searchButton.click();
	    }

	    public void clickReset() {
	        resetButton.click();
	    }

	    public boolean isAddButtonDisplayed() {
	        return addButton.isDisplayed();
	    }

	    public boolean isCandidatesTableDisplayed() {
	        return candidatesTable.isDisplayed();
	    }

	    public boolean isErrorDisplayed() {
	        return errorMessage.isDisplayed();
	    }

}
