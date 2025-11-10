package steps;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class PlannerSteps {
    private static final String HEADING_INPUT_XPATH = "//*[@id='__layout']/div/div[2]/div[1]/div[1]/input";
    private static final String TEXTAREA_XPATH = "//*[@id='__layout']/div/div[2]/div[1]/div[2]/div[1]/textarea";
    private static final String CREATE_BUTTON_XPATH = "//*[@id='__layout']/div/div[2]/div[1]/button";
    private static final String ARTICLE_PREVIEW_SELECTOR = ".articlePreview";
    private static final String ARTICLE_TITLE_SELECTOR = ".articlePreview__title";
    private static final String ARTICLE_BUTTON_SELECTOR = ".articlePreview__button";
    private static final String SCROLL_CONTAINER_SELECTOR = "div.vb-content";
    private static final String SCROLL_JS = "arguments[0].scrollTop = arguments[0].scrollHeight;";

    private final SelenideElement heading = $x(HEADING_INPUT_XPATH);
    private final SelenideElement text = $x(TEXTAREA_XPATH);
    private final SelenideElement createNewRecordButton = $x(CREATE_BUTTON_XPATH);
    private final SelenideElement scrollContainer = $(SCROLL_CONTAINER_SELECTOR);

    private List<String> originalRecords = new ArrayList<>();
    private List<String> allRecords = new ArrayList<>();

    @When("Memorizing the original recordings")
    public void memorizingTheOriginalRecordings() {
        originalRecords.clear();

        ElementsCollection previews = $$(ARTICLE_PREVIEW_SELECTOR);

        for (SelenideElement preview : previews) {
            String title = preview.$(ARTICLE_TITLE_SELECTOR).getText().trim();
            originalRecords.add(title);
            allRecords.add(title);
        }
    }

    @And("Adding {int} new records")
    public void addingNewRecords(int countRecord) {
        for (int i = 1; i <= countRecord; i++) {
            String title = "Record " + i;
            heading.clear();
            heading.sendKeys(title);
            text.clear();
            text.sendKeys("record's text " + i);
            createNewRecordButton.click();
            allRecords.add(title);
        }
    }

    @And("Deleting the top record")
    public void deletingTheTopRecord() {
        String lastAddedTitle = allRecords.get(allRecords.size() - 1);

        SelenideElement lastRecordBlock = $$(ARTICLE_PREVIEW_SELECTOR)
                .findBy(text(lastAddedTitle));

        lastRecordBlock.hover();

        lastRecordBlock.$$(ARTICLE_BUTTON_SELECTOR).stream()
                .filter(btn -> btn.$("use").getAttribute("xlink:href") != null &&
                        btn.$("use").getAttribute("xlink:href").contains("icon_delete"))
                .findFirst()
                .orElseThrow(() -> new AssertionError("The delete button was not found inside the block"))
                .click();
    }

    @And("Scroll down the list of records")
    public void scrollDownTheListOfRecords() {
        executeJavaScript(SCROLL_JS, scrollContainer);
    }

    @Then("Checking for original records")
    public void checkingForOriginalRecords() {
        for (String originalTitle : originalRecords) {
            $$(ARTICLE_TITLE_SELECTOR)
                    .findBy(text(originalTitle))
                    .shouldBe(visible);
        }
    }
}
