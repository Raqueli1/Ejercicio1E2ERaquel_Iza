package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import net.serenitybdd.screenplay.waits.WaitUntil;
import userinterface.OpenAccountPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenAccount implements Task {

    public static OpenAccount now() {
        return Tasks.instrumented(OpenAccount.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                Click.on(OpenAccountPage.OPEN_ACCOUNT_LINK),

                WaitUntil.the(OpenAccountPage.ACCOUNT_TYPE_DROPDOWN, isVisible())
                        .forNoMoreThan(10).seconds(),

                WaitUntil.the(OpenAccountPage.FROM_ACCOUNT_DROPDOWN, isVisible())
                        .forNoMoreThan(10).seconds(),

                SelectFromOptions.byIndex(0)
                        .from(OpenAccountPage.FROM_ACCOUNT_DROPDOWN),

                // Clic en el botón "Open New Account"
                Click.on(OpenAccountPage.OPEN_ACCOUNT_BUTTON),

                // Esperar y luego click en View Account
                WaitUntil.the(OpenAccountPage.VIEW_ACCOUNT, isVisible())
                        .forNoMoreThan(20).seconds(),
                Click.on(OpenAccountPage.VIEW_ACCOUNT)
        );
    }
}