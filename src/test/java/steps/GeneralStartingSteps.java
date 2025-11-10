package steps;

import com.codeborne.selenide.Selenide;
import io.cucumber.java.en.Given;

public class GeneralStartingSteps {
    @Given("Opening the website {string}")
    public void openingTheWebsite(String url) {
        Selenide.open(url);
    }
}
