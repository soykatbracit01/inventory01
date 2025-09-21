package inventeroy.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class login {

 @Test
    public void login(){
     WebDriver driver = new FirefoxDriver();
     driver.get("https://erpstaging.brac.net/");

 }
}
