package JENKINSIND.JENKINSIND;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Automation_Demo_Site {
    WebDriver driver;

    // Locators
    By Full_Name = By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[1]/input");
    By Last_Name = By.xpath("//*[@id=\"basicBootstrapForm\"]/div[1]/div[2]/input");
    By Address = By.xpath("//*[@id=\"basicBootstrapForm\"]/div[2]/div/textarea");
    By Email_address = By.xpath("//*[@id=\"eid\"]/input");
    By Phone = By.xpath("//*[@id=\"basicBootstrapForm\"]/div[4]/div/input");
    By Gender = By.xpath("//*[@id=\"basicBootstrapForm\"]/div[5]/div/label[1]/input");
    By Language = By.id("msdd"); // Click to open language dropdown
    By Cricket = By.id("checkbox1");
    By Password=By.id("firstpassword");
    By Password2=By.id("secondpassword");
    
    
  // Fixed locator for hobby - Cricket
    By Submit = By.id("submitbtn"); // Submit button (update if different)

    // Constructor
    public Automation_Demo_Site(WebDriver driver) {
        this.driver = driver;
    }

    // Method to fill the form
    public void fillForm(String firstName, String lastName, String address, String email, String phone,String firstpassword,String secondpassword) {
        driver.findElement(Full_Name).sendKeys(firstName);
        driver.findElement(Last_Name).sendKeys(lastName);
        driver.findElement(Address).sendKeys(address);
        driver.findElement(Email_address).sendKeys(email);
        driver.findElement(Phone).sendKeys(phone);
        driver.findElement(Gender).click();
        driver.findElement(Cricket).click();
        driver.findElement(Password).sendKeys(firstpassword);
        driver.findElement(Password2).sendKeys(secondpassword);
        
        // Skipping language selection (needs separate handling as it's a custom dropdown)
    }

    // Method to click submit
    public void submitForm() {
        driver.findElement(Submit).click();
    }
}
