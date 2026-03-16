package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class GooglePage {
    WebDriver driver;

    // Locators: Finding the search box by its name attribute
    By searchBox = By.name("q");

    // Constructor: Connects the driver from the test
    public GooglePage(WebDriver driver) {
        this.driver = driver;
    }

    // Action: Open the website
    public void goTo() {
        driver.get("https://www.google.com");
    }

    // Action: Get the page title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Action: Type into search and hit Enter
    public void searchFor(String text) {
        driver.findElement(searchBox).sendKeys(text + Keys.ENTER);
    }
}