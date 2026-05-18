package Tests;

import Base.Base;
import Pages.LoginPage;
import Pages.DashboardPage;
import Pages.MyInfoPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrangeHRMTest extends Base {

    private static final String URL_LOGIN = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private static final String USUARIO   = "Admin";
    private static final String PASSWORD  = "admin123";

    @BeforeMethod
    public void abrirPagina() {
        navigateTo(URL_LOGIN);
    }

    // TEST 1 - Login exitoso: dashboard visible
    @Test
    public void loginExitosoMuestraDashboard() {
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        System.out.println("Iniciando test: loginExitosoMuestraDashboard");

        login.login(USUARIO, PASSWORD);

        boolean visible = dashboard.estaVisibleDashboard();
        System.out.println("Dashboard visible: " + visible);

        Assert.assertTrue(visible, "El dashboard no se mostro tras el login exitoso");
        System.out.println("PASS loginExitosoMuestraDashboard");
    }

    // TEST 2 - Login fallido: mensaje de error visible
    @Test
    public void loginFallidoMuestraError() {
        LoginPage login = new LoginPage(driver);

        System.out.println("Iniciando test: loginFallidoMuestraError");

        login.login("UsuarioInvalido", "ClaveWrong");

        boolean errorVisible = login.estaVisibleMensajeError();
        System.out.println("Error visible: " + errorVisible);

        Assert.assertTrue(errorVisible, "No aparecio mensaje de error con credenciales invalidas");
        System.out.println("PASS loginFallidoMuestraError");
    }

    // TEST 3 - Mensaje de error contiene texto esperado
    @Test
    public void mensajeErrorContieneTextoEsperado() {
        LoginPage login = new LoginPage(driver);

        System.out.println("Iniciando test: mensajeErrorContieneTextoEsperado");

        login.login("wrong", "wrong");

        String mensajeError = login.obtenerMensajeError();
        System.out.println("Mensaje de error: " + mensajeError);

        Assert.assertTrue(
                mensajeError.contains("Invalid credentials"),
                "El mensaje de error no contiene el texto esperado: " + mensajeError
        );
        System.out.println("PASS mensajeErrorContieneTextoEsperado");
    }

    // TEST 4 - URL del dashboard tras login exitoso
    @Test
    public void loginExitosoRedirigeDashboard() {
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        System.out.println("Iniciando test: loginExitosoRedirigeDashboard");

        login.login(USUARIO, PASSWORD);

        String url = dashboard.obtenerURL();
        System.out.println("URL actual: " + url);

        Assert.assertTrue(url.contains("dashboard"), "La URL no contiene 'dashboard' tras el login");
        System.out.println("PASS loginExitosoRedirigeDashboard");
    }

    // TEST 5 - Nombre de usuario visible en header tras login
    @Test
    public void nombreUsuarioVisibleEnHeader() {
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        System.out.println("Iniciando test: nombreUsuarioVisibleEnHeader");

        login.login(USUARIO, PASSWORD);

        String nombre = dashboard.obtenerNombreUsuario();
        System.out.println("Nombre de usuario en header: " + nombre);

        Assert.assertFalse(nombre.isEmpty(), "El nombre de usuario en el header esta vacio");
        System.out.println("PASS nombreUsuarioVisibleEnHeader");
    }

    // TEST 6 - Navegacion a My Info: breadcrumb correcto
    @Test
    public void navegacionAMyInfoEsCorrecta() {
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        MyInfoPage myInfo = new MyInfoPage(driver);

        System.out.println("Iniciando test: navegacionAMyInfoEsCorrecta");

        login.login(USUARIO, PASSWORD);
        dashboard.irAMyInfo();

        String breadcrumb = myInfo.obtenerTextoBreadcrumb();
        System.out.println("Breadcrumb en My Info: " + breadcrumb);

        Assert.assertTrue(breadcrumb.contains("PIM"), "El breadcrumb no contiene 'PIM' al navegar a My Info, actual: " + breadcrumb);
        System.out.println("PASS navegacionAMyInfoEsCorrecta");
    }

    // TEST 7 - My Info: campo nombre esta habilitado para edicion
    @Test
    public void campoNombreEnMyInfoEstaHabilitado() {
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        MyInfoPage myInfo = new MyInfoPage(driver);

        System.out.println("Iniciando test: campoNombreEnMyInfoEstaHabilitado");

        login.login(USUARIO, PASSWORD);
        dashboard.irAMyInfo();

        boolean habilitado = myInfo.estaHabilitadoCampoNombre();
        System.out.println("Campo nombre habilitado: " + habilitado);

        Assert.assertTrue(habilitado, "El campo nombre no esta habilitado en My Info");
        System.out.println("PASS campoNombreEnMyInfoEstaHabilitado");
    }

    // TEST 8 - My Info: boton guardar es visible
    @Test
    public void botonGuardarVisibleEnMyInfo() {
        LoginPage login = new LoginPage(driver);
        DashboardPage dashboard = new DashboardPage(driver);
        MyInfoPage myInfo = new MyInfoPage(driver);

        System.out.println("Iniciando test: botonGuardarVisibleEnMyInfo");

        login.login(USUARIO, PASSWORD);
        dashboard.irAMyInfo();

        boolean visible = myInfo.estaVisibleBotonGuardar();
        System.out.println("Boton guardar visible: " + visible);

        Assert.assertTrue(visible, "El boton guardar no esta visible en My Info");
        System.out.println("PASS botonGuardarVisibleEnMyInfo");
    }
}