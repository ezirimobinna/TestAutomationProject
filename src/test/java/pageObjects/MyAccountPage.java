package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends BasePage {

    WebDriver driver;

    public MyAccountPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    // Example locator: adjust to your actual app
    @FindBy(xpath = "//img[@alt='nopCommerce demo store']")  
    private WebElement headingMyAccount;
    
    //Locator for logout
    @FindBy (className ="ico-logout")
    private WebElement lnkLogout;

    // Method to check if "My Account" page exists
    public boolean isMyAccountPageExists() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(lnkLogout));
            return lnkLogout.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public void clickLogout()
    {
    	lnkLogout.click();
    }
}
