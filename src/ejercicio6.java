//formulario de contacto en Automation Exercise
//ingresar a Contact Us y diligenciar el formulario
//captura la pagina de contacto, el formulario lleno y el mensaje final
//captura individualmente los campos nombre, email, asunto, mensaje y boton enviar
//un log que registre cada campo diligenciado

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

public class ejercicio6 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej6").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej6/log.txt");

            driver.manage().window().maximize();
            driver.get("https://automationexercise.com/contact_us");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));

            //captura de pantalla - pagina de contacto
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej6/pagina_contacto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement campo_nombre = driver.findElement(By.name("name"));
            campo_nombre.sendKeys("Juan Perez");

            //captura individual - campo nombre
            File captura_nombre = campo_nombre.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_nombre.toPath(), new File("capturas_ej6/campo_nombre.png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            log.write("Campo diligenciado: nombre\n");

            WebElement campo_email = driver.findElement(By.name("email"));
            campo_email.sendKeys("juanperez@gmail.com");

            //captura individual - campo email
            File captura_email = campo_email.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_email.toPath(), new File("capturas_ej6/campo_email.png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            log.write("Campo diligenciado: email\n");

            WebElement campo_asunto = driver.findElement(By.name("subject"));
            campo_asunto.sendKeys("Consulta de prueba");

            //captura individual - campo asunto
            File captura_asunto = campo_asunto.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_asunto.toPath(), new File("capturas_ej6/campo_asunto.png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            log.write("Campo diligenciado: asunto\n");

            WebElement campo_mensaje = driver.findElement(By.name("message"));
            campo_mensaje.sendKeys("Este es un mensaje de prueba para el formulario de contacto.");

            //captura individual - campo mensaje
            File captura_mensaje = campo_mensaje.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_mensaje.toPath(), new File("capturas_ej6/campo_mensaje.png").toPath(), StandardCopyOption.REPLACE_EXISTING);
            log.write("Campo diligenciado: mensaje\n");

            //captura de pantalla - formulario lleno
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej6/formulario_lleno.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement btn_enviar = driver.findElement(By.name("submit"));

            //captura individual - boton enviar
            File captura_btn = btn_enviar.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_btn.toPath(), new File("capturas_ej6/btn_enviar.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            btn_enviar.click();

            //aceptamos la alerta de confirmacion antes de continuar
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            //esperamos el mensaje final de exito
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".status.alert-success")));

            //captura de pantalla - mensaje final
            File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura3.toPath(), new File("capturas_ej6/mensaje_final.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.write("Formulario enviado correctamente\n");
            log.close();

        } finally {
            driver.quit();
        }
    }
}