package runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/parabank.feature",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        glue = "stepsdefinitions"
)
public class ParabankRunner {
}





