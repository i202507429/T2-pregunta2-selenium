package com.acmebank;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
    void escenario1LoginExitoso() {

        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();
        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Bienvenido, admin", mensaje.getText());
    }

    @Test
    void escenario2CredencialesInvalidas() {

        driver.findElement(By.id("username")).sendKeys("usuario_error");
        driver.findElement(By.id("password")).sendKeys("clave_incorrecta");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Credenciales inválidas", mensaje.getText());
    }

    @Test
    void escenario3CamposVacios() {

        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Todos los campos son obligatorios", mensaje.getText());
    }

    @AfterEach
    void cerrarSesion() {
        if (driver != null) {
            driver.quit();
        }
    }


}