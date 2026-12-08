import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotIfFailures implements AfterTestExecutionCallback {
    @Override
    public void afterTestExecution(ExtensionContext ctx) throws Exception {
        if (ctx.getExecutionException().isEmpty()) {
            return;
        }

        Object test = ctx.getRequiredTestInstance();
        WebDriver driver = (WebDriver) test.getClass().getDeclaredField("driver").get(test);
        byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Files.createDirectories(Path.of("screenshots"));
        Files.write(Path.of("screenshots", ctx.getDisplayName().replaceAll("\\W+", "_") + ".png"), png);
    }
}
