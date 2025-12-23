package com.airbnb.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.*;

class AirbnbTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.airbnb.co.in/");
        Thread.sleep(2000);
        WebElement searchbar = driver.findElement(By.xpath("//div[@class='f67r5k6 atm_mk_h2mmj6 atm_wq_cs5v99 atm_vy_1osqo2v atm_jb_idpfg4 atm_ks_zryt35 f8h9euk atm_l8_115qw9y dir dir-ltr']"));
        searchbar.click();
        Thread.sleep(2000);
        WebElement searchinput=driver.findElement(By.xpath("//input[@placeholder='Search destinations']"));
        searchinput.sendKeys("Chennai");
        searchinput.sendKeys(Keys.RETURN); //Press Enter key tow
        Thread.sleep(2000);
        WebElement date = driver.findElement(By.xpath("//button[@data-state--date-string='2025-12-31']"));
        date.click();
        WebElement addguest= driver.findElement(By.xpath("//div[text()='Add guests']"));
        addguest.click();
        Thread.sleep(2000);
        WebElement guest=driver.findElement(By.xpath("//button[@aria-describedby='searchFlow-title-label-adults'][2]"));

        guest.click();
        guest.click();
        WebElement search =  driver.findElement(By.xpath("//div[@class='s1n779tz atm_26_25out6_1nos8r s1tip1vt atm_26_25out6 atm_7l_85zwdx atm_e2_fyhuej atm_vy_1wugsn5 atm_9s_1txwivl atm_fc_1h6ojuz atm_h_1h6ojuz atm_l8_19bvopo atm_cx_ftgil2 dir dir-ltr']"));
        search.click();
        Thread.sleep(2000);


        try {
            WebElement gotit = driver.findElement(By.xpath("//button[text()='Got it']"));
            gotit.click();
        } catch (NoSuchElementException e) {
            System.out.println("Got it popup not displayed");
        }

        List<WebElement> results=driver.findElements(By.xpath("//div[@class='c965t3n atm_9s_11p5wf0 atm_dz_1osqo2v dir dir-ltr']"));

        System.out.println("results: "+results.size());
       WebElement result= driver.findElement(By.xpath("//img[@class='i11046vh atm_e2_1osqo2v atm_vy_1osqo2v atm_jp_sm7xtg atm_jr_xm9jbw atm_5j_nw3v2p atm_vh_yfq0k3 dir dir-ltr'][1]"));
       Thread.sleep(2000);
       result.click();

        Set<String> name=driver.getWindowHandles();
        String currentWindow = driver.getWindowHandle();
        for(String handle:name){
            if(!currentWindow.equals(handle)){
                driver.switchTo().window(handle);
            }
        }
       WebElement productname=driver.findElement(By.xpath("//div//h1[text()='Penthouse Stay w/ Balcny & WiFi (4th flr no lift)']"));
       System.out.println(productname.getText());
       Thread.sleep(2000);

    }
}
