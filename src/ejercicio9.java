//validacion de productos visibles en Automation Exercise
//abrir la seccion Products y verificar que existan productos cargados
//captura la pantalla completa de productos y minimo tres tarjetas individuales
//captura nombre, precio e imagen de un producto
//un log que indique cuantos productos fueron detectados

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

public class ejercicio9 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej9").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej9/log.txt");

            driver.manage().window().maximize();
            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("single-products")));

            //captura de pantalla - pantalla completa de productos
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej9/pantalla_productos.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            List<WebElement> productos = driver.findElements(By.className("single-products"));

            //captura individual - minimo tres tarjetas de producto
            for (int i = 0; i < 3 && i < productos.size(); i++) {
                File captura_tarjeta = productos.get(i).getScreenshotAs(OutputType.FILE);
                Files.copy(captura_tarjeta.toPath(), new File("capturas_ej9/tarjeta_" + (i + 1) + ".png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

            //tomamos el primer producto para capturar nombre, precio e imagen
            WebElement primer_producto = productos.get(0);

            WebElement nombre = primer_producto.findElement(By.tagName("p"));
            File captura_nombre = nombre.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_nombre.toPath(), new File("capturas_ej9/nombre_producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement precio = primer_producto.findElement(By.tagName("h2"));
            File captura_precio = precio.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_precio.toPath(), new File("capturas_ej9/precio_producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement imagen = primer_producto.findElement(By.tagName("img"));
            File captura_imagen = imagen.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_imagen.toPath(), new File("capturas_ej9/imagen_producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //escribiendo el log
            log.write("Productos detectados: " + productos.size() + "\n");
            log.close();

            //esperamos 10 segundos antes de finalizar para asegurar que todas las capturas se tomen bien
            Thread.sleep(10000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}