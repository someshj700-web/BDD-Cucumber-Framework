package stepDefinitions;

import static Hook.Hooks.driver;
import Hook.Hooks;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;

import io.cucumber.java.en.When;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Map;

public class RegistrationSteps {


    @Given("user is on registration page")
    public void user_is_on_registration_page() throws InterruptedException {
        Hooks.driver.findElement(By.xpath("//span[@class='caret']")).click();
        Hooks.driver.findElement(By.xpath("//a[text()='Register']")).click();
        System.out.println("Registration page launched");
        Thread.sleep(3000);
    }

    @When("user enters registration details")
    public void user_enters_registration_details(DataTable table) throws InterruptedException {
        List<Map<String, String>> data = table.asMaps(String.class, String.class);

        for (Map<String, String> user : data) {

            String firstname = user.get("First Name");
            String lastname = user.get("Last Name");
            String email = user.get("E-Mail");
            String mobile = user.get("Telephone");
            String password1 = user.get("Password");
            String password2 = user.get("PasswordConfirm");

            driver.findElement(By.id("input-firstname")).sendKeys(firstname);
            Thread.sleep(1000);
            driver.findElement(By.id("input-lastname")).sendKeys(lastname);
            Thread.sleep(1000);
            driver.findElement(By.id("input-email")).sendKeys(email);
            Thread.sleep(1000);
            driver.findElement(By.id("input-telephone")).sendKeys(mobile);
            Thread.sleep(1000);
            driver.findElement(By.id("input-password")).sendKeys(password1);
            Thread.sleep(1000);
            driver.findElement(By.id("input-confirm")).sendKeys(password2);
            Thread.sleep(1000);
            driver.findElement(By.name("agree")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//input[@value='Continue']")).click();
            Thread.sleep(1000);

        }

    }

}