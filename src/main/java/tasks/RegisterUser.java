package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import userinterface.RegisterPage;

import java.util.UUID;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegisterUser implements Task {

    private final String username;
    private final String password;

    public RegisterUser(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static RegisterUser withData(String user, String pass) {
        return Tasks.instrumented(RegisterUser.class, user, pass);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String ssn = UUID.randomUUID().toString().substring(0,8);
        String phone = "09" + String.valueOf(System.nanoTime()).substring(5,13);

        actor.attemptsTo(
                Enter.theValue("Raquel").into(RegisterPage.FIRST_NAME),
                Enter.theValue("Iza").into(RegisterPage.LAST_NAME),

                Enter.theValue("Av.Prueba").into(RegisterPage.ADDRESS),
                Enter.theValue("Quito").into(RegisterPage.CITY),
                Enter.theValue("Estado").into(RegisterPage.STATE),
                Enter.theValue("17307103").into(RegisterPage.ZIP_CODE),

                Enter.theValue(phone).into(RegisterPage.PHONE),
                Enter.theValue(ssn).into(RegisterPage.SSN),

                Enter.theValue(username).into(RegisterPage.USERNAME),
                Enter.theValue(password).into(RegisterPage.PASSWORD),
                Enter.theValue(password).into(RegisterPage.CONFIRM_PASSWORD),
                Scroll.to(RegisterPage.REGISTER_BUTTON),

                WaitUntil.the(RegisterPage.REGISTER_BUTTON, isVisible())
                        .forNoMoreThan(10).seconds(),

                Click.on(RegisterPage.REGISTER_BUTTON)
        );
    }
}