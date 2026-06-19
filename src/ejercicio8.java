//filtrado por categoria en Demoblaze
//seleccionar una categoria como Phones, Laptops o Monitors
//captura la pagina inicial, la categoria seleccionada y los productos mostrados
//captura individualmente el enlace de la categoria y una tarjeta de producto
//un log que registre la categoria seleccionada y la cantidad de productos visibles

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

public class ejercicio8 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej8").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej8/log.txt");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Laptops")));

            //captura de pantalla - pagina inicial
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej8/pagina_inicial.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement categoria = driver.findElement(By.linkText("Laptops"));

            //captura individual - enlace de la categoria
            File captura_categoria = categoria.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_categoria.toPath(), new File("capturas_ej8/enlace_categoria.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            categoria.click();

            //esperamos que carguen los productos de la categoria
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("card-title")));

            //captura de pantalla - categoria seleccionada
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej8/categoria_seleccionada.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            List<WebElement> productos = driver.findElements(By.className("card-title"));

            //captura de pantalla - productos mostrados
            File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura3.toPath(), new File("capturas_ej8/productos_mostrados.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //captura individual - una tarjeta de producto
            if (!productos.isEmpty()) {
                WebElement tarjeta = productos.get(0);
                File captura_tarjeta = tarjeta.getScreenshotAs(OutputType.FILE);
                Files.copy(captura_tarjeta.toPath(), new File("capturas_ej8/tarjeta_producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

            //escribiendo el log
            log.write("Categoria seleccionada: Laptops\n");
            log.write("Cantidad de productos visibles: " + productos.size() + "\n");
            log.close();

        } finally {
            driver.quit();
        }
    }
}