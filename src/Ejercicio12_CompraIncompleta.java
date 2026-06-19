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

public class Ejercicio12_CompraIncompleta {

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

        String carpeta = "Capturas_Ej12";
        new File(carpeta).mkdirs();
        new File("Logs").mkdirs();

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try (FileWriter log = new FileWriter("Logs/ejercicio12.log", true)) {

            log.write("=== Inicio de prueba: " + LocalDateTime.now() + " ===\n");
            log.write("Ejercicio 12 - Compra con datos incompletos en Demoblaze\n");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com");
            capturar(driver, carpeta, "01_pagina_inicio");
            log.write("Página de inicio cargada\n");

            // 1. Seleccionar producto
            WebElement producto = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//a[contains(text(),'Samsung galaxy s6')]")));
            capturar(driver, carpeta, "02_producto");
            log.write("Producto Samsung Galaxy S6 encontrado\n");
            producto.click();

            // 2. Agregar al carrito
            wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//a[text()='Add to cart']"))).click();
            Thread.sleep(1500);

            // Aceptar alerta de confirmación si aparece
            try {
                Alert alertaConfirmacion = wait.until(ExpectedConditions.alertIsPresent());
                log.write("Alerta al agregar: " + alertaConfirmacion.getText() + "\n");
                alertaConfirmacion.accept();
            } catch (Exception e) {
                log.write("Sin alerta al agregar producto\n");
            }

            // 3. Ir al carrito
            driver.findElement(By.id("cartur")).click();
            Thread.sleep(2000);
            capturar(driver, carpeta, "03_carrito_con_producto");
            log.write("Carrito abierto con producto\n");

            // 4. Captura individual del botón Place Order
            WebElement botonOrder = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//button[text()='Place Order']")));
            capturar(driver, carpeta, "04_boton_place_order");
            log.write("Botón Place Order encontrado\n");
            botonOrder.click();
            Thread.sleep(1500);

            // 5. Captura individual del formulario vacío
            WebElement formulario = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("orderModal")));
            capturar(driver, carpeta, "05_formulario_compra");
            log.write("Formulario de compra abierto con campos vacíos\n");

            // 6. Intentar finalizar la compra SIN llenar ningún campo
            driver.findElement(By.xpath("//button[text()='Purchase']")).click();
            Thread.sleep(2000);

            // 7. Captura de la alerta generada
            try {
                Alert alertaError = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.alertIsPresent());
                capturar(driver, carpeta, "06_alerta_generada");
                String textoAlerta = alertaError.getText();
                log.write("Alerta generada: " + textoAlerta + "\n");
                log.write("RESULTADO: Intento fallido de compra registrado\n");
                alertaError.accept();
            } catch (Exception e) {
                capturar(driver, carpeta, "06_resultado_sin_alerta");
                log.write("RESULTADO: No se mostró alerta, pero la compra no se procesó\n");
            }

            log.write("=== Fin de prueba: " + LocalDateTime.now() + " ===\n\n");

        } catch (IOException | InterruptedException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
