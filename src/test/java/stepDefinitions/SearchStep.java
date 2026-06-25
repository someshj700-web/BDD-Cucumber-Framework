package stepDefinitions;

import Hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.Assert;

public class SearchStep {


    @Given("user is on Homepage page")
    public void user_is_on_homepage_page() {
        System.out.println("URL Launched");
        System.out.println("User on Homepage");
    }

    @When("user enters search details")
    public void user_enters_search_details() {
        Hooks.driver.findElement(By.name("search")).sendKeys("Laptop"); // locator change karo
        Hooks.driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
    }

    @Then("user navigates to search page")
    public void user_navigates_to_search_page() {
        String title = Hooks.driver.getTitle();
        Assert.assertEquals(title,"Search - Laptop");

    }
}
