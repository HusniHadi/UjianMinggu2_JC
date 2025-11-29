package com.juaracoding.swaglabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    // -----------------------------
    // TC-LOGIN-004
    // Login gagal - username & password kosong
    // -----------------------------
    @Test
    public void testLoginFailedEmptyCredentials() {

        // Kosongkan username dan password (default sudah kosong)
        driver.findElement(By.id("login-button")).click();

        // Ambil pesan error
        String errorMessage = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        // Validasi
        Assert.assertTrue(
                errorMessage.contains("Username is required"),
                "Error tidak sesuai! Pesan muncul: " + errorMessage
        );
    }

    // -----------------------------
    // TC-LOGIN-005
    // Login gagal - hanya username diisi
    // -----------------------------
    @Test
    public void testLoginFailedEmptyPassword() {

        // Isi username
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        // Password dikosongkan

        // Klik login
        driver.findElement(By.id("login-button")).click();

        // Ambil pesan error
        String errorMessage = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        // Validasi
        Assert.assertTrue(
                errorMessage.contains("Password is required"),
                "Error tidak sesuai! Pesan muncul: " + errorMessage
        );
    }
}
