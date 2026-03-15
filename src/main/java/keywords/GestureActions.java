package keywords;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.io.FileHandler;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GestureActions {
    private static AndroidDriver androidDriver;

    public GestureActions(AndroidDriver driver) {
        androidDriver = driver;
    }

    public void tapElementByXpath(String xpath) {
        WebElement element = androidDriver.findElement(By.xpath(xpath));

        // get coordinate( lay toa do trung tam cua phan tu giao dien:)
        int centerX = element.getRect().getX() + (element.getRect().getWidth() / 2);
        int centerY = element.getRect().getY() + (element.getRect().getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        // Nhan xuong
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // Nha ngon tay ra
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(tap));
    }

    public void tapByCoordinates(int x, int y) {

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x,
                y
        ));

        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        // Giữ 100ms
        tap.addAction(new Pause(finger, Duration.ofMillis(100)));

        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(tap));
    }



    public void longPressElementByXpath(String xpath, long holdMs) {
        WebElement element = androidDriver.findElement(By.xpath(xpath));

        // get coordinate( lay toa do trung tam cua phan tu giao dien:)
        int centerX = element.getRect().getX() + (element.getRect().getWidth() / 2);
        int centerY = element.getRect().getY() + (element.getRect().getHeight() / 2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);

        // Nhan xuong
        longPress.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, centerY));
        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(new Pause(finger, Duration.ofMillis(holdMs)));

        // Nha ngon tay ra
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(longPress));
    }

    public void longPressByPercent(double xPercent, double yPercent, long holdMs) {

        Dimension size = androidDriver.manage().window().getSize();

        int x = (int) (size.width * xPercent);
        int y = (int) (size.height * yPercent);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);

        longPress.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x,
                y
        ));

        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(new Pause(finger, Duration.ofMillis(holdMs)));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(longPress));
    }

    public void swipeByPercent(double startXPercent, double startYPercent,
                               double endXPercent, double endYPercent, long durationMs) {

        Dimension size = androidDriver.manage().window().getSize();

        int startX = (int) (size.width * startXPercent);
        int startY = (int) (size.height * startYPercent);
        int endX = (int) (size.width * endXPercent);
        int endY = (int) (size.height * endYPercent);


        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        // Nhan xuong
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(new Pause(finger, Duration.ofMillis(100)));

        // Nha ngon tay ra
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(swipe));
    }

    public void rotateLandscape() {
        Map<String, Object> params = new HashMap<>();
        params.put("orientation", "LANDSCAPE");

        androidDriver.executeScript("mobile: setOrientation", params);
    }

    public void rotatePortrait() {
        Map<String, Object> params = new HashMap<>();
        params.put("orientation", "PORTRAIT");

        androidDriver.executeScript("mobile: setOrientation", params);
    }

    public void takeScreenshot(String fileName) throws IOException {
        File srcFile = ((TakesScreenshot) androidDriver).getScreenshotAs(OutputType.FILE);

        File folder = new File("screenshots");
        if (!folder.exists()) {
            folder.mkdir();
        }

        String timeStamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        String fullPath = folder.getAbsolutePath() + File.separator
                + fileName + "_" + timeStamp + ".png";

        FileHandler.copy(srcFile, new File(fullPath));

        System.out.println("Screenshot saved at: " + fullPath);
    }

    public void tapByPercent(double xPercent, double yPercent) {

        Dimension size = androidDriver.manage().window().getSize();

        int x = (int) (size.width * xPercent);
        int y = (int) (size.height * yPercent);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x,
                y));

        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(tap));
    }
}
