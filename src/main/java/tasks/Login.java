package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;

import static  userinterface.ParabankPage.*;

public class Login implements Task {

    private final String user;
    private final String pass;

    public Login(String user, String pass) {
        this.user = user;
        this.pass = pass;
    }

    public static Login withCredentials(String user, String pass) {
        return new Login(user, pass);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Enter.theValue(user).into(LOGIN_USERNAME),
                Enter.theValue(pass).into(LOGIN_PASSWORD),
                Click.on(LOGIN_BUTTON)
        );
    }
}