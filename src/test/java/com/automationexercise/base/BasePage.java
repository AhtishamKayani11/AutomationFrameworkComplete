package com.automationexercise.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage {
	
	 private ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	    protected Properties prop;

	    // --- FIX: Make these variables PUBLIC to be accessible from other packages ---
	    public static final Duration EXPLICIT_WAIT_TIMEOUT = Duration.ofSeconds(15);
	    public static final Duration IMPLICIT_WAIT_TIMEOUT = Duration.ofSeconds(10);
	    public static final Duration PAGE_LOAD_TIMEOUT = Duration.ofSeconds(30);
	    public static final Duration SCRIPT_TIMEOUT = Duration.ofSeconds(20);

	    public WebDriver getDriver() {
	        return driver.get();
	    }

	    private void loadProperties() {
	        prop = new Properties();
	        String filepath = System.getProperty("user.dir") + "/properties/Data.properties";
	        try (FileInputStream file = new FileInputStream(filepath)) {
	            prop.load(file);
	        } catch (IOException e) {
	            throw new RuntimeException("Could not load properties file: " + e.getMessage());
	        }
	    }

	    @BeforeMethod
	    public void setUp() {
	        loadProperties();
	        WebDriverManager.chromedriver().setup();
	        driver.set(new ChromeDriver());

	        // Use the centralized timeout variables
	        getDriver().manage().window().maximize();
	        getDriver().manage().timeouts().pageLoadTimeout(PAGE_LOAD_TIMEOUT);
	        getDriver().manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIMEOUT);
	        getDriver().manage().timeouts().scriptTimeout(SCRIPT_TIMEOUT);
	        
	        getDriver().get(prop.getProperty("webUrl"));
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (getDriver() != null) {
	            getDriver().quit();
	            driver.remove();
	        }
	    }

}

