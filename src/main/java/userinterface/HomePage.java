package userinterface;

import net.serenitybdd.screenplay.targets.Target;

public class HomePage {

    public static final Target REGISTER_LINK =
            Target.the("Link Register")
                    .locatedBy("a[href*='register.htm']");

    public static final Target LOGOUT_LINK =
            Target.the("Logout")
                    .locatedBy("a[href*='logout.htm']");

    public static final Target ACCOUNTS_OVERVIEW =
            Target.the("Accounts Overview")
                    .locatedBy("a[href*='overview.htm']");
}