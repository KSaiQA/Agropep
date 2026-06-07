package com.testing.pepsico.elements;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebElement;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

import static com.testing.pepsico.elements.Elements.clickabilityOf;
import static java.lang.String.format;
import static java.lang.Thread.currentThread;
import static java.time.temporal.ChronoUnit.SECONDS;
import static java.util.Objects.requireNonNull;
import static org.openqa.selenium.Keys.BACK_SPACE;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

/**
 * <pre>
 *     WebOperations base class holding basic functionality for both Pages and Components, Web.
 * </pre>
 */
public abstract class WebOperations extends CommonOperations {

    protected JavascriptExecutor js = (JavascriptExecutor) getDriver();

    /**
     * Doubles clicking on an element.
     *
     * @param element the {@link WebElement}
     */
    protected void doubleClick(WebElement element) {
        String elementName = getNameForField(this, element);
        REPORTER.info(false, "Double clicking on %s", elementName);
        waitFor(elementToBeClickable(element));
        getActions().doubleClick(element).perform();
    }

    protected void moveAndClick(WebElement element) {
        String elementName = getNameForField(this, element);
        REPORTER.info(false, "Clicking on %s", elementName);
        waitFor(elementToBeClickable(element));
        getActions().moveToElement(element).click().build().perform();
    }

    /**
     * Removes focus from element via JavaScript.
     *
     * @param element element to remove focus from
     */
    protected void blur(WebElement element) {
        String elementName = getNameForField(this, element);
        REPORTER.info(false, "Removing focus from %s (via JS)", elementName);
        js.executeScript("arguments[0].blur();", element);
    }

    /**
     * Clicks on a {@link WebElement} using JavaScript (not regular WebDriver
     * click).
     * <p>
     * Waits for element to be clickable.
     *
     * @param element The {@link WebElement} to click on
     */
    protected void jsClick(WebElement element) {
        highLight(element);
        String elementName = getNameForField(this, element);
        REPORTER.info(false, "Clicking on %s (via JS)", elementName);
        waitFor(elementToBeClickable(element));
        js.executeScript("return arguments[0].click();", element);
    }

    /**
     * Types a value into an WebElement value property via JavaScript (not regular
     * WebDriver sendKeys).
     *
     * @param element WebElement to set value to
     * @param value   Value to set
     */
    protected void jsType(WebElement element, String value) {
        highLight(element);
        String elementName = getNameForField(this, element);
        REPORTER.info(false, "Typing value [%s] into %s (via JS)", value, elementName);
        js.executeScript("return arguments[0].value = arguments[1];", element, value);
    }

    /**
     * Clears a value typing a blank into a WebElement via JavaScript.
     * <p>
     * Must be used only for special cases when .clear() doesn't work.
     *
     * @param element WebElement to clear
     */
    protected void jsClear(WebElement element) {
        highLight(element);
        element.click();
        String elementName = getNameForField(this, element);
        REPORTER.info(false, "Cleaning value from %s (via JS)", elementName);
        js.executeScript("return arguments[0].value = '';", element);
    }

    /**
     * Performs a highlight over an element.
     *
     * @param element the {@link WebElement}
     */
    protected void highLight(WebElement element) {
        if (true) {
            try {
                js.executeScript("arguments[0].setAttribute('style', 'background: yellow;');",
                        element);
            } catch (Exception ignored) {
            }
        }
    }

    /**
     * Modified highlight options over an element by turning off.
     *
     * @param element the {@link WebElement}
     */
    protected void unHighLight(WebElement element) {
        if (true) {
            try {
                js.executeScript("arguments[0].setAttribute('style','border: solid 0px white');", element);
            } catch (Exception ignored) {
            }
        }
    }

    /**
     * Returns Scroller instance.
     */
    protected Scroller scrollTo() {
        return new Scroller(js);
    }


    /**
     * Overrides default click for Web based tests.
     * <p>
     * Reports action with human friendly name Waits for click-ability Scrolls
     * window to element Clicks the element
     *
     * @param element The {@link WebElement} to click on
     */
    @Override
    protected void click(WebElement element) {
        highLight(element);
        String elementName = getNameForField(this, element);
        if (!elementName.isEmpty()) {
            REPORTER.info(false, "Clicking on %s", elementName);
        }
        scrollTo().element(element);
        waitFor(clickabilityOf(element));
        element.click();

    }

    /**
     * Deletes chars from web element input.
     *
     * @param element the {@link WebElement} input
     * @param chars   the number of chars to delete
     */
    protected void clear(WebElement element, int chars) {
        for (int c = 0; c < chars; c++) {
            element.sendKeys(BACK_SPACE);
        }
    }

    /**
     * Types text in element and check that the text is totally present.
     *
     * @param element the {@link WebElement} input
     * @param text    the text
     */
    protected void typeAndCheck(WebElement element, String text) {
        highLight(element);
        waitFor(elementToBeClickable(element));
        type(element, text);
        blur(element);
        if (element.getText().isEmpty()) {
            waitFor(textToBePresentInElementValue(element, text));
        } else {
            waitFor(textToBePresentInElement(element, text));
        }
    }

    /**
     * Returns if vertical scroll is present.
     *
     * @param element to check scroll
     * @return {@code TRUE} is vertical scroll
     */
    protected boolean hasVerticalScroll(WebElement element) {
        waitFor(visibilityOf(element));
        return (boolean) js.executeScript("return arguments[0].scrollHeight > arguments[0].offsetHeight;", element);
    }

    /**
     * Returns if horizontal scroll is present.
     *
     * @param element to check scroll
     * @return {@code TRUE} is horizontal scroll
     */
    protected boolean hasHorizontalScroll(WebElement element) {
        waitFor(visibilityOf(element));
        return (boolean) js.executeScript("return arguments[0].scrollWidth > arguments[0].offsetWidth;", element);
    }

    /**
     * Performs an operation in frame
     */
    protected <K> K doInFrame(WebElement frame, Supplier<K> supplier) {
        try {
            waitFor(visibilityOf(frame));
            waitFor(frameToBeAvailableAndSwitchToIt(frame));
            return supplier.get();
        } finally {
            getDriver().switchTo().defaultContent();
        }
    }

    protected void uploadImage(String filePath, WebElement element) {
        try {
            URL image = currentThread().getContextClassLoader().getResource(filePath);
            String absolutePath = new File(requireNonNull(image).toURI()).getAbsolutePath();
            REPORTER.pass(false, "Uploading image: %s", absolutePath);
            element.sendKeys(absolutePath);
        } catch (Exception e) {
            throw new NotFoundException(
                    format("Unable to upload image: %s | Reason: %s", filePath, e.getLocalizedMessage()));
        }
    }

    /**
     * Holds the source WebElement, moves to destination and drops the element
     * there.
     *
     * @param origin      the {@link WebElement}
     * @param destination the {@link WebElement}
     */
    protected void dragAndDrop(WebElement origin, WebElement destination) {
        REPORTER.info(false, "Using drag and drop for move %s to %s", getNameForField(this, origin),
                getNameForField(this, destination));
        getActions().dragAndDrop(origin, destination).perform();
        waitFor(invisibilityOf(origin), getConfig().getTimeouts().getExplicit(), SECONDS, false);
    }

    /**
     * Switches to a specific tab. If tab is equals to 1, then switch to the default
     * content.
     *
     * @param tab the tab number
     * @return the parent window handle
     */
    protected String switchToTab(int tab) {
        if (tab > 1) {
            waitFor(numberOfWindowsToBe(tab), getConfig().getTimeouts().getExplicit(), SECONDS, false);
        }

        final AtomicInteger tabs = new AtomicInteger(0);
        String windowHandle = getDriver().getWindowHandle();
        getDriver().getWindowHandles().forEach(w -> {
            if (tabs.incrementAndGet() == tab) {
                getDriver().switchTo().window(w);
            }
        });

        return windowHandle;
    }

    /**
     * Return the value of href attribute
     *
     * @param element the {@link WebElement}
     * @return the value of href attribute
     */
    protected String getHrefAttribute(WebElement element) {
        return element.getAttribute("href");
    }

    public void uploadFile(String fileLocation) {
        try {
            setClipboardData(fileLocation);
            Robot r = new Robot();
            r.keyPress(KeyEvent.VK_CONTROL);
            r.keyPress(KeyEvent.VK_V);
            r.keyRelease(KeyEvent.VK_CONTROL);
            r.keyRelease(KeyEvent.VK_V);
            r.keyPress(KeyEvent.VK_ENTER);
            r.keyRelease(KeyEvent.VK_ENTER);
        } catch (Exception exp) {
            exp.printStackTrace();
        }
    }

    public static void setClipboardData(String string) throws InterruptedException {
        Thread.sleep(3000);
        StringSelection stringSelection = new StringSelection(string);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
    }

}