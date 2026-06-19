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

public class Ejercicio18_ReporteNavegacion {

    static DateTimeFormatter fmtHora = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void capturar(WebDriver driver, String carpeta, String nombre) {
        try {
            File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta + "/" + nombre + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error al capturar pantalla: " + e.getMessage());
        }
    }

    public static void registrarSeccion(WebDriver driver, FileWriter log, String carpeta,
            String nombreSeccion, String selectorElemento) throws IOException {
        String url  = driver.getCurrentUrl();
        String hora = LocalDateTime.now().format(fmtHora);

        capturar(driver, carpeta, "seccion_" + nombreSeccion);
        log.write("Sección: " + nombreSeccion + " | URL: " + url + " | Hora: " + hora + "\n");

        try {
            WebElement elemento = driver.findElement(By.cssSelector(selectorElemento));
            capturar(driver, carpeta, "elemento_" + nombreSeccion);
            log.write("  -> Elemento capturado: " + elemento.getTagName()
                + " | Texto: " + elemento.getText().substring(0, Math.min(40, elemento.getText().length())) + "\n");
        } catch (Exception e) {
            log.write("  -> Elemento no encontrado con selector: " + selectorElemento + "\n");
        }
    }

    public static void main(String[] args) {

        String carpeta = "Capturas_Ej18";
        new File(carpeta).mkdirs();
        new File("Logs").mkdirs();

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try (FileWriter log = new FileWriter("Logs/ejercicio18.log", true)) {

            log.write("=== Inicio de prueba: " + LocalDateTime.now() + " ===\n");
            log.write("Ejercicio 18 - Reporte de navegación completa en Demoblaze\n");

            driver.manage().window().maximize();

            // SECCIÓN 1 - Inicio
            driver.get("https://www.demoblaze.com");
            Thread.sleep(2000);
            registrarSeccion(driver, log, carpeta, "01_Inicio", ".navbar-brand");

            // SECCIÓN 2 - Teléfonos
            wait.until(ExpectedConditions
                .elementToBeClickable(By.linkText("Phones"))).click();
            Thread.sleep(2000);
            registrarSeccion(driver, log, carpeta, "02_Phones", "#tbodyid .card-title a");

            // SECCIÓN 3 - Laptops
            wait.until(ExpectedConditions
                .elementToBeClickable(By.linkText("Laptops"))).click();
            Thread.sleep(2000);
            registrarSeccion(driver, log, carpeta, "03_Laptops", "#tbodyid .card-title a");

            // SECCIÓN 4 - Monitores
            wait.until(ExpectedConditions
                .elementToBeClickable(By.linkText("Monitors"))).click();
            Thread.sleep(2000);
            registrarSeccion(driver, log, carpeta, "04_Monitors", "#tbodyid .card-title a");

            // SECCIÓN 5 - Carrito
            driver.findElement(By.id("cartur")).click();
            Thread.sleep(2000);
            registrarSeccion(driver, log, carpeta, "05_Cart", "#tbodyid");

            // SECCIÓN 6 - About Us
            driver.get("https://www.demoblaze.com");
            Thread.sleep(1000);
            driver.findElement(By.id("aboutus")).click();
            Thread.sleep(2000);
            registrarSeccion(driver, log, carpeta, "06_AboutUs", "#videoModal .modal-title");

            log.write("RESULTADO: Navegación completa registrada en 6 secciones\n");
            log.write("=== Fin de prueba: " + LocalDateTime.now() + " ===\n\n");

        } catch (IOException | InterruptedException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
