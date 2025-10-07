package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FindElements {

    public void sendkeysById(String keys, WebDriver driver) {
        driver.manage().window().maximize();
        driver.findElement(By.id("userName")).sendKeys(keys);
        System.out.println("Done");
    }
    
    public void sendkeysByCssSelector(String keys, WebDriver driver) {
        driver.manage().window().maximize();
        driver.findElement(By.cssSelector("input[placeholder='Full Name']")).sendKeys(keys);
        System.out.println("Done");
    }
    
    public void sendkeysByXpath(String keys, WebDriver driver) {
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id='userName']")).sendKeys(keys);
        System.out.println("Done");
    }

    public static void main(String[] args) {

        // Setup ChromeDriver with your exact version
        WebDriver driver = new ChromeDriver();

        // Open the page once
        driver.get("https://demoqa.com/text-box");
       // driver.manage().window().maximize();

        // Create object
        FindElements object = new FindElements();

        // Send keys using different locators
        //object.sendkeysById("Shashank", driver);
        object.sendkeysByCssSelector("shivam", driver);
        object.sendkeysByXpath("vikas", driver);

        // Close the browser
        driver.quit();
    }
}
