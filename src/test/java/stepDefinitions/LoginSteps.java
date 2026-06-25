package stepDefinitions;


import Hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;


public class LoginSteps {

    @Given("User is on login page")
    public void user_is_on_login_page() throws InterruptedException {
        System.out.println("User is on Login Page");
    }

    @When("User enters {string} and {string}")
    public void user_enters_and(String string, String string2) throws InterruptedException {
    Hooks.driver.findElement(By.id("input-email")).sendKeys(string);
    Thread.sleep(2000);
    Hooks.driver.findElement(By.id("input-password")).sendKeys(string2);
    Thread.sleep(2000);
    Hooks.driver.findElement(By.xpath("//input[@value='Login']")).click();
    }

    @Then("User should see {string}")
    public void user_should_see(String expectedResult) {
        String actualTitle = Hooks.driver.getTitle();

        System.out.println("Actual Title: " + actualTitle);
        System.out.println("Expected Result: " + expectedResult);

        // simple validation example
        if (actualTitle.contains("Account")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }

    }
}
