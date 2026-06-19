//validacion de menu principal en Demoblaze
//ingresar a Demoblaze y validar las opciones del menu superior
//captura la pagina inicial y cada menu seleccionado: Home, Contact, About us, Cart y Log in
//captura individualmente cada opcion del menu
//un log que registre cada clic realizado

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

public class ejercicio7 {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            //creamos la carpeta de evidencias
            new File("capturas_ej7").mkdirs();

            //abrimos el log desde el inicio
            FileWriter log = new FileWriter("capturas_ej7/log.txt");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nava")));

            //captura de pantalla - pagina inicial
            File captura1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura1.toPath(), new File("capturas_ej7/pagina_inicial.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //--- menu Home ---
            WebElement menu_home = driver.findElement(By.id("nava"));

            //captura individual - menu Home
            File captura_home_ind = menu_home.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_home_ind.toPath(), new File("capturas_ej7/menu_home_individual.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            menu_home.click();
            log.write("Clic realizado en menu: Home\n");

            //captura de pantalla - menu Home
            File captura_home = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura_home.toPath(), new File("capturas_ej7/menu_home.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //--- menu Contact ---
            WebElement menu_contact = driver.findElement(By.linkText("Contact"));

            //captura individual - menu Contact
            File captura_contact_ind = menu_contact.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_contact_ind.toPath(), new File("capturas_ej7/menu_contact_individual.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            menu_contact.click();
            log.write("Clic realizado en menu: Contact\n");

            //esperamos que abra el modal de contacto
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleModal")));

            //captura de pantalla - menu Contact
            File captura_contact = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura_contact.toPath(), new File("capturas_ej7/menu_contact.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //cerramos el modal de contacto
            driver.findElement(By.cssSelector("#exampleModal .close")).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("exampleModal")));

            //--- menu About us ---
            WebElement menu_about = driver.findElement(By.linkText("About us"));

            //captura individual - menu About us
            File captura_about_ind = menu_about.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_about_ind.toPath(), new File("capturas_ej7/menu_about_individual.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            menu_about.click();
            log.write("Clic realizado en menu: About us\n");

            //esperamos que abra el modal de about us (incluye un video)
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("videoModal")));

            //captura de pantalla - menu About us
            File captura_about = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura_about.toPath(), new File("capturas_ej7/menu_about.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //cerramos el modal de about us
            driver.findElement(By.cssSelector("#videoModal .close")).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("videoModal")));

            //--- menu Cart ---
            WebElement menu_cart = driver.findElement(By.id("cartur"));

            //captura individual - menu Cart
            File captura_cart_ind = menu_cart.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_cart_ind.toPath(), new File("capturas_ej7/menu_cart_individual.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            menu_cart.click();
            log.write("Clic realizado en menu: Cart\n");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

            //captura de pantalla - menu Cart
            File captura_cart = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura_cart.toPath(), new File("capturas_ej7/menu_cart.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            //--- menu Log in ---
            WebElement menu_login = driver.findElement(By.id("login2"));

            //captura individual - menu Log in
            File captura_login_ind = menu_login.getScreenshotAs(OutputType.FILE);
            Files.copy(captura_login_ind.toPath(), new File("capturas_ej7/menu_login_individual.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            menu_login.click();
            log.write("Clic realizado en menu: Log in\n");

            //esperamos que abra el modal de login
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logInModal")));

            //captura de pantalla - menu Log in
            File captura_login = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(captura_login.toPath(), new File("capturas_ej7/menu_login.png").toPath(), StandardCopyOption.REPLACE_EXISTING);

            log.close();

        } finally {
            driver.quit();
        }
    }
}