package Com.testcase;

import Com.base.Base;
import Com.pages.Adminpage;
import Com.pages.Homepage;
import Com.pages.Login;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomepgaeTest extends Base {
Login log;
Homepage homepage;
Adminpage adminpage;
    public HomepgaeTest(){
        super();

    }
    @BeforeMethod
    public void setup(){
        initialization();
       log = new Login();
        homepage = new Homepage();
        homepage =  log.login(prop.getProperty("us"), prop.getProperty("pw"));

    }



@AfterMethod
    public void teardown(){
        driver.close();
}

}
