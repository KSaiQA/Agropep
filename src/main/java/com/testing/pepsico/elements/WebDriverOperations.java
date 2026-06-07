package com.testing.pepsico.elements;

import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.utils.Reflection;
import com.testing.pepsico.config.Config;
import com.testing.pepsico.listeners.ExtentReportSetup;
import com.testing.pepsico.logging.Logging;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.lang.reflect.Field;
import java.time.temporal.TemporalUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.TimeoutException;

import static com.testing.pepsico.elements.Elements.clickabilityOf;
import static com.testing.pepsico.elements.Elements.visibilityOf;
import static com.testing.pepsico.utils.Strings.getHumanFriendlyName;
import static java.lang.String.format;
import static java.time.temporal.ChronoUnit.SECONDS;
import static java.util.stream.Collectors.toList;
import static org.apache.commons.lang3.StringUtils.EMPTY;
import static org.apache.commons.lang3.StringUtils.SPACE;

/**
 * <pre>
 *     WebDriverOperations is a package local class contains most operation that WebDriver can perform on a WebElement (click, select, type, etc).
 *
 *     Explicit wait usage enforced.
 * </pre>
 */
abstract class WebDriverOperations implements Logging {

    protected ExtentReportSetup REPORTER = new ExtentReportSetup();

    protected WebDriver getDriver() {
        return TestContext.get().getDriver();
    }

    protected Config getConfig() {
        return TestContext.get().getConfig();
    }

    protected JavascriptExecutor js = (JavascriptExecutor) getDriver();

    /**
     * Invokes getWebDriver's active waiting on an expected condition
     * <p>
     * This method was kept public since there is a chance of using this framework
     * with Gherkin like test runners which *may* need access to wait feature from
     * outside POMs.
     *
     * @param condition the {@link ExpectedCondition} to wait for. Choose from
     *                  {@link ExpectedConditions} or create your own.
     * @param <K>       Generic type on which to wait
     * @return Result from condition evaluation or a {@link TimeoutException} if
     * operation times out.
     */
    protected <K> Optional<K> waitFor(ExpectedCondition<K> condition) {
        return waitFor(condition, true);
    }

    protected <K> Optional<K> waitFor(ExpectedCondition<K> condition, boolean shouldFail) {
        return waitFor(condition, getConfig().getTimeouts().getExplicit(), SECONDS, shouldFail);
    }

    protected <K> Optional<K> waitFor(ExpectedCondition<K> condition, long time, TemporalUnit unit,
                                      boolean shouldFail) {
        return new MyFluentWait().waitFor(condition, time, unit, shouldFail);
    }

    /**
     * Retrieves getWebDriver's low level
     * {@link org.openqa.selenium.interactions.Action} interactions API
     *
     * @return getWebDriver's low level
     * {@link org.openqa.selenium.interactions.Action} interactions API
     * instance
     */
    protected Actions getActions() {
        return new Actions(getDriver());
    }

    /**
     * Clears text from a {@link WebElement}.
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to type onto
     */
    protected void clear(WebElement element) {
        REPORTER.info(false, "Clearing field [%s]", element.toString());
        waitFor(visibilityOf(element));
        element.clear();
    }

    /**
     * Clears text from a {@link WebElement}.
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to type onto
     */
    protected String getTitle(WebElement element) {
        REPORTER.info(false, "Get Title field [%s]", element.toString());
        waitFor(visibilityOf(element));
        return getDriver().getTitle();
    }

    /**
     * Types text or {@link Keys} on a {@link WebElement}.
     * <p>
     * Waits for element to be visible.
     *
     * @param element    {@link WebElement} to type onto
     * @param text       Text or {@link Keys} to type
     * @param cleanFirst Flag denoting if field should be cleared out before typing
     *                   into it
     */
    protected void type(WebElement element, final String text, final boolean cleanFirst) {
        REPORTER.info(false, "Typing [%s] into %s %s", text.replaceAll("\\p{C}", EMPTY), getNameForField(this, element),
                EMPTY);
        waitFor(clickabilityOf(element));
        highLight(element);
        if (cleanFirst) {
            element.clear();
        }
        try{
            Thread.sleep(2000);
            element.click();
            element.sendKeys(text);
            Thread.sleep(2000);
        } catch (Exception e) {
            REPORTER.fail(false, "Typing [%s] into %s %s", text.replaceAll("\\p{C}", EMPTY), getNameForField(this, element),
                    EMPTY);
        }
        unHighLight(element);
    }

    /**
     * Types text or {@link Keys} on a {@link WebElement}.
     * <p>
     * Clears text field before typing.
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to type onto
     * @param text    Text or {@link Keys} to type
     */
    protected void type(WebElement element, String text) {
        type(element, text, true);
    }

    /**
     * Selects a text/option, value or index from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to select from
     * @param option  Text/option/value/index to select
     */
    protected void select(WebElement element, String option) {
        select(element, option, true);
    }

    /**
     * Selects a text/option, value or index from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to select from
     * @param option  Text/option/value/index to select
     */
    protected void select(WebElement element, String option, boolean waitForVisibility) {
        if (waitForVisibility) {
            waitFor(visibilityOf(element));
        }
        select(new Select(element), option);
    }

