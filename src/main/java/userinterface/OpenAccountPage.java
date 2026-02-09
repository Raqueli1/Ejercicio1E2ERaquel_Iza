package userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OpenAccountPage {

    public static final Target OPEN_ACCOUNT_LINK =
            Target.the("Open New Account link")
                    .locatedBy("a[href*='openaccount.htm']");


    public static final Target ACCOUNT_TYPE_DROPDOWN =
            Target.the("Tipo de cuenta")
                    .located(By.id("type"));

    public static final Target FROM_ACCOUNT_DROPDOWN =
            Target.the("Cuenta de origen")
                    .located(By.id("fromAccountId"));

    public static final Target OPEN_ACCOUNT_BUTTON =
            Target.the("Botón Open New Account")
                    .located(By.xpath("//input[@value='Open New Account']"));

    public static final Target VIEW_ACCOUNT =
            Target.the("Botón View New Account")
                    .located(By.xpath("//a[@id='newAccountId']"));

}

