package PageClass;

import Utility.WaitUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;
    WaitUtil waitUtil;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        waitUtil = new WaitUtil(driver);
    }

    // Locators using @FindBy
    @FindBy(xpath = "//input[@name='userid']")
    WebElement username;

    @FindBy(xpath = "//input[@name='pswrd']")
    WebElement password;

    @FindBy(xpath = "//input[@value='Login']")
    WebElement loginBtn;

    // Methods
    public void enterUsername(String user) {
        waitUtil.waitForVisibility(username);
        username.sendKeys(user);
    }

    public void enterPassword(String pass) {
        waitUtil.waitForVisibility(password);
        password.sendKeys(pass);
    }

    public void clickLogin() {
        waitUtil.waitForClickable(loginBtn);
        loginBtn.click();
    }
}
