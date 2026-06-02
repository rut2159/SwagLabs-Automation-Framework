package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automation.co.il/tutorials/selenium/demo1/indexNoID.html");
        WebElement titleElement = driver.findElement(By.tagName("h3"));
        System.out.println("הכותרת שזוהתה היא: " + titleElement.getText());
        WebElement imageElement = driver.findElement(By.cssSelector("[style*='wizard.jpg']"));
        System.out.println("האלמנט נמצא. הסטייל שלו הוא: " + imageElement.getAttribute("style"));
    }
}