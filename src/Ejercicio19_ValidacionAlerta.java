import org.openqa.selenium.Alert;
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

public class Ejercicio19_ValidacionAlerta {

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

        File carpetaCapturas = new File("Capturas_Ej19");
        File carpetaLogs = new File("Logs");
        carpetaCapturas.mkdirs();
        carpetaLogs.mkdirs();

        System.out.println("Las capturas se guardarán en: " + carpetaCapturas.getAbsolutePath());
        System.out.println("El log se guardará en: " + carpetaLogs.getAbsolutePath());

        String carpeta = carpetaCapturas.getPath();
        File archivoLog = new File(carpetaLogs, "ejercicio19.log");

        WebDriver driver;
        try {
            driver = new ChromeDriver();
        } catch (Exception e) {
            System.err.println("ERROR CRÍTICO: No se pudo iniciar ChromeDriver.");
            e.printStackTrace();
            return;
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try (FileWriter logWriter = new FileWriter(archivoLog, true)) {

            log(logWriter, "=== Inicio de prueba: " + LocalDateTime.now() + " ===");
            log(logWriter, "Ejercicio 19 - Validación de alerta en Demoblaze");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com");

            // 1. Estado inicial antes de la acción
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nava")));
            capturarPantallaCompleta(driver, carpeta, "01_antes_de_la_accion");
            log(logWriter, "Estado inicial capturado antes de generar la alerta");

            // 2. Captura individual del producto que se va a seleccionar
            WebElement producto = wait.until(ExpectedConditions
                    .elementToBeClickable(By.xpath("//a[contains(text(),'Samsung galaxy s6')]")));
            capturarElemento(producto, carpeta, "02_producto_seleccionado");
            log(logWriter, "Producto encontrado: Samsung galaxy s6");
            producto.click();

            // 3. Captura individual del botón que genera la alerta
            WebElement botonAgregar = wait.until(ExpectedConditions
                    .elementToBeClickable(By.xpath("//a[text()='Add to cart']")));
            capturarElemento(botonAgregar, carpeta, "03_boton_que_genera_alerta");
            log(logWriter, "Botón 'Add to cart' encontrado y capturado");

            // 4. Hacer clic y capturar estado después del clic
            botonAgregar.click();
            capturarPantallaCompleta(driver, carpeta, "04_despues_del_clic");
            log(logWriter, "Clic en 'Add to cart' ejecutado");

            // 5. Capturar el texto de la alerta generada
            try {
                Alert alerta = wait.until(ExpectedConditions.alertIsPresent());

                String textoAlerta = alerta.getText();
                log(logWriter, "ALERTA CAPTURADA: " + textoAlerta);

                alerta.accept();
                wait.until(ExpectedConditions.not(ExpectedConditions.alertIsPresent()));
                capturarPantallaCompleta(driver, carpeta, "05_despues_de_aceptar_alerta");
                log(logWriter, "Alerta aceptada. Estado posterior capturado.");
                log(logWriter, "RESULTADO: Texto de la alerta registrado: \"" + textoAlerta + "\"");

            } catch (Exception e) {
                capturarPantallaCompleta(driver, carpeta, "05_sin_alerta_visible");
                log(logWriter, "RESULTADO: No se encontró alerta en el tiempo esperado -> " + e.getMessage());
            }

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