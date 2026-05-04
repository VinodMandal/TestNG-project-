package Com.base;

import Com.util.Testutilclass;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Base {



    public static WebDriver driver;
    public static Properties prop;

        public  Base(){  //Constructor

            try {
                prop = new Properties();
		FileInputStream ip = new FileInputStream("src/main/java/Com/config/Config.properties");
		prop.load(ip);  // Un-Commit this  while running Locally
//                prop.load(LoginPage.class.getClassLoader().getResourceAsStream("config.properties.txt"));
            }catch (FileNotFoundException e) {
                e.printStackTrace();
            }catch (IOException e) {
                e.printStackTrace();
            }
        }
        public static void initialization() {
            String browserName = prop.getProperty("browser");
            if ("chrome".equalsIgnoreCase(browserName)) {
                ChromeOptions options = new ChromeOptions();

                options.addArguments("--remote-allow-origins=*");

//                options.addArguments("--headless");
                 driver = new ChromeDriver(options);

                driver.manage().window().maximize();
                driver.get(prop.getProperty("url"));

//                driver.navigate().refresh();
//                driver.navigate().back();
//                driver.navigate().forward();
//                driver.navigate().to("url");
//
//                Wait<WebDriver> wait = new FluentWait<>(driver)
//                        .withTimeout(Duration.ofSeconds(20))
//                        .pollingEvery(Duration.ofSeconds(2))
//                        .ignoring(NoSuchElementException.class);
//
//                WebElement element = wait.until(webDriver ->  driver.findElement(By.id("loginBtn"))
//                );

                driver.manage().deleteAllCookies();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Testutilclass.PAGE_LOAD_TIMROUT));
//
               
            }
        }
        public static void screenshot(String filename) throws IOException {
            TakesScreenshot screenshot=((TakesScreenshot)driver);
            File sourcefile = screenshot.getScreenshotAs(OutputType.FILE);
            File destination= new File(".//Acviss_Webapplication-master//Acviss_Webapplication-master//Screenshot//"+filename+".png");
            FileUtils.copyFile(sourcefile, destination);
        }
    }




