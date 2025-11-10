package hooks;

import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.model.StepResult;
import io.qameta.allure.model.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.util.UUID;

public class AfterStepHooks {

    @AfterStep
    public void attachScreenshot(Scenario scenario) {
        try {
            WebDriver driver = WebDriverRunner.getWebDriver();
            if (driver instanceof TakesScreenshot) {
                byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                if (bytes != null && bytes.length > 0) {
                    AllureLifecycle lifecycle = io.qameta.allure.Allure.getLifecycle();
                    String uuid = UUID.randomUUID().toString();
                    lifecycle.startStep(uuid, new StepResult()
                            .setName("Screenshot - " + scenario.getName())
                            .setStatus(Status.PASSED));
                    lifecycle.addAttachment("Screenshot", "image/png", "png", bytes);
                    lifecycle.stopStep(uuid);
                }
            }
        } catch (Exception e) {
            System.out.println("Screenshot error: " + e);
        }
    }
}
