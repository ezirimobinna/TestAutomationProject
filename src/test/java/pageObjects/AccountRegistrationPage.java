package pageObjects;

import java.util.Random;
import java.util.UUID;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	
	 WebDriver driver;
	    Random random = new Random();
	    
	    
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	

	/*
	 * @FindBy(xpath="//input[@id='input-firstname']") WebElement txtFirstname;
	 * 
	 * @FindBy(xpath="//input[@id='input-lastname']") WebElement txtLasttname;
	 * 
	 * @FindBy(xpath="//input[@id='input-email']") WebElement txtEmail;
	 * 
	 * @FindBy(xpath="//input[@id='input-telephone']") WebElement txtTelephone;
	 * 
	 * @FindBy(xpath="//input[@id='input-password']") WebElement txtPassword;
	 * 
	 * @FindBy(xpath="//input[@id='input-confirm']") WebElement txtConfirmPassword;
	 * 
	 * @FindBy(xpath="//input[@name='agree']") WebElement chkdPolicy;
	 * 
	 * @FindBy(xpath="//input[@value='Continue']") WebElement btnContinue;
	 * 
	 * @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	 * WebElement msgConfirmation;
	 */

@FindBy(id ="gender-male")
private WebElement btnradio;

@FindBy (id ="FirstName")
private WebElement txtFirstname;

@FindBy (id ="LastName")
private WebElement txtLastname;

@FindBy (name ="Email")
private WebElement txtEmail;

@FindBy (name ="Company")
private WebElement txtCompany;

@FindBy (name ="Password")
private WebElement txtPassword;

@FindBy (name ="ConfirmPassword")
private WebElement txtConfirmPassword;

@FindBy (id ="register-button")
private WebElement btnRegister;

@FindBy (xpath ="//div[@class='result']")
private WebElement msgConfirmation;

@FindBy (xpath ="//a[normalize-space()='Continue']")
private WebElement btnContinue;

//Constructor


// Method to generate random string
private String getRandomString(int length) {
    return UUID.randomUUID().toString().replaceAll("-", "").substring(0, length);
}

//Method to fill form with random details (slowed down with Thread.sleep)
public void fillRegistrationForm() throws InterruptedException {
 // 1. Select gender
 btnradio.click();
 Thread.sleep(1000);  // wait 1 second

 // 2. Generate random test data
 String firstName = "Test" + getRandomString(4);
 String lastName = "User" + getRandomString(4);
 String email = "user" + random.nextInt(1000) + "@testmail.com";
 String company = "Company" + getRandomString(5);
 String password = "Pass@" + random.nextInt(9999);

 // 3. Fill the form step by step
 txtFirstname.sendKeys(firstName);
 Thread.sleep(1000);

 txtLastname.sendKeys(lastName);
 Thread.sleep(1000);

 txtEmail.sendKeys(email);
 Thread.sleep(1000);

 txtCompany.sendKeys(company);
 Thread.sleep(1000);

 txtPassword.sendKeys(password);
 Thread.sleep(1000);

 txtConfirmPassword.sendKeys(password);
 Thread.sleep(1000);

 // 4. Click Register
 btnRegister.click();
 Thread.sleep(2000);  // wait for the next page to load

 // 5. Click Continue (after registration succeeds)
 btnContinue.click();
}

/*
 * public void setFirstName(String fname) { txtFirstname.sendKeys(fname);
 * 
 * }
 * 
 * public void setLastName(String lname) { txtLasttname.sendKeys(lname);
 * 
 * }
 * 
 * public void setEmail(String email) { txtEmail.sendKeys(email);
 * 
 * }
 * 
 * public void setTelephone(String tel) { txtTelephone.sendKeys(tel);
 * 
 * }
 * 
 * public void setPassword(String pwd) { txtPassword.sendKeys(pwd);
 * 
 * }
 * 
 * public void setConfirmPassword(String pwd) {
 * txtConfirmPassword.sendKeys(pwd);
 * 
 * }
 * 
 * public void setPrivacyPolicy() { chkdPolicy.click();
 * 
 * }
 * 
 * public void clickContinue() { //sol1 btnContinue.click();
 * 
 * //sol2 //btnContinue.submit();
 * 
 * //sol3 //Actions act=new Actions(driver);
 * //act.moveToElement(btnContinue).click().perform();
 * 
 * //sol4 //JavascriptExecutor js=(JavascriptExecutor)driver;
 * //js.executeScript("arguments[0].click();", btnContinue);
 * 
 * //Sol 5 //btnContinue.sendKeys(Keys.RETURN);
 * 
 * //Sol6 //WebDriverWait mywait = new WebDriverWait(driver,
 * Duration.ofSeconds(10));
 * //mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
 * 
 * }
 */

public String getConfirmationMsg() {
	try {
		return (msgConfirmation.getText());
	} catch (Exception e) {
		return (e.getMessage());

	}

}
}
