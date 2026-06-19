//validacion de login incorrecto en OrangeHRM
//ingresar credenciales incorrectas en OrangeHRM Demo
//captura pantalla inicial del login, formulario diligenciado y mensaje de error
//captura individualmente campo usuario, campo contraseña, boton login y mensaje de error
//un log que registre inicio, ingreso de datos, intento de login y error mostrado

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

public class ejercicio3 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej3").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej3/log.txt");
            log.write("Inicio del proceso de login\n");

            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

            //captura de pantalla - pantalla inicial del login
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej3/pantalla_login.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement campo_usuario = driver.findElement(By.name("username"));
            campo_usuario.sendKeys("usuarioIncorrecto");

            //captura individual - campo usuario
            File captura_usuario = campo_usuario.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_usuario.toPath(), new File("capturas_ej3/campo_usuario.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement campo_password = driver.findElement(By.name("password"));
            campo_password.sendKeys("claveIncorrecta");

            //captura individual - campo contraseña
            File captura_password = campo_password.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_password.toPath(), new File("capturas_ej3/campo_password.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.write("Datos ingresados: usuario y contraseña incorrectos\n");

            //captura de pantalla - formulario diligenciado
            File captura2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura2.toPath(), new File("capturas_ej3/formulario_lleno.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            WebElement btn_login = driver.findElement(By.cssSelector("button[type='submit']"));

            //captura individual - boton login
            File captura_btn = btn_login.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_btn.toPath(), new File("capturas_ej3/btn_login.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            btn_login.click();
            log.write("Intento de login realizado\n");

            //esperamos el mensaje de error
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-alert-content-text")));
            WebElement mensaje_error = driver.findElement(By.className("oxd-alert-content-text"));

            //captura de pantalla - mensaje de error
            File captura3 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura3.toPath(), new File("capturas_ej3/mensaje_error.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //captura individual - mensaje de error
            File captura_error = mensaje_error.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_error.toPath(), new File("capturas_ej3/error_individual.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.write("Error mostrado: " + mensaje_error.getText() + "\n");
            log.close();

        } finally {
            driver.quit();
        }
    }
}