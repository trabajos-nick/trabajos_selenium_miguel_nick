//consulta en Wikipedia
//buscar la palabra Selenium en Wikipedia
//captura pagina principal, resultado de busqueda y titulo del articulo
//captura individualmente barra de busqueda, boton de busqueda y titulo principal
//un log que registre la palabra buscada, la URL cargada y el resultado encontrado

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

public class ejercicio4 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej4").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej4/log.txt");

            driver.manage().window().maximize();
            driver.get("https://www.wikipedia.org");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));

            //captura de pantalla - pagina principal
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej4/pagina_principal.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement bar_busqueda = driver.findElement(By.id("searchInput"));
            bar_busqueda.sendKeys("Selenium");

            //captura individual - barra de busqueda
            File captura_barra = bar_busqueda.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_barra.toPath(), new File("capturas_ej4/barra_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement btn_buscar = driver.findElement(By.cssSelector("button[type='submit']"));

            //captura individual - boton de busqueda
            File captura_btn = btn_buscar.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_btn.toPath(), new File("capturas_ej4/btn_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            btn_buscar.click();

            //esperamos que cargue el articulo
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));

            //captura de pantalla - resultado de busqueda
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej4/resultado_busqueda.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement titulo = driver.findElement(By.id("firstHeading"));

            //captura de pantalla - titulo del articulo
            File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura3.toPath(), new File("capturas_ej4/titulo_articulo.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //captura individual - titulo principal
            File captura_titulo = titulo.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_titulo.toPath(), new File("capturas_ej4/titulo_principal.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //escribiendo el log
            log.write("Palabra buscada: Selenium\n");
            log.write("URL cargada: " + driver.getCurrentUrl() + "\n");
            log.write("Resultado encontrado: " + titulo.getText() + "\n");
            log.close();

        } finally {
            driver.quit();
        }
    }
}