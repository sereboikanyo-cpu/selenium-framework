package com.testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class loginToNdosiWebsite {

  WebDriver driver;

  @Test
  public void loginWithValidDetails() {
    driver = new ChromeDriver();
    driver.get("https://ndosisimplifiedautomation.vercel.app/");
    driver.manage().window().maximize();

    driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button")).click();
    driver.findElement(By.id("login-email")).sendKeys("azania@gmail.com");
    driver.findElement(By.id("login-password")).sendKeys("Newlands@12345");
    driver.findElement(By.id("login-submit")).click();
    
  }

}
