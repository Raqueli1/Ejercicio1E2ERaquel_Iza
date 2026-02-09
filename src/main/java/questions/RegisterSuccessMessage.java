package questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class RegisterSuccessMessage {

    public static Question<String> text() {
        return actor -> Target.the("success message")
                .locatedBy("h1.title")
                .resolveFor(actor)
                .getText();
    }
}