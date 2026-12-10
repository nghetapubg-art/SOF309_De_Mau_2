package vn.sof309.demau2.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Registers a new Toolshop account and signs in with that account. */
public class RegisterLoginAutomation {
    private static final String BASE_URL = "https://practicesoftwaretesting.com";

    public static void main(String[] args) {
        String email = required("PST_EMAIL");
        String password = required("PST_PASSWORD");
        String firstName = valueOrDefault("PST_FIRST_NAME", "Test");
        String lastName = valueOrDefault("PST_LAST_NAME", "Student");

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            register(driver, wait, firstName, lastName, email, password);
            login(driver, wait, email, password);
            System.out.println("Đăng ký và đăng nhập thành công với: " + email);
        } finally {
            driver.quit();
        }
    }

    private static void register(WebDriver driver, WebDriverWait wait,
                                 String firstName, String lastName,
                                 String email, String password) {
        driver.get(BASE_URL + "/auth/register");
        fillByPlaceholder(driver, wait, "First name", firstName);
        fillByPlaceholder(driver, wait, "Your last name", lastName);
        fillByPlaceholder(driver, wait, "YYYY-MM-DD", "1998-05-20");
        fillByPlaceholder(driver, wait, "Your Postcode", "10001");
        fillByPlaceholder(driver, wait, "e.g. 42", "42");
        fillByPlaceholder(driver, wait, "Your Street", "Main Street");
        fillByPlaceholder(driver, wait, "Your City", "New York");
        fillByPlaceholder(driver, wait, "Your State", "NY");
        fillByPlaceholder(driver, wait, "Your phone", "2125550123");
        fillByPlaceholder(driver, wait, "Your email", email);
        fillByPlaceholder(driver, wait, "Your password", password);

        WebElement country = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("select")
        ));
        Select countrySelect = new Select(country);
        if (countrySelect.getOptions().size() > 1) {
            countrySelect.selectByIndex(1);
        }

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(normalize-space(.), 'Register')] | //input[@type='submit']")
        )).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("login"),
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'success') or contains(., 'registered')]")
                )
        ));
    }

    private static void login(WebDriver driver, WebDriverWait wait,
                              String email, String password) {
        driver.get(BASE_URL + "/auth/login");
        fillByPlaceholder(driver, wait, "Your email", email);
        fillByPlaceholder(driver, wait, "Your password", password);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(normalize-space(.), 'Login')] | //input[@type='submit']")
        )).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlToBe(BASE_URL + "/"),
                ExpectedConditions.urlContains("account"),
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(., 'My account') or contains(., 'Sign out')]")
                )
        ));
    }

    private static void fillByPlaceholder(WebDriver driver, WebDriverWait wait,
                                          String placeholderPart, String value) {
        By locator = By.xpath("//input[contains(@placeholder, '" + placeholderPart + "')]");
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        input.clear();
        input.sendKeys(value);
    }

    private static String required(String key) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Cần đặt biến môi trường " + key);
        }
        return value;
    }

    private static String valueOrDefault(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
