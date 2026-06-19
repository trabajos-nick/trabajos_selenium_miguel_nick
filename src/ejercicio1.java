//compra basica en Demoblaze
//automatizar la compra de un producto en Demoblaze
//captura la pagina inicial, el detalle del producto, el carrito y la confirmacion de compra
//captura individualmente la tarjeta del producto y el boton Add to cart
//un log que registre minimo 8 eventos del proceso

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

public class ejercicio1 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //carpeta de evidencias
            new File("capturas_ej1").mkdirs();

            FileWriter log = new FileWriter("capturas_ej1/log.txt");
            log.write("Inicio del proceso de compra\n");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Samsung galaxy s6")));
            log.write("Pagina inicial cargada\n");

            Thread.sleep(1000);

            //capturas de pantalla
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej1/pagina_inicial.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement producto = driver.findElement(By.linkText("Samsung galaxy s6"));

            Thread.sleep(1000);

          //tarjeta del producto
            File captura_tarjeta = producto.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_tarjeta.toPath(), new File("capturas_ej1/tarjeta_producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            producto.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart")));
            log.write("Producto seleccionado: Samsung galaxy s6\n");

            Thread.sleep(1000);

            //captura de pantalla - detalle del producto
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej1/detalle_producto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement btn_add = driver.findElement(By.linkText("Add to cart"));

            //esperamos antes de capturar el boton Add to cart
            Thread.sleep(1000);

            //captura individual - boton Add to cart
            File captura_btn = btn_add.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_btn.toPath(), new File("capturas_ej1/btn_add_to_cart.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            btn_add.click();
            log.write("Clic realizado en Add to cart\n");

            //aceptamos la alerta de confirmacion
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            log.write("Producto agregado al carrito\n");

            //vamos al carrito
            driver.findElement(By.id("cartur")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
            log.write("Ingreso al carrito\n");

            //esperamos antes de capturar el carrito
            Thread.sleep(1000);

            //captura de pantalla - carrito
            File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura3.toPath(), new File("capturas_ej1/carrito.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //finalizamos la compra
            driver.findElement(By.cssSelector("button[data-target='#orderModal']")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));
            log.write("Formulario de compra abierto\n");

            driver.findElement(By.id("name")).sendKeys("Juan Perez");
            driver.findElement(By.id("country")).sendKeys("Colombia");
            driver.findElement(By.id("city")).sendKeys("Bogota");
            driver.findElement(By.id("card")).sendKeys("1234567890");
            driver.findElement(By.id("month")).sendKeys("12");
            driver.findElement(By.id("year")).sendKeys("2026");
            log.write("Formulario de compra diligenciado\n");

            driver.findElement(By.cssSelector("button[onclick='purchaseOrder()']")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".sweet-alert")));
            log.write("Compra finalizada\n");

            //esperamos antes de capturar la confirmacion de compra
            Thread.sleep(1000);

            //captura de pantalla - confirmacion de compra
            File captura4 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura4.toPath(), new File("capturas_ej1/confirmacion_compra.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.close();


        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}