package com.example;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class No {

    public String findelementdiff(WebDriver driver) {
        WebElement element = driver.findElement(By.tagName("button"));
        return element.getText();
    }

    public List<String> finelementsdiff(WebDriver driver) {
        List<WebElement> elements = driver.findElements(By.tagName("button"));
        List<String> texts = new ArrayList<>();
        for (WebElement e : elements) {
            texts.add(e.getText());
        }
        return texts;
    }

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // Login
        driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("standard_user");
        driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Wait for inventory page to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        Diff object = new Diff();
        System.out.println("First button text: " + object.findelementdiff(driver));
        System.out.println("All button texts: " + object.finelementsdiff(driver));

        driver.quit();
    }
}
