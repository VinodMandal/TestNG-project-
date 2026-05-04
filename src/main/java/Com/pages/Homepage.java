package Com.pages;

import Com.base.Base;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Homepage extends Base {
//    Page OR
@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span")
    WebElement admin;

public Homepage(){
    PageFactory.initElements(driver, this);
}

//Actions
//public Adminpage Adminclick(){
//
//     admin.click();
//    Select sl = new Select(driver.findElement(By.name("")));
//    sl.selectByIndex(0);
//    sl.selectByValue();
//            sl.selectByVisibleText();
//Alert alert = driver.switchTo().alert();
//alert.accept();
//alert.dismiss();
//alert.getText();
//
//
//     return new Adminpage();
//
//}


}
