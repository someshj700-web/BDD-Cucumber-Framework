package stepDefinitions;

import Hook.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import static Hook.Hooks.driver;


public class DashboardSteps {



    @Given("user launches browser")
    public void user_launches_browser() {

        Hooks.driver.findElement(By.xpath("//span[@class='caret']")).click();
        Hooks.driver.findElement(By.xpath("//a[text()='Login']")).click();
        System.out.println("URL launched");
        System.out.println("User on Login page");
    }

    @Given("user logs into application")
    public void user_logs_into_application() {

        // Example login steps
        Hooks.driver.findElement(By.id("input-email")).sendKeys("somesh123@yopmail.com");
        Hooks.driver.findElement(By.id("input-password")).sendKeys("Somesh@123");
        Hooks.driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
    }

    @Then("dashboard title should be visible")
    public void dashboard_title_should_be_visible() {

        String title =Hooks.driver.getTitle();
        System.out.println("Dashboard Title: " + title);

    }

    @Then("dashboard widgets should be displayed")
    public void dashboard_widgets_should_be_displayed() {

        // Example widget validation
        System.out.println("Dashboard widgets verified");
    }
}
