//busqueda sin resultados en Automation Exercise
//buscar un producto inexistente, por ejemplo ProductoXYZ123
//captura la pantalla de busqueda y el resultado obtenido
//captura individualmente el campo de busqueda y el mensaje o zona de resultados
//un log que indique que la busqueda no devolvio coincidencias visibles

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

public class Ejercicio13_BusquedaSinResultados {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // carpeta de evidencias
            new File("capturas_ej13").mkdirs();


            FileWriter log = new FileWriter("capturas_ej13/log.txt");

            driver.manage().window().maximize();
            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));

            Thread.sleep(2500);

            //capturas de pantalla
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej13/pantalla_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement bar_busqueda = driver.findElement(By.id("search_product"));
            bar_busqueda.sendKeys("ProductoXYZ123");

            Thread.sleep(2500);

            File captura_bar = bar_busqueda.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_bar.toPath(), new File("capturas_ej13/campo_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            driver.findElement(By.id("submit_search")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));

            Thread.sleep(2500);

            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej13/resultado_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement zona_resultados = driver.findElement(By.className("features_items"));

            Thread.sleep(2500);

            //captura individual de los elementos
            File captura_zona = zona_resultados.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_zona.toPath(), new File("capturas_ej13/zona_resultados.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            List<WebElement> productos = driver.findElements(By.className("single-products"));
            if (productos.isEmpty()) {
                log.write("La busqueda no devolvio coincidencias visibles\n");
            } else {
                log.write("La busqueda devolvio " + productos.size() + " coincidencias\n");
            }
            log.close();

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}