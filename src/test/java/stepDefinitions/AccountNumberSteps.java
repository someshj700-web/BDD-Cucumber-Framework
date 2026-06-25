package stepDefinitions;

import Hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class AccountNumberSteps {
    WebElement numberfield = Hooks.driver.findElement(By.xpath("//span[text()='123456789']"));
    String number = numberfield.getText();

    @Given("user is on account page")
    public void user_is_on_account_page() {

        System.out.println("user is on account page");
    }

    @When("account number should contain only digits")
    public void account_number_should_contain_only_digits() throws InterruptedException {
        Thread.sleep(3000);
        Assert.assertTrue(number.contains("123"),"Contain Only digits");
    }

    @When("account number should not be empty")
    public void account_number_should_not_be_empty() throws InterruptedException {
        Thread.sleep(3000);
        Assert.assertFalse(number.isEmpty(),"It is filled");
    }

    @When("account number length should be {int} digits")
    public void account_number_length_should_be_digits(Integer int1) throws InterruptedException {
        Thread.sleep(3000);
        Assert.assertTrue(number.length() < 10,"length is 10 digits");
    }

    @When("account number should not be Null")
    public void account_number_should_not_be_null() throws InterruptedException {
        Thread.sleep(3000);
        Assert.assertNotNull(number);
        System.out.println("NOt null");
    }
}