    /**
     * Selects an index from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to select from
     * @param option  Text/option/value/index to select
     */
    protected void select(WebElement element, int option) {
        select(element, option, true);
    }

    /**
     * Selects an index from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to select from
     * @param option  Text/option/value/index to select
     */
    protected void select(WebElement element, int option, boolean waitForVisibility) {
        if (waitForVisibility) {
            waitFor(visibilityOf(element));
        }
        select(new Select(element), option);
    }

    /**
     * Selects a text/option, value or index from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param select {@link Select} to select from
     * @param option Text/option/value/index to select
     */
    protected void select(Select select, String option) {
        REPORTER.info(false, "Selecting option [%s]", option);
        try {
            select.selectByVisibleText(option);
        } catch (NoSuchElementException e) {
            getLogger().error(format("%s: [%s] selection by visible text failed, re-attempting by value",
                    e.getLocalizedMessage(), option));
            select.selectByValue(option);
        }
    }

    /**
     * Selects an index from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param select {@link Select} to select from
     * @param option Text/option/value/index to select
     */
    protected void select(Select select, int option) {
        REPORTER.info(false, "Selecting option with index [%s]", String.valueOf(option));
        select.selectByIndex(option);
    }

    /**
     * Checks a {@link WebElement} representing a checkbox.
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to check
     */
    protected void check(WebElement element) {
        waitFor(clickabilityOf(element));
        if (!element.isSelected()) {
            REPORTER.info(false, "Checking [%s]", element.toString());
            element.click();
        }
    }

    /**
     * Unchecks a {@link WebElement} representing a checkbox.
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to un-check
     */
    protected void uncheck(WebElement element) {
        waitFor(clickabilityOf(element));
        if (!element.isSelected()) {
            return;
        }
        REPORTER.info(false, "Un-checking [%s]", element.toString());
        element.click();
    }

    /**
     * Clicks on a {@link WebElement}.
     * <p>
     * Waits for element to be clickable.
     *
     * @param element The {@link WebElement} to click on
     */
    protected void click(WebElement element) {
        waitFor(clickabilityOf(element));
        element.click();
    }

    /**
     * Returns the value attribute of a {@link WebElement}.
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to retrieve value from
     * @return String containing the element's value
     */
    protected String getValue(WebElement element) {
        Optional<Boolean> exists = waitFor(visibilityOf(element), false);
        if (exists.isPresent() && exists.get()) {
            return element.getAttribute("value");
        }
        return "COULD NOT BE FOUND";
    }

    /**
     * Returns the text a {@link WebElement}.
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to retrieve text from
     * @return String containing the element's text
     */
    protected String getText(WebElement element) {
        Optional<Boolean> exists = waitFor(visibilityOf(element), false);
        if (exists.isPresent() && exists.get()) {
            return element.getText();
        }
        return "COULD NOT BE FOUND";
    }

    /**
     * Returns the list texts associated with List<WebElements>
     *
     * @param elements {@link List<WebElement>} to retrieve text from
     * @return List<String> containing the elements' texts
     */
    protected List<String> getText(List<WebElement> elements) {
        List<String> texts = new ArrayList<String>();
        elements.forEach(element -> {
            texts.add(getText(element));
        });
        return texts;
    }

    /**
     * Retrieves selected text/option from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to retrieve value from
     * @return String containing the selected option/text
     */
    protected String getSelectedOption(WebElement element) {
        return getText(new Select(element).getFirstSelectedOption());
    }

    /**
     * Retrieves all selected texts/options from a {@link WebElement} (dropdown).
     * <p>
     * Waits for element to be visible.
     *
     * @param element {@link WebElement} to retrieve value from
     * @return List of strings containing the selected options/texts
     */
    protected List<String> getSelectedOptions(WebElement element) {
        waitFor(visibilityOf(element));
        return new Select(element).getAllSelectedOptions().stream().map(WebElement::getText).collect(toList());
    }

    protected String getNameForField(Object pom, WebElement element) {
        String name = getField(pom, element).map(Field::getName).orElse(EMPTY);

        if (name.isEmpty()) {
            return getNameForField(element);
        }

        return getHumanFriendlyName(name);
    }

    protected Optional<Field> getField(Object pom, WebElement element) {
        List<Field> pomFields = Reflection.getFieldsFilteringBy(pom, f -> {
            try {
                f.setAccessible(true);
                return element != null && element == f.get(pom);
            } catch (IllegalAccessException ignore) {
            } finally {
                f.setAccessible(false);
            }
            return false;
        }, true);
        return pomFields.stream().findFirst();
    }

    private String getNameForField(WebElement element) {
        String name = element.getText().isEmpty() ? element.getAttribute("value") : element.getText();
        if (name == null || name.isEmpty()) {
            String className = element.getAttribute("class");
            if (className.contains(SPACE)) {
                return className.split(" ")[0];
            }
            return className;
        }

        String humanFriendlyName = getHumanFriendlyName(name);
        return humanFriendlyName.length() > 20 ? humanFriendlyName.substring(0, 19) + "..." : humanFriendlyName;
    }

    /**
     * Performs a highlight over an element.
     *
     * @param element the {@link WebElement}
     */
    protected void highLight(WebElement element) {
        if (true) {
            try {
                js.executeScript("arguments[0].setAttribute('style', 'border: 3px solid green;');",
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

}
