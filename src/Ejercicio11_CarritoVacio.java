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
import java.util.List;

public class Ejercicio11_CarritoVacio {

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

        String carpeta = "Capturas_Ej11";
        new File(carpeta).mkdirs();
        new File("Logs").mkdirs();

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try (FileWriter log = new FileWriter("Logs/ejercicio11.log", true)) {

            log.write("=== Inicio de prueba: " + LocalDateTime.now() + " ===\n");
            log.write("Ejercicio 11 - Validación de carrito vacío en Demoblaze\n");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com");

            // 1. Captura de la página inicial
            capturar(driver, carpeta, "01_pagina_inicio");
            log.write("Página de inicio de Demoblaze cargada\n");

            // 2. Captura individual del botón Cart
            WebElement botonCart = wait.until(ExpectedConditions
                .elementToBeClickable(By.id("cartur")));
            capturar(driver, carpeta, "02_boton_cart");
            log.write("Botón Cart encontrado en la barra de navegación\n");

            // 3. Clic en Cart sin haber agregado productos
            botonCart.click();
            Thread.sleep(2000);
            capturar(driver, carpeta, "03_ingreso_al_carrito");
            log.write("Ingreso al carrito sin productos agregados\n");

            // 4. Captura individual de la tabla del carrito
            WebElement tablaCarrito = wait.until(ExpectedConditions
                .presenceOfElementLocated(By.id("tbodyid")));
            capturar(driver, carpeta, "04_tabla_carrito");
            log.write("Tabla del carrito capturada\n");

            // 5. Verificar si hay productos en la tabla
            List<WebElement> filas = tablaCarrito.findElements(By.tagName("tr"));

            if (filas.isEmpty()) {
                log.write("RESULTADO: No se encontraron productos agregados - Carrito vacío\n");
            } else {
                log.write("RESULTADO: Se encontraron " + filas.size() + " producto(s) en el carrito\n");
            }

            capturar(driver, carpeta, "05_carrito_vacio");
            log.write("=== Fin de prueba: " + LocalDateTime.now() + " ===\n\n");

        } catch (IOException | InterruptedException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
