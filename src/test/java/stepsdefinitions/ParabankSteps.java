package stepsdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.waits.WaitUntil;

import org.openqa.selenium.WebDriver;

import tasks.RegisterUser;
import tasks.TransferMoney;
import tasks.OpenAccount;

import userinterface.HomePage;
import userinterface.LoginPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ParabankSteps {

    @Managed(driver = "chrome")
    WebDriver browser;

    String user;
    String pass = "111";

    @Before
    public void setUp() {

        user = "Raquel1";

        OnStage.setTheStage(Cast.ofStandardActors());
        OnStage.theActorCalled("Raquel")
                .can(BrowseTheWeb.with(browser));
    }

    // ======================================================
    // REGISTRO
    // ======================================================
    @Given("Raquel se registra y queda logueada")
    public void registerAndStayLogged() {

        var actor = OnStage.theActorInTheSpotlight();

        actor.wasAbleTo(
                Open.url("https://parabank.parasoft.com/parabank/index.htm"),

                Click.on(HomePage.REGISTER_LINK),

                RegisterUser.withData(user, pass),

                WaitUntil.the(HomePage.LOGOUT_LINK, isVisible())
                        .forNoMoreThan(30).seconds()
        );

        System.out.println("Usuario registrado y logueado: " + user);
    }

    // ======================================================
    // ABRIR NUEVA CUENTA
    // ======================================================
    @When("abre una nueva cuenta")
    public void openAccount() {

        var actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(
                OpenAccount.now()
        );

        System.out.println("Nueva cuenta abierta");
    }

    // ======================================================
    // TRANSFERENCIA
    // ======================================================
    @When("transfiere dinero entre dos cuentas")
    public void transfer() {

        var actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(
                TransferMoney.ofAmount("100")
        );

        System.out.println("Transferencia realizada");
    }

    // ======================================================
    //LOGOUT SEGURO
    // ======================================================
    @When("cierra sesion")
    public void logout() {

        var actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(
                Click.on(HomePage.LOGOUT_LINK)

        );

        System.out.println("Logout correcto, login visible otra vez");
    }

    // ======================================================
    //LOGIN
    // ======================================================
    @When("ingresa nuevamente al sistema")
    public void loginAgain() {

        var actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(

                Enter.theValue(user).into(LoginPage.USERNAME),
                Enter.theValue(pass).into(LoginPage.PASSWORD),

                Click.on(LoginPage.BTN_LOGIN),

                WaitUntil.the(HomePage.ACCOUNTS_OVERVIEW, isVisible())
                        .forNoMoreThan(30).seconds()
        );

        System.out.println("Login correcto con: " + user);
    }

    // ======================================================
    // VALIDACIÓN FINAL
    // ======================================================
    @Then("ingreso al sistema")
    public void validateLogin() {

        var actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(
                WaitUntil.the(HomePage.ACCOUNTS_OVERVIEW, isVisible())
                        .forNoMoreThan(30).seconds()
        );

        System.out.println("Ingreso verificado con éxito");
    }

    // ======================================================
    // CERRAR NAVEGADOR
    // ======================================================
    @Then("cierra la página")
    public void closeBrowser() {

        browser.quit();
        System.out.println("Navegador cerrado");
    }
}