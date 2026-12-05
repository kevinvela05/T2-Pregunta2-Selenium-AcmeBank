package org.example;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class LoginAcmeBankTest {

    static WebDriver driver;

    @BeforeAll
    static void configurarDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(new File("login_acmebank.html").getAbsoluteFile().toURI().toString());
    }

    @Test
    @Order(0)
    void paginaCargada() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }

    @Test
    @Order(1)
    void escenario1_loginExitoso() {
        driver.navigate().refresh();
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();
        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertTrue(mensaje.contains("Bienvenido, admin"));
    }

    @Test
    @Order(2)
    void escenario2_credencialesInvalidas() {
        driver.navigate().refresh();
        driver.findElement(By.id("username")).sendKeys("usuarioIncorrecto");
        driver.findElement(By.id("password")).sendKeys("claveIncorrecta");
        driver.findElement(By.id("loginBtn")).click();
        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertTrue(mensaje.contains("Credenciales inválidas"));
    }

    @Test
    @Order(3)
    void escenario3_camposVacios() {
        driver.navigate().refresh();
        driver.findElement(By.id("loginBtn")).click();
        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertTrue(mensaje.contains("Todos los campos son obligatorios"));
    }

    @AfterAll
    static void cerrarSesion() {
        driver.quit();
    }

}