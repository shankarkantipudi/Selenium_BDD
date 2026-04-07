package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage_PF {

    @FindBy(name = "username")
    WebElement txt_username;

    @FindBy(name="password")
    WebElement txt_password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement login_button;

    @FindBy(xpath="//h6[text()='Dashboard']")
    WebElement header;

    WebDriver driver;

    public LoginPage_PF(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);


    }

    public void enterUsername(String username){
        txt_username.sendKeys(username);

    }

    public void enterPassword(String password){
        txt_password.sendKeys(password);

    }

    public void clickLoginButton(){
        login_button.click();

    }

    public void headerDisplay(){
        header.isDisplayed();
    }


}
