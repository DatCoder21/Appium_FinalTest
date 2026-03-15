package utils;

import helpers.SystemsHelper;
import helpers.PropertiesHelper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import core.DriverManager;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static String take(String name) {
        if (DriverManager.getDriver() == null) {
            return null;
        }
        String time =
                new SimpleDateFormat("yyyyMMddHHmmss")
                        .format(new Date());

        File src = ((TakesScreenshot)
                DriverManager.getDriver())
                .getScreenshotAs(OutputType.FILE);

        String path = "screenshots/" + name + "_" + time + ".png";

        try {
            FileUtils.copyFile(src, new File(path));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return path;
    }
}