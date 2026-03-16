package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GooglePage;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void professionalLoginTest() {
        GooglePage google = new GooglePage(driver);

        google.goTo();

        String title = google.getPageTitle();
        System.out.println("Title is: " + title);

        Assert.assertTrue(title.contains("Google"), "Title verification failed!");
    }

    @Test(priority = 2)
    public void searchTest() {
        GooglePage google = new GooglePage(driver);

        google.goTo();

        // Performing the search action
        google.searchFor("Selenium WebDriver");

        // Verifying the results page title
        String newTitle = driver.getTitle();
        System.out.println("Search page title is: " + newTitle);

        Assert.assertTrue(newTitle.contains("Selenium"), "Search title verification failed!");
    }
}