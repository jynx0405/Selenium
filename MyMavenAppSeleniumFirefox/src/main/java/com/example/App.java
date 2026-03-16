package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class App {
    public static void main(String[] args) {

        // Set path to GeckoDriver if not in system PATH
        // System.setProperty("webdriver.gecko.driver", "path/to/geckodriver");

        WebDriver driver = new FirefoxDriver();

        try {
            // Open the URL and maximize the browser window
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // Wait for 2 seconds before interacting with the page
            Thread.sleep(2000);

            // Enter username
            driver.findElement(By.id("user-name")).sendKeys("performance_glitch_user");

            Thread.sleep(2000);

            // Enter password
            driver.findElement(By.id("password")).sendKeys("secret_sauce");

            Thread.sleep(2000);

            // Click login
            driver.findElement(By.id("login-button")).click();

            Thread.sleep(2000);

        } catch (InterruptedException e) {
            System.out.println("The thread was interrupted");
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}
