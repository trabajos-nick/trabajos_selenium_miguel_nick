//busqueda de productos en Automation Exercise
//buscar un producto en la selecicon de productos.
//captura de pantalla de la pagina de productos, resultado y el producto seleciconado  encontrado
//tambien captura individualmente del campo de busqueda, boton de buscar y tarjeta del producto
//un log que registre la busqueda y si encontro resultados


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

public class ejercicio2 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // BUG FIX: la carpeta de evidencias no existia, Files.copy() no la crea sola
            new File("capturas_ej2").mkdirs();

            // BUG FIX: se maximiza ANTES de navegar, para que la primera captura
            // ya muestre la pagina en pantalla completa (antes quedaba la version sin maximizar)
            driver.manage().window().maximize();
            driver.get("https://automationexercise.com/products");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));

            //captura de pantalla - pagina de productos
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej2/pagina_productos.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement bar_busqueda = driver.findElement(By.id("search_product"));
            bar_busqueda.sendKeys("blue top");

            //buscando y clicleando btn search
            WebElement btn_buscar = driver.findElement(By.id("submit_search"));
            btn_buscar.click();

            // BUG FIX: si la busqueda no arroja resultados, el elemento "single-products" nunca aparece
            // y el wait.until original lanzaba TimeoutException, tumbando el script antes de capturar
            // y antes de poder loguear "no se encontraron resultados". Ahora se espera el contenedor
            // de resultados (que SIEMPRE aparece, haya o no productos) en vez del producto especifico.
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));

            //captura de pantalla - resultado busqueda
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej2/resultado_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            List<WebElement> resultados = driver.findElements(By.className("single-products"));

            if (!resultados.isEmpty()) {
                WebElement producto = resultados.get(0);

                //captura de pantalla - producto encontrado
                File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                Files.copy(captura3.toPath(), new File("capturas_ej2/producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

                //captura de elementos individuales
                //IMPORTANTE: volvemos a buscar bar_busqueda y btn_buscar porque la pagina
                //se recargo despues del click, y las referencias viejas quedaron "stale"
                WebElement bar_busqueda_actual = driver.findElement(By.id("search_product"));
                File captura_bar_busqueda = bar_busqueda_actual.getScreenshotAs(OutputType.FILE);
                Files.copy(captura_bar_busqueda.toPath(), new File("capturas_ej2/barra_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

                WebElement btn_buscar_actual = driver.findElement(By.id("submit_search"));
                File captura_btn_busqueda = btn_buscar_actual.getScreenshotAs(OutputType.FILE);
                Files.copy(captura_btn_busqueda.toPath(), new File("capturas_ej2/btn_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

                //producto SI sigue siendo valido porque se encontro DESPUES de la recarga
                File captura_card = producto.getScreenshotAs(OutputType.FILE);
                Files.copy(captura_card.toPath(), new File("capturas_ej2/target_producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            }

            //escribiendo el log
            FileWriter log = new FileWriter("capturas_ej2/log.txt");
            log.write("Busqueda realizada: blue top\n");
            int cantidad = resultados.size();
            if (cantidad > 0) {
                log.write("Se encontraron " + cantidad + " resultados\n");
            } else {
                log.write("No se encontraron resultados de busqueda\n");
            }
            log.close();

        } finally {
            driver.quit();
        }
    }
}