package utilities;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String name) {
        File src = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String path = "screenshots/" + name + ".png";
        try {
            FileUtils.copyFile(src, new File(path));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return path;
    }
}
