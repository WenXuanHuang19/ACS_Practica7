package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // LOCATORS
    private By encabezadoDashboard = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    private By menuLateral         = By.cssSelector(".oxd-sidepanel");
    private By nombreUsuario       = By.cssSelector(".oxd-userdropdown-name");
    private By linkMyInfo = By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name' and text()='My Info']");    private By linkAdmin           = By.xpath("//span[text()='Admin']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean estaVisibleDashboard() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(encabezadoDashboard)).isDisplayed();
    }

    public boolean estaVisibleMenuLateral() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(menuLateral)).isDisplayed();
    }

    public String obtenerNombreUsuario() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nombreUsuario)).getText();
    }

    public String obtenerTextoBreadcrumb() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(encabezadoDashboard)).getText();
    }

    public void irAMyInfo() {
        wait.until(ExpectedConditions.elementToBeClickable(linkMyInfo)).click();
        System.out.println("Navegando a My Info");
    }

    public void irAAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(linkAdmin)).click();
        System.out.println("Navegando a Admin");
    }

    public String obtenerURL() {
        return driver.getCurrentUrl();
    }
}