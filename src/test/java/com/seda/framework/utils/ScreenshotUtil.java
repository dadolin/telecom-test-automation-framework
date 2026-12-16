package com.seda.framework.utils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil {
    public static void takeScreenshot(WebDriver driver, String fileName)
        throws IOException{

        // Screenshot al
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        Path destination = Path.of("screenshots", fileName + ".png");

        Files.createDirectories(destination.getParent());

        // Screenshot dosyasını kaydet
        Files.copy(
                screenshot.toPath(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );
    }
}
