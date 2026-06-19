import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;

public class Ejercicio10_RegistroUsuario {

    public static void capturar(WebDriver driver, String carpeta, String nombre) {
        try {
            File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta + "/" + nombre + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error al capturar pantalla: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Crear carpetas de evidencias
        String carpeta = "Capturas_Ej10";
        new File(carpeta).mkdirs();
        new File("Logs").mkdirs();

        // Datos de prueba
        String nombre = "UsuarioPrueba";
        String correo = "usuarioprueba@correofalso.com";

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try (FileWriter log = new FileWriter("Logs/ejercicio10.log", true)) {

            log.write("=== Inicio de prueba: " + LocalDateTime.now() + " ===\n");
            log.write("Ejercicio 10 - Registro de usuario en Automation Exercise\n");

            driver.manage().window().maximize();
            driver.get("https://automationexercise.com");

            // 1. Captura de la página de inicio
            capturar(driver, carpeta, "01_pagina_inicio");
            log.write("Página de inicio cargada\n");

            // 2. Clic en Signup / Login
            WebElement botonSignup = wait.until(ExpectedConditions
                .elementToBeClickable(By.linkText("Signup / Login")));
            botonSignup.click();

            capturar(driver, carpeta, "02_formulario_registro");
            log.write("Formulario de registro visible\n");

            // 3. Captura individual del campo nombre
            WebElement campoNombre = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.cssSelector("input[data-qa='signup-name']")));
            capturar(driver, carpeta, "03_campo_nombre");
            log.write("Campo nombre encontrado\n");

            campoNombre.sendKeys(nombre);

            // 4. Captura individual del campo correo
            WebElement campoCorreo = driver.findElement(
                By.cssSelector("input[data-qa='signup-email']"));
            capturar(driver, carpeta, "04_campo_correo");
            log.write("Campo correo encontrado\n");

            campoCorreo.sendKeys(correo);

            // 5. Captura individual del botón Signup
            WebElement botonEnviar = driver.findElement(
                By.cssSelector("button[data-qa='signup-button']"));
            capturar(driver, carpeta, "05_boton_signup");
            log.write("Botón Signup encontrado\n");

            // 6. Captura final con datos ya ingresados
            capturar(driver, carpeta, "06_datos_ingresados");
            log.write("Datos ingresados - Nombre: " + nombre + " | Correo: " + correo + "\n");
            log.write("Contraseña: no se registra por seguridad\n");
            log.write("=== Fin de prueba: " + LocalDateTime.now() + " ===\n\n");

        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
