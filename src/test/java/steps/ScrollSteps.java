package steps;

import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ScrollSteps {

    private static final String UP_BUTTON_ID = "#ak-top";

    private final SelenideElement upButton = $(UP_BUTTON_ID);

    @When("Scroll to the bottom of the page")
    public void scrollToTheBottomOfThePage() {
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    @And("Check the visibility of the up button \\(#ak-top)")
    public void checkTheVisibilityOfTheUpButtonAkTop() {
        upButton.shouldBe(visible);
    }

    @And("Click on the up button")
    public void clickOnTheUpButton() {
        upButton.click();
    }

    @Then("Checking that the page has scrolled to the top")
    public void checkingThatThePageHasScrolledToTheTop() {
        Number scrollValue = Wait().until(driver -> {
            Number yOffset = executeJavaScript("return window.pageYOffset;");
            return yOffset.doubleValue() <= 5 ? yOffset : null;
        });

        double scrollPosition = scrollValue.doubleValue();
        assertTrue(scrollPosition <= 5,
                "Scrolling of the page to the top didn't occur. Y offset: " + scrollPosition);
    }
}
