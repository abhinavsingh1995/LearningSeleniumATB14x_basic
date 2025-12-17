package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstSeleniumTest {
    public static void main(String[] args) {

        // Start browser
        WebDriver driver = new ChromeDriver();

        // Open a website
        driver.get("https://google.com");

        // Print title
        System.out.println(driver.getTitle());

        // Close browser
        driver.quit();
    }
}
