package userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ParabankPage {

    // Registro
    public static final Target REGISTER_LINK =
            Target.the("link de registro")
                    .located(By.linkText("Register"));

    public static final Target FIRSTNAME =
            Target.the("campo firstname")
                    .located(By.id("customer.firstName"));

    public static final Target LASTNAME =
            Target.the("campo lastname")
                    .located(By.id("customer.lastName"));

    public static final Target USERNAME =
            Target.the("campo username")
                    .located(By.id("customer.username"));

    public static final Target PASSWORD =
            Target.the("campo password")
                    .located(By.id("customer.password"));

    public static final Target CONFIRM_PASSWORD =
            Target.the("campo confirm password")
                    .located(By.id("repeatedPassword"));

    public static final Target REGISTER_BUTTON =
            Target.the("botón register")
                    .located(By.xpath("//input[@value='Register']"));

    // Login
    public static final Target LOGIN_USERNAME =
            Target.the("username login")
                    .located(By.name("username"));

    public static final Target LOGIN_PASSWORD =
            Target.the("password login")
                    .located(By.name("password"));

    public static final Target LOGIN_BUTTON =
            Target.the("botón login")
                    .located(By.xpath("//input[@value='Log In']"));

    // Withdraw
    public static final Target WITHDRAW_LINK =
            Target.the("link withdraw")
                    .located(By.linkText("Withdraw Funds"));

    public static final Target AMOUNT =
            Target.the("campo amount")
                    .located(By.id("amount"));

    public static final Target WITHDRAW_BUTTON =
            Target.the("botón withdraw")
                    .located(By.xpath("//input[@value='Withdraw']"));

    // Transfer
    public static final Target TRANSFER_LINK =
            Target.the("link transfer")
                    .located(By.linkText("Transfer Funds"));

    public static final Target TRANSFER_AMOUNT =
            Target.the("campo transfer amount")
                    .located(By.id("amount"));

    public static final Target TRANSFER_BUTTON =
            Target.the("botón transfer")
                    .located(By.xpath("//input[@value='Transfer']"));
}