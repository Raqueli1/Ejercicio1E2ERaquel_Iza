package userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target USERNAME =
            Target.the("Campo username")
                    .locatedBy("//input[@name='username']");


    public static final Target PASSWORD =
            Target.the("Campo password")
                    .locatedBy("//input[@name='password']");


    public static final Target BTN_LOGIN =
            Target.the("Botón login")
                    .locatedBy("//input[@value='Log In']");
}