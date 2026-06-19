//agregar dos productos al carrito en Demoblaze
//seleccionar dos productos diferentes y agregarlos al carrito
//captura producto 1, producto 2, carrito con ambos productos y total
//captura individualmente cada nombre de producto y el total del carrito
//un log que registre cada producto agregado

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

public class ejercicio5 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej5").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej5/log.txt");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Samsung galaxy s6")));

            //--- producto 1 ---
            WebElement producto1 = driver.findElement(By.linkText("Samsung galaxy s6"));

            //captura individual - nombre producto 1
            File captura_nombre1 = producto1.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_nombre1.toPath(), new File("capturas_ej5/nombre_producto1.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            producto1.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart")));

            //captura de pantalla - producto 1
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej5/producto1.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            driver.findElement(By.linkText("Add to cart")).click();

            //aceptamos la alerta que confirma que el producto fue agregado
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            log.write("Producto agregado: Samsung galaxy s6\n");

            //volvemos al inicio para elegir el segundo producto
            driver.get("https://www.demoblaze.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Nokia lumia 1520")));

            //--- producto 2 ---
            WebElement producto2 = driver.findElement(By.linkText("Nokia lumia 1520"));

            //captura individual - nombre producto 2
            File captura_nombre2 = producto2.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_nombre2.toPath(), new File("capturas_ej5/nombre_producto2.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            producto2.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart")));

            //captura de pantalla - producto 2
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej5/producto2.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            driver.findElement(By.linkText("Add to cart")).click();

            //aceptamos la alerta del segundo producto
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            log.write("Producto agregado: Nokia lumia 1520\n");

            //--- carrito ---
            driver.findElement(By.id("cartur")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("totalp")));

            //captura de pantalla - carrito con ambos productos
            File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura3.toPath(), new File("capturas_ej5/carrito.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement total = driver.findElement(By.id("totalp"));

            //captura de pantalla - total
            File captura4 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura4.toPath(), new File("capturas_ej5/total.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //captura individual - total del carrito
            File captura_total = total.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_total.toPath(), new File("capturas_ej5/total_individual.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.write("Total del carrito: " + total.getText() + "\n");
            log.close();

        } finally {
            driver.quit();
        }
    }
}