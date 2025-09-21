package inventeroy.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class login {

    @Test
    public void login() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://erpstaging.brac.net/");
        driver.findElement(By.id("username")).sendKeys("14498");
        driver.findElement(By.id("password")).sendKeys("abc123$");
        driver.findElement(By.id("kc-login")).click();
//        driver.navigate().refresh();
        driver.navigate().to("https://erpstaging.brac.net/inventory/");
        Thread.sleep(3000);
        driver.navigate().to("https://erpstaging.brac.net/inventory/stock-list");
        Thread.sleep(3000);
        driver.navigate().to("https://erpstaging.brac.net/inventory/stock-in-add");
        Thread.sleep(3000);
        driver.findElement(By.id("mat-radio-2-input")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("mat-radio-6-input")).click();
        //driver.quit();

    }
}
