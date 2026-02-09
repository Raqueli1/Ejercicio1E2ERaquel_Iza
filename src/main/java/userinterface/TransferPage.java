package userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransferPage {

    public static final Target TRANSFER_LINK =
            Target.the("Transfer Funds link")
                    .locatedBy("a[href*='transfer.htm']");

    public static final Target AMOUNT_INPUT =
            Target.the("Amount input")
                    .located(By.id("amount"));

    public static final Target FROM_ACCOUNT_DROPDOWN =
            Target.the("From account dropdown")
                    .located(By.id("fromAccountId"));

    public static final Target TO_ACCOUNT_DROPDOWN =
            Target.the("To account dropdown")
                    .located(By.id("toAccountId"));

    public static final Target TRANSFER_BUTTON =
            Target.the("Transfer button")
                    .located(By.xpath("//input[@value='Transfer']"));


}