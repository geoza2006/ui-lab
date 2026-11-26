package com.example.tests;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Reference export of the Selenium IDE QP-01 customer test.
 * The .side project is the source used by selenium-side-runner.
 */
public class QP01customerTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private String pizzaName;

    @BeforeEach
    public void setUp() {
        String driverPath = System.getenv("CHROMEDRIVER");
        if (driverPath != null) {
            System.setProperty("webdriver.chrome.driver", driverPath);
        }
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void qp01Customer() {
        // Step 1
        driver.get("https://quickpizza.grafana.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1")));
        if (!driver.findElement(By.cssSelector("h1")).getText()
                .equals("Looking to break out of your pizza routine?")) {
            throw new AssertionError("Unexpected QuickPizza heading");
        }

        // Step 2
        driver.findElement(By.xpath("//label[.//span[normalize-space()='Advanced']]")).click();
        By calories = By.xpath(
                "//label[normalize-space()='Max Calories per Slice']/../input");
        wait.until(ExpectedConditions.visibilityOfElementLocated(calories));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("select")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("default-checkbox")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#pizza-name")));

        // Step 3
        pizzaName = "Lab Pizza " + java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        WebElement caloriesBox = driver.findElement(calories);
        caloriesBox.clear();
        caloriesBox.sendKeys("600");
        new Select(driver.findElement(By.cssSelector("select"))).selectByVisibleText("Knife");
        driver.findElement(By.id("default-checkbox")).click();
        WebElement nameBox = driver.findElement(By.cssSelector("input#pizza-name"));
        nameBox.clear();
        nameBox.sendKeys(pizzaName);
        if (!caloriesBox.getDomProperty("value").equals("600")) {
            throw new AssertionError("Calories were not set to 600");
        }
        if (!driver.findElement(By.id("default-checkbox")).isSelected()) {
            throw new AssertionError("Vegetarian checkbox is not selected");
        }
        if (!nameBox.getDomProperty("value").equals(pizzaName)) {
            throw new AssertionError("Pizza name was not entered");
        }

        // Step 4
        driver.findElement(By.name("pizza-please")).click();
        By nameLine = By.xpath("//p[starts-with(., 'Name:')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameLine));
        String actualName = driver.findElement(nameLine).getText();
        if (!actualName.equals("Name: " + pizzaName)) {
            throw new AssertionError("Expected Name: " + pizzaName + " but was " + actualName);
        }
        String toolLine = driver.findElement(By.xpath("//p[starts-with(., 'Tool:')]")).getText();
        if (toolLine.equals("Tool: Knife")) {
            throw new AssertionError("The recommendation used the excluded tool Knife");
        }
        String caloriesLine = driver.findElement(
                By.xpath("//p[starts-with(., 'Calories per slice:')]")).getText();
        int value = Integer.parseInt(caloriesLine.split(":")[1].trim());
        if (value > 600) {
            throw new AssertionError("Calories exceed 600: " + value);
        }

        // Step 5
        driver.findElement(By.name("rate-5")).click();
        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("rate-result")));
        if (!result.getText().equals("Please log in first.")) {
            throw new AssertionError("Unexpected rating message: " + result.getText());
        }
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
