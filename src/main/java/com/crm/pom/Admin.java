package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {

    private WebDriver driver;

    public Admin(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[1]")
    private WebElement searchUsername;

    @FindBy(xpath = "(//div[text()='-- Select --'])[1]")
    private WebElement userRoleDropdown;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminOption;

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

    @FindBy(xpath = "(//div[text()='-- Select --'])[2]")
    private WebElement statusDropdown;

    @FindBy(xpath = "//span[text()='Enabled']")
    private WebElement enabledOption;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    public WebElement getAdminMenu() {
        return adminMenu;
    }

    public WebElement getSearchUsername() {
        return searchUsername;
    }

    public WebElement getUserRoleDropdown() {
        return userRoleDropdown;
    }

    public WebElement getAdminOption() {
        return adminOption;
    }

    public WebElement getEmployeeName() {
        return employeeName;
    }

    public WebElement getStatusDropdown() {
        return statusDropdown;
    }

    public WebElement getEnabledOption() {
        return enabledOption;
    }

    public WebElement getSearchButton() {
        return searchButton;
    }

    public void clickAdminMenu() {
        adminMenu.click();
    }

    public void enterSearchUsername(String username) {
        searchUsername.sendKeys(username);
    }

    public void selectUserRoleAdmin() {
        userRoleDropdown.click();
        adminOption.click();
    }

    public void enterEmployeeName(String empName) {
        employeeName.sendKeys(empName);
    }

    public void selectStatusEnabled() {
    	
        statusDropdown.click();
        enabledOption.click();
    }

    public void clickSearchButton() {
        searchButton.click();
    }
}
