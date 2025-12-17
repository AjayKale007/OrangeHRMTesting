package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {

    WebDriver driver;
    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
    private WebElement fromDate;

    @FindBy(xpath = "(//i[@class=\"oxd-icon bi-calendar oxd-date-input-icon\"]")
    private WebElement toDate;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[text()=' Reset ']")
    private WebElement resetButton;

    @FindBy(xpath = "//div[@class='orangehrm-container']")
    private WebElement leaveTable;

    public Leave(WebDriver driver) {
        
        PageFactory.initElements(driver, this);
    }
    public void enterFromDate(String date) {
        fromDate.clear();
        fromDate.sendKeys(date);
    }
    public void enterToDate(String date) {
        toDate.clear();
        toDate.sendKeys(date);
    }
    public void enterEmployeeName(String name) {
        employeeName.sendKeys(name);
    }
    public void clickSearch() {
        searchButton.click();
    }

    public void clickReset() {
        resetButton.click();
    }

    public boolean isLeaveTableDisplayed() {
        return leaveTable.isDisplayed();
    }
}
