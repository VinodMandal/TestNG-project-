package Com.pages;

import Com.base.Base;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login extends Base {

//    Page OR
@FindBy(name = "username")
WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginBtn;

    @FindBy(xpath = "//p[contains(@class,'alert-content-text')]")
    WebElement errorMsg;

//Iniatializing Page object repositorty of current class
public Login(){

    PageFactory.initElements(driver, this);

}


//Actions

   public String Validatepagetitle() throws InterruptedException {
    Thread.sleep(1000);
        return driver.getTitle();

    }

    public Homepage login(String un, String pwsd){
    username.sendKeys(un);
        password.sendKeys(pwsd);
        loginBtn.click();
    return new Homepage();

    }


}
