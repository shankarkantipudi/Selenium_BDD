package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

import java.time.Duration;

public class PomLoginPage {

//    WebDriver driver;
//    LoginPage login ;;
//
//    @Given("Browser is open")
//    public void browser_is_open() {
//        driver = new ChromeDriver();
//        login = new LoginPage(driver);
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//    }
//
//    @And("user is on login page")
//    public void user_is_on_login_page() {
//        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//    }
//
//    @When("user enters {string} and {string}")
//    public void user_enters_username_and_password(String username , String password) {
//        login.enterUserName(username);
//        login.enterPassword(password);
//    }
//
//    @And("user clicks on login button")
//    public void user_clicks_on_login_button() {
//        login.clickLoginButton();
//    }
//
//    @Then("user should be on Homepage")
//    public void user_should_be_on_homepage() {
//        login.headerdisplayed();
//    }
}