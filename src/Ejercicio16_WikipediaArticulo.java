import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class Ejercicio16_WikipediaArticulo {

    public static void capturarPantallaCompleta(WebDriver driver, String carpeta, String nombre) {
        try {
            File origen = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta, nombre + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Captura guardada: " + destino.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error al capturar pantalla completa: " + e.getMessage());
        }
    }

    public static void capturarElemento(WebElement elemento, String carpeta, String nombre) {
        try {
            File origen = elemento.getScreenshotAs(OutputType.FILE);
            File destino = new File(carpeta, nombre + ".png");
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Captura guardada: " + destino.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error al capturar el elemento '" + nombre + "': " + e.getMessage());
        }
    }

    public static void log(FileWriter logWriter, String mensaje) {
        try {
            logWriter.write(mensaje + "\n");
            logWriter.flush();
        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        }
        System.out.println(mensaje);
    }

    public static void main(String[] args) {

        String baseDir = new File(".").getAbsolutePath();
        System.out.println("Directorio de ejecución actual: " + baseDir);

        File carpetaCapturas = new File("Capturas_Ej16");
        File carpetaLogs = new File("Logs");
        carpetaCapturas.mkdirs();
        carpetaLogs.mkdirs();

        System.out.println("Las capturas se guardarán en: " + carpetaCapturas.getAbsolutePath());
        System.out.println("El log se guardará en: " + carpetaLogs.getAbsolutePath());

        String carpeta = carpetaCapturas.getPath();
        File archivoLog = new File(carpetaLogs, "ejercicio16.log");

        String tema = "Pruebas de software";

        WebDriver driver;
        try {
            driver = new ChromeDriver();
        } catch (Exception e) {
            System.err.println("ERROR CRÍTICO: No se pudo iniciar ChromeDriver.");
            e.printStackTrace();
            return;
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try (FileWriter logWriter = new FileWriter(archivoLog, true)) {

            log(logWriter, "=== Inicio de prueba: " + LocalDateTime.now() + " ===");
            log(logWriter, "Ejercicio 16 - Validación de título de artículo en Wikipedia");
            log(logWriter, "Tema consultado: " + tema);

            driver.manage().window().maximize();
            driver.get("https://es.wikipedia.org");

            WebElement campoBusqueda = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.name("search")));
            capturarPantallaCompleta(driver, carpeta, "01_pagina_inicio_wikipedia");
            log(logWriter, "Página de inicio de Wikipedia cargada");

            campoBusqueda.sendKeys(tema);
            capturarElemento(campoBusqueda, carpeta, "02_campo_busqueda");
            campoBusqueda.submit();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
            capturarPantallaCompleta(driver, carpeta, "03_resultado_busqueda");
            log(logWriter, "Búsqueda ejecutada para: " + tema);

            WebElement titulo = wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.id("firstHeading")));
            capturarElemento(titulo, carpeta, "04_titulo_articulo");
            log(logWriter, "Título obtenido: " + titulo.getText());

            try {
                List<WebElement> parrafos = wait.until(ExpectedConditions
                        .presenceOfAllElementsLocatedBy(
                                By.cssSelector("#mw-content-text .mw-parser-output p")));

                WebElement primerParrafo = null;
                for (WebElement p : parrafos) {
                    String texto = p.getText().trim();
                    if (texto.isEmpty()) {
                        continue;
                    }
                    boolean dentroDeTabla = !p.findElements(By.xpath("ancestor::table")).isEmpty();
                    if (dentroDeTabla) {
                        continue;
                    }
                    primerParrafo = p;
                    break;
                }

                if (primerParrafo != null) {
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].scrollIntoView({block:'center'});", primerParrafo);
                    capturarElemento(primerParrafo, carpeta, "05_primer_parrafo");
                    String textoPrimer = primerParrafo.getText();
                    log(logWriter, "Primer párrafo (primeros 100 chars): "
                            + textoPrimer.substring(0, Math.min(100, textoPrimer.length())));
                } else {
                    log(logWriter, "ERROR: No se encontró un primer párrafo con contenido");
                }
            } catch (Exception e) {
                log(logWriter, "ERROR: Primer párrafo no encontrado -> " + e.getMessage());
            }

            try {
                List<WebElement> tablaLateral = driver.findElements(By.cssSelector(".infobox"));
                if (!tablaLateral.isEmpty()) {
                    capturarElemento(tablaLateral.get(0), carpeta, "06_tabla_lateral");
                    log(logWriter, "Tabla lateral (infobox) encontrada y capturada");
                } else {
                    log(logWriter, "Tabla lateral no presente en este artículo");
                }
            } catch (Exception e) {
                log(logWriter, "ERROR al buscar tabla lateral -> " + e.getMessage());
            }

            log(logWriter, "RESULTADO: Tema consultado: " + tema
                    + " | Título obtenido: " + titulo.getText());
            log(logWriter, "=== Fin de prueba: " + LocalDateTime.now() + " ===\n");

        } catch (IOException e) {
            System.err.println("Error de E/S al crear/escribir el log: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error durante la ejecución de la prueba: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}