package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MyInfoPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By encabezado = By.cssSelector(".oxd-topbar-header-breadcrumb h6");;
    private By campoNombre       = By.cssSelector("input[name='firstName']");
    private By campoApellido     = By.cssSelector("input[name='lastName']");
    private By tabs              = By.cssSelector(".orangehrm-tabs-item");
    private By botonGuardar      = By.cssSelector("button[type='submit']");

    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public boolean estaVisiblePagina() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(encabezado)).isDisplayed();
    }
    public String obtenerTextoBreadcrumb() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(encabezado)).getText();
    }
    public String obtenerNombreActual() {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoNombre));
        return campo.getAttribute("value");
    }
    public String obtenerApellidoActual() {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoApellido));
        return campo.getAttribute("value");
    }
    public boolean estaHabilitadoCampoNombre() {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoNombre));
        return campo.isEnabled();
    }
    public int obtenerCantidadTabs() {
        return driver.findElements(tabs).size();
    }

    public boolean estaVisibleBotonGuardar() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(botonGuardar)).isDisplayed();
    }

    public String obtenerURL() {
        return driver.getCurrentUrl();
    }
}