package Com.testcase;

import Com.base.Base;
import Com.pages.Homepage;
import Com.pages.Login;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Logintest extends Base {
    Login log;
   Homepage homepage;
    public Logintest(){
        super();
    }

    @BeforeMethod
    public void Setup(){
        initialization();
         log = new Login();
    }
    

@Test
public void Loginn(){
     homepage =  log.login(prop.getProperty("us"), prop.getProperty("pw"));
}

@Test
public void pagetitle() throws InterruptedException {
      String tit =   log.Validatepagetitle();
      System.out.println(tit);
        Assert.assertEquals(tit,"OrangeHRM");

}
    @AfterMethod
    public void teardown(){
//        driver.quit();
    }


}
