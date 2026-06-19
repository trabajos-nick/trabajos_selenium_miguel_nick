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
import java.time.format.DateTimeFormatter;

public class Ejercicio17_CapturasFechaHora {

    static DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    public static File capturarPantallaCompleta(WebDriver driver, String carpeta, String nombre) {
        try {
            String fechaHora = LocalDateTime.now().format(formato);
            String nombreFinal = nombre + "_" + fechaHora;
            File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta, nombreFinal + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Captura guardada: " + destino.getAbsolutePath());
            return destino;
        } catch (IOException e) {
            System.err.println("Error al capturar pantalla: " + e.getMessage());
            return null;
        }
    }

    public static File capturarElemento(WebElement elemento, String carpeta, String nombre) {
        try {
            String fechaHora = LocalDateTime.now().format(formato);
            String nombreFinal = nombre + "_" + fechaHora;
            File origen = elemento.getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta, nombreFinal + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Captura guardada: " + destino.getAbsolutePath());
            return destino;
        } catch (IOException e) {
            System.err.println("Error al capturar el elemento '" + nombre + "': " + e.getMessage());
            return null;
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

        File carpetaCapturas = new File("Capturas_Ej17");
        File carpetaLogs = new File("Logs");
        carpetaCapturas.mkdirs();
        carpetaLogs.mkdirs();

        System.out.println("Las capturas se guardarán en: " + carpetaCapturas.getAbsolutePath());
        System.out.println("El log se guardará en: " + carpetaLogs.getAbsolutePath());

        String carpeta = carpetaCapturas.getPath();
        File archivoLog = new File(carpetaLogs, "ejercicio17.log");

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
            log(logWriter, "Ejercicio 17 - Capturas con fecha y hora en Demoblaze");

            driver.manage().window().maximize();

            // ETAPA 1 - Página de inicio
            driver.get("https://www.demoblaze.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nava")));
            File f1 = capturarPantallaCompleta(driver, carpeta, "etapa1_inicio");
            log(logWriter, "Etapa 1 capturada: Página de inicio | Ruta: "
                    + (f1 != null ? f1.getAbsolutePath() : "ERROR AL CAPTURAR"));

            // ETAPA 2 - Seleccionar producto
            try {
                wait.until(ExpectedConditions
                        .elementToBeClickable(By.xpath("//a[contains(text(),'Samsung galaxy s6')]"))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".name")));
                File f2 = capturarPantallaCompleta(driver, carpeta, "etapa2_producto");
                log(logWriter, "Etapa 2 capturada: Producto seleccionado | Ruta: "
                        + (f2 != null ? f2.getAbsolutePath() : "ERROR AL CAPTURAR"));
            } catch (Exception e) {
                log(logWriter, "ERROR en Etapa 2 (selección de producto): " + e.getMessage());
            }

            // ELEMENTO individual 1 - Nombre del producto
            try {
                WebElement nombreProducto = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.cssSelector(".name")));
                File fe1 = capturarElemento(nombreProducto, carpeta, "elem1_nombre_producto");
                log(logWriter, "Elemento 1 capturado: Nombre del producto - " + nombreProducto.getText()
                        + " | Ruta: " + (fe1 != null ? fe1.getAbsolutePath() : "ERROR AL CAPTURAR"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Elemento 1 (nombre del producto) no encontrado -> " + e.getMessage());
            }

            // ELEMENTO individual 2 - Precio
            try {
                WebElement precio = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.cssSelector(".price-container")));
                File fe2 = capturarElemento(precio, carpeta, "elem2_precio");
                log(logWriter, "Elemento 2 capturado: Precio - " + precio.getText()
                        + " | Ruta: " + (fe2 != null ? fe2.getAbsolutePath() : "ERROR AL CAPTURAR"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Elemento 2 (precio) no encontrado -> " + e.getMessage());
            }

            // ETAPA 3 - Agregar al carrito
            try {
                wait.until(ExpectedConditions
                        .elementToBeClickable(By.xpath("//a[text()='Add to cart']"))).click();
                Thread.sleep(1000); // breve espera por el alert de confirmación del sitio
                try {
                    driver.switchTo().alert().accept();
                } catch (Exception ignored) {
                    // si no aparece alert, se continúa sin problema
                }
                File f3 = capturarPantallaCompleta(driver, carpeta, "etapa3_agregar_carrito");
                log(logWriter, "Etapa 3 capturada: Producto agregado al carrito | Ruta: "
                        + (f3 != null ? f3.getAbsolutePath() : "ERROR AL CAPTURAR"));
            } catch (Exception e) {
                log(logWriter, "ERROR en Etapa 3 (agregar al carrito): " + e.getMessage());
            }

            // ETAPA 4 - Ir al carrito
            driver.get("https://www.demoblaze.com/cart.html");
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("tbodyid")));
            File f4 = capturarPantallaCompleta(driver, carpeta, "etapa4_carrito");
            log(logWriter, "Etapa 4 capturada: Vista del carrito | Ruta: "
                    + (f4 != null ? f4.getAbsolutePath() : "ERROR AL CAPTURAR"));

            // ELEMENTO individual 3 - Tabla del carrito
            try {
                WebElement tablaCarrito = wait.until(ExpectedConditions
                        .presenceOfElementLocated(By.id("tbodyid")));
                File fe3 = capturarElemento(tablaCarrito, carpeta, "elem3_tabla_carrito");
                log(logWriter, "Elemento 3 capturado: Tabla del carrito | Ruta: "
                        + (fe3 != null ? fe3.getAbsolutePath() : "ERROR AL CAPTURAR"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Elemento 3 (tabla del carrito) no encontrado -> " + e.getMessage());
            }

            // ELEMENTO individual 4 - Total
            try {
                WebElement total = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.id("totalp")));
                File fe4 = capturarElemento(total, carpeta, "elem4_total");
                log(logWriter, "Elemento 4 capturado: Total del carrito - " + total.getText()
                        + " | Ruta: " + (fe4 != null ? fe4.getAbsolutePath() : "ERROR AL CAPTURAR"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Elemento 4 (total) no encontrado -> " + e.getMessage());
            }

            // ETAPA 5 - Volver al inicio
            driver.get("https://www.demoblaze.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("navbarExample")));
            File f5 = capturarPantallaCompleta(driver, carpeta, "etapa5_regreso_inicio");
            log(logWriter, "Etapa 5 capturada: Regreso a la página de inicio | Ruta: "
                    + (f5 != null ? f5.getAbsolutePath() : "ERROR AL CAPTURAR"));

            // ELEMENTO individual 5 - Barra de navegación
            try {
                WebElement navbar = wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.id("navbarExample")));
                File fe5 = capturarElemento(navbar, carpeta, "elem5_navbar");
                log(logWriter, "Elemento 5 capturado: Barra de navegación | Ruta: "
                        + (fe5 != null ? fe5.getAbsolutePath() : "ERROR AL CAPTURAR"));
            } catch (Exception e) {
                log(logWriter, "ERROR: Elemento 5 (navbar) no encontrado -> " + e.getMessage());
            }

            log(logWriter, "RESULTADO: Todas las capturas guardadas con fecha y hora en la carpeta: "
                    + carpetaCapturas.getAbsolutePath());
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