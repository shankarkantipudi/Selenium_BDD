package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By txt_username=By.name("username");

    By txt_password=By.name("password");

    By login_button=By.xpath("//button[@type='submit']");

    By header=By.xpath("//h6[text()='Dashboard']");

    public LoginPage(WebDriver driver){
        this.driver=driver;

    }

    public void enterUserName(String username){
        driver.findElement(txt_username).sendKeys(username);
    }

    public void enterPassword(String password){
        driver.findElement(txt_password).sendKeys(password);
    }

    public void clickLoginButton(){
        driver.findElement(login_button).click();

    }

    public void headerdisplayed(){
        driver.findElement(header).isDisplayed();
    }
    public void loginValidUser(String username , String password){
        driver.findElement(txt_username).sendKeys(username);
        driver.findElement(txt_password).sendKeys(password);
        driver.findElement(login_button).click();
    }

}
