package steps;

import org.junit.jupiter.api.Assertions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Selenide.$x;

public class NavigationSteps {
    private static final String SECTION_CATALOG_XPATH = "//li[@id='menu-item-46']";
    private static final String SECTION_ELECTRONICS_XPATH = "//li[@id='menu-item-47']";
    private static final String SUBSECTION_XPATH_TEMPLATE = "//a[text()='%s']";

    private final SelenideElement sectionCatalog = $x(SECTION_CATALOG_XPATH);
    private final SelenideElement sectionElectronics = $x(SECTION_ELECTRONICS_XPATH);

    @When("Hover the mouse cursor over the {string} section")
    public void hoverSection(String sectionName) {
        switch (sectionName) {
            case "Каталог" -> sectionCatalog.hover();
            case "Электроника" -> sectionElectronics.hover();
            default -> throw new IllegalArgumentException("Unknown section: " + sectionName);
        }
    }

    @And("Click on the {string} subsection")
    public void clickOnTheSubsection(String sectionLevel3) {
        $x(String.format(SUBSECTION_XPATH_TEMPLATE, sectionLevel3)).click();
    }

    @Then("Checking the page {string} title")
    public void checkingThePageTitle(String title) {
        String actualTitle = Selenide.title();
        Assertions.assertTrue(
                actualTitle.contains(title),
                "The page title doesn't contain the expected text: " + title + "\nActual: " + actualTitle
        );
    }
}
