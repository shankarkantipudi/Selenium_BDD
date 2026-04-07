package StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageFactory.LoginPage_PF;
import pages.LoginPage;

import java.time.Duration;

public class PfLoginPage {

    WebDriver driver;
   // LoginPage login ;
   LoginPage_PF loginpf;

    @Given("Browser is open")
    public void browser_is_open() {
        driver = new ChromeDriver();
        loginpf=new LoginPage_PF(driver);
        //login = new LoginPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @And("user is on login page")
    public void user_is_on_login_page() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @When("user enters {string} and {string}")
    public void user_enters_username_and_password(String username , String password) {
        loginpf=new LoginPage_PF(driver);
        loginpf.enterUsername(username);
        loginpf.enterPassword(password);
      //  login.enterUserName(username);
     //   login.enterPassword(password);
    }

    @And("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginpf.clickLoginButton();
    //    login.clickLoginButton();
    }

    @Then("user should be on Homepage")
    public void user_should_be_on_homepage() {

        loginpf.headerDisplay();

       // login.headerdisplayed();
    }
}