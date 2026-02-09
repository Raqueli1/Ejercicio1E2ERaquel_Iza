package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import userinterface.TransferPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferMoney implements Task {

    private final String amount;

    public TransferMoney(String amount) {
        this.amount = amount;
    }

    public static TransferMoney ofAmount(String amount) {
        return Tasks.instrumented(TransferMoney.class, amount);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Ir a Transfer Funds
                Click.on(TransferPage.TRANSFER_LINK),

                // Esperar que los campos estén visibles
                WaitUntil.the(TransferPage.AMOUNT_INPUT, isVisible())
                        .forNoMoreThan(10).seconds(),

                // Seleccionar cuentas y escribir monto
                SelectFromOptions.byIndex(0).from(TransferPage.FROM_ACCOUNT_DROPDOWN),
                SelectFromOptions.byIndex(1).from(TransferPage.TO_ACCOUNT_DROPDOWN),
                Enter.theValue(amount).into(TransferPage.AMOUNT_INPUT),

                // Hacer click en Transfer
                Click.on(TransferPage.TRANSFER_BUTTON)


        );
    }
}