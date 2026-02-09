package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;

import net.serenitybdd.screenplay.waits.WaitUntil;
import userinterface.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginUser implements Task {

    private final String user;
    private final String pass;

    public LoginUser(String user, String pass) {
        this.user = user;
        this.pass = pass;
    }

    public static LoginUser withCredentials(String user, String pass) {
        return instrumented(LoginUser.class, user, pass);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                // ✅ Esperar que aparezca el campo username
                WaitUntil.the(LoginPage.USERNAME, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(user).into(LoginPage.USERNAME),
                Enter.theValue(pass).into(LoginPage.PASSWORD),

                Click.on(LoginPage.BTN_LOGIN)
        );

        System.out.println("🔑 Login ejecutado correctamente");
    }
}