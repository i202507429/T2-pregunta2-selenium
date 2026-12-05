package com.acmebank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.URL;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        URL resource = getClass().getClassLoader().getResource("login_acmebank.html");
        assertNotNull(resource, "No se encontró el archivo login_acmebank.html en resources");
        driver.get(resource.toExternalForm());
    }

    @Test
    void verificarCargaPagina() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }
}