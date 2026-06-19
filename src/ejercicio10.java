//registro de usuario en Automation Exercise
//iniciar el proceso de registro de un usuario
//captura la pagina de inicio, el formulario de registro y los datos ingresados
//captura individualmente el campo nombre, campo correo y boton signup
//un log que registre el inicio del registro y los datos principales usados, sin guardar contraseñas reales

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

public class ejercicio10 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej10").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej10/log.txt");
            log.write("Inicio del proceso de registro\n");

            driver.manage().window().maximize();
            driver.get("https://automationexercise.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Signup / Login")));

            //esperamos antes de capturar para que la pagina cargue completamente
            Thread.sleep(2500);

            //captura de pantalla - pagina de inicio
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej10/pagina_inicio.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            driver.findElement(By.linkText("Signup / Login")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));

            //esperamos antes de capturar el formulario de registro
            Thread.sleep(2500);

            //captura de pantalla - formulario de registro
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej10/formulario_registro.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement campo_nombre = driver.findElement(By.name("name"));
            campo_nombre.sendKeys("Juan Perez");

            //esperamos antes de capturar el campo nombre
            Thread.sleep(2500);

            //captura individual - campo nombre
            File captura_nombre = campo_nombre.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_nombre.toPath(), new File("capturas_ej10/campo_nombre.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement campo_email = driver.findElement(By.cssSelector("input[data-qa='signup-email']"));
            campo_email.sendKeys("juanperez" + System.currentTimeMillis() + "@gmail.com");

            //esperamos antes de capturar el campo correo
            Thread.sleep(2500);

            //captura individual - campo correo
            File captura_email = campo_email.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_email.toPath(), new File("capturas_ej10/campo_email.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.write("Datos principales usados: nombre=Juan Perez, email=" + campo_email.getAttribute("value") + "\n");

            //esperamos antes de capturar los datos ingresados
            Thread.sleep(2500);

            //captura de pantalla - datos ingresados
            File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura3.toPath(), new File("capturas_ej10/datos_ingresados.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement btn_signup = driver.findElement(By.cssSelector("button[data-qa='signup-button']"));

            //esperamos antes de capturar el boton signup
            Thread.sleep(2500);

            //captura individual - boton signup
            File captura_btn = btn_signup.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_btn.toPath(), new File("capturas_ej10/btn_signup.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.close();

            //esperamos 8 segundos antes de finalizar la prueba
            Thread.sleep(8000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}