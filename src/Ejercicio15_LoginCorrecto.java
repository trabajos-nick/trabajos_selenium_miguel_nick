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

public class Ejercicio15_LoginCorrecto {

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

        String baseDir = new File(".").getAbsolutePath();
        System.out.println("Directorio de ejecución actual: " + baseDir);

        File carpetaCapturas = new File("Capturas_Ej15");
        File carpetaLogs = new File("Logs");
        carpetaCapturas.mkdirs();
        carpetaLogs.mkdirs();

        System.out.println("Las capturas se guardarán en: " + carpetaCapturas.getAbsolutePath());
        System.out.println("El log se guardará en: " + carpetaLogs.getAbsolutePath());

        String carpeta = carpetaCapturas.getPath();
        File archivoLog = new File(carpetaLogs, "ejercicio15.log");

        String usuario = "Admin";
        String password = "admin123";

        WebDriver driver;

        try {
            driver = new ChromeDriver();
        } catch (Exception e) {
            System.err.println("ERROR CRÍTICO: No se pudo iniciar ChromeDriver.");
            System.err.println("Verifica que Google Chrome esté instalado y que la versión de Selenium "
                    + "sea 4.6 o superior (incluye Selenium Manager automático).");
            e.printStackTrace();
            return;
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try (FileWriter logWriter = new FileWriter(archivoLog, true)) {

            log(logWriter, "=== Inicio de prueba: " + LocalDateTime.now() + " ===");
            log(logWriter, "Ejercicio 15 - Inicio de sesión correcto en OrangeHRM");

            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            WebElement campoUsuario = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.name("username")));
            capturarPantallaCompleta(driver, carpeta, "01_pantalla_login");
            log(logWriter, "Pantalla de login cargada");

            campoUsuario.sendKeys(usuario);
            log(logWriter, "Usuario ingresado: " + usuario);

            WebElement campoPassword = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.name("password")));
            campoPassword.sendKeys(password);
            log(logWriter, "Contraseña ingresada (no se registra el valor en el log)");

            capturarPantallaCompleta(driver, carpeta, "02_datos_ingresados");
            log(logWriter, "Captura de datos ingresados realizada");

            try {
                WebElement botonLogin = wait.until(ExpectedConditions
                        .elementToBeClickable(By.cssSelector("button[type='submit']")));
                capturarElemento(botonLogin, carpeta, "03_boton_login");
                log(logWriter, "Botón Login encontrado - haciendo clic");
                botonLogin.click();
            } catch (Exception e) {
                log(logWriter, "ERROR: No se pudo localizar o hacer clic en el botón Login -> " + e.getMessage());
                throw e;
            }

            wait.until(ExpectedConditions.urlContains("dashboard"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".oxd-topbar-header-title")));
            capturarPantallaCompleta(driver, carpeta, "04_panel_principal");
            log(logWriter, "Autenticación exitosa - Panel principal cargado");

            try {
                WebElement tituloDashboard = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.cssSelector(".oxd-topbar-header-title")));
                capturarElemento(tituloDashboard, carpeta, "05_titulo_dashboard");
                log(logWriter, "Título del dashboard encontrado: " + tituloDashboard.getText());
            } catch (Exception e) {
                log(logWriter, "ERROR: Título del dashboard no encontrado -> " + e.getMessage());
            }

            try {
                WebElement menuLateral = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.cssSelector(".oxd-sidepanel")));
                capturarElemento(menuLateral, carpeta, "06_menu_lateral");
                log(logWriter, "Menú lateral encontrado: " + (menuLateral.isDisplayed() ? "Visible" : "No visible"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Menú lateral no encontrado -> " + e.getMessage());
            }

            log(logWriter, "RESULTADO: Autenticación exitosa y carga del panel verificada");
            log(logWriter, "=== Fin de prueba: " + LocalDateTime.now() + " ===\n");

        } catch (IOException e) {
            System.err.println("Error de E/S al crear/escribir el log: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error durante la ejecución de la prueba: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}