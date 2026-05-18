package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By campoUsuario    = By.name("username");
    private By campoPassword   = By.name("password");
    private By botonLogin      = By.cssSelector("button[type='submit']");
    private By mensajeError    = By.cssSelector(".oxd-alert-content-text");
    private By logotipo        = By.cssSelector(".orangehrm-login-logo");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public void escribirUsuario(String texto) {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoUsuario));
        campo.clear();
        campo.sendKeys(texto);
        System.out.println("Usuario ingresado: " + texto);
    }
    public void escribirPassword(String texto) {
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(campoPassword));
        campo.clear();
        campo.sendKeys(texto);
        System.out.println("Password ingresado: " + texto);
    }
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(botonLogin)).click();
        System.out.println("Login click realizado");
    }
    public void login(String usuario, String password) {
        escribirUsuario(usuario);
        escribirPassword(password);
        clickLogin();
    }
    public String obtenerMensajeError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).getText();
    }
    public boolean estaVisibleMensajeError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mensajeError)).isDisplayed();
    }
    public boolean estaVisibleLogotipo() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logotipo)).isDisplayed();
    }
    public String obtenerTituloPagina() {
        return driver.getTitle();
    }

    public String obtenerURL() {
        return driver.getCurrentUrl();
    }
}