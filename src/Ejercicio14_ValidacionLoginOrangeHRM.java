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

public class Ejercicio14_ValidacionLoginOrangeHRM {


    public static void capturarPantallaCompleta(WebDriver driver, String carpeta, String nombre) {
        try {
            File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta, nombre + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Captura guardada: " + destino.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error al capturar pantalla completa: " + e.getMessage());
        }
    }


    public static void capturarElemento(WebElement elemento, String carpeta, String nombre) {
        try {
            File origen = elemento.getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta, nombre + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Captura guardada: " + destino.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error al capturar el elemento '" + nombre + "': " + e.getMessage());
        }
    }

    public static void log(FileWriter logWriter, String mensaje) {
        try {
            logWriter.write(mensaje + "\n");
            logWriter.flush();
        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        }
        System.out.println(mensaje);
    }

    public static void main(String[] args) {

        // --- Rutas absolutas, basadas en el directorio donde se ejecuta el programa ---
        String baseDir = new File(".").getAbsolutePath();
        System.out.println("Directorio de ejecución actual: " + baseDir);

        File carpetaCapturas = new File("Capturas_Ej14");
        File carpetaLogs = new File("Logs");
        carpetaCapturas.mkdirs();
        carpetaLogs.mkdirs();

        System.out.println("Las capturas se guardarán en: " + carpetaCapturas.getAbsolutePath());
        System.out.println("El log se guardará en: " + carpetaLogs.getAbsolutePath());

        String carpeta = carpetaCapturas.getPath();
        File archivoLog = new File(carpetaLogs, "ejercicio14.log");

        WebDriver driver;

        try {
            driver = new ChromeDriver();
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));

        try (FileWriter logWriter = new FileWriter(archivoLog, true)) {

            log(logWriter, "=== Inicio de prueba: " + LocalDateTime.now() + " ===");
            log(logWriter, "Ejercicio 14 - Validación de elementos del login en OrangeHRM");

            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            wait.until(ExpectedConditions.presenceOfElementLocated(By.name("username")));

            capturarPantallaCompleta(driver, carpeta, "01_pantalla_login_completa");
            log(logWriter, "Pantalla de login cargada correctamente");

            try {
                WebElement logo = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.cssSelector(".orangehrm-login-logo img")));
                capturarElemento(logo, carpeta, "02_logo");
                log(logWriter, "Logo encontrado: " + (logo.isDisplayed() ? "Visible" : "No visible"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Logo no encontrado -> " + e.getMessage());
            }

            // usuario
            try {
                WebElement campoUsuario = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.name("username")));
                capturarElemento(campoUsuario, carpeta, "03_campo_usuario");
                log(logWriter, "Campo usuario encontrado: " + (campoUsuario.isDisplayed() ? "Visible" : "No visible"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Campo usuario no encontrado -> " + e.getMessage());
            }

            // contraseña
            try {
                WebElement campoPassword = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.name("password")));
                capturarElemento(campoPassword, carpeta, "04_campo_password");
                log(logWriter, "Campo contraseña encontrado: " + (campoPassword.isDisplayed() ? "Visible" : "No visible"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Campo contraseña no encontrado -> " + e.getMessage());
            }

            // Botón login
            try {
                WebElement botonLogin = wait.until(ExpectedConditions
                        .elementToBeClickable(By.cssSelector("button[type='submit']")));
                capturarElemento(botonLogin, carpeta, "05_boton_login");
                log(logWriter, "Botón Login encontrado: " + (botonLogin.isDisplayed() ? "Visible" : "No visible"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Botón Login no encontrado -> " + e.getMessage());
            }

            // recuperación de contraseña
            try {
                WebElement enlaceRecuperar = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.xpath("//p[contains(text(),'Forgot')]")));
                capturarElemento(enlaceRecuperar, carpeta, "06_enlace_recuperacion");
                log(logWriter, "Enlace de recuperación encontrado: " + (enlaceRecuperar.isDisplayed() ? "Visible" : "No visible"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Enlace de recuperación no encontrado -> " + e.getMessage());
            }

            log(logWriter, "RESULTADO: Validación de elementos del login finalizada");
            log(logWriter, "=== Fin de prueba: " + LocalDateTime.now() + " ===\n");

        } catch (IOException e) {
            System.err.println("Error de E/S al crear/escribir el log: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}