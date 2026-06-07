package com.testing.pepsico.elements;

import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.exceptions.FrameworkTimeoutException;
import com.testing.pepsico.logging.Logging;
import com.testing.pepsico.config.Config;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.FluentWait;

import javax.annotation.Nullable;
import java.time.Duration;
import java.time.temporal.TemporalUnit;
import java.util.Optional;

import static java.lang.String.format;
import static java.lang.System.currentTimeMillis;
import static java.time.temporal.ChronoUnit.SECONDS;
import static java.util.Optional.empty;

/**
 * <pre>
 *     MyFluentWait This class contains wait operations over WebDriver, so we do not need to configure/initialize everywhere.
 * </pre>
 */
public class MyFluentWait implements Logging {

	private final WebDriver driver;
	private final Config config;

	public MyFluentWait() {
		this.driver = TestContext.get().getDriver();
		this.config = TestContext.get().getConfig();
	}

	/**
	 * Invokes WebDriver's active waiting on an expected condition
	 * <p>
	 * This method was kept public since there is a chance of using this framework
	 * with Gherkin like test runners which *may* need access to wait feature from
	 * outside POMs.
	 *
	 * @param condition the {@link ExpectedCondition} to wait for. Choose from
	 *                  {@link org.openqa.selenium.support.ui.ExpectedConditions} or
	 *                  create your own.
	 * @param <K>       Generic type on which to wait
	 * @return Result from condition evaluation or a {@link TimeoutException} if
	 *         operation times out.
	 */
	public <K> Optional<K> waitFor(ExpectedCondition<K> condition) {
		return waitFor(condition, true);
	}

	public <K> Optional<K> waitFor(ExpectedCondition<K> condition, boolean shouldFail) {
		return waitFor(condition, config.getTimeouts().getExplicit(), SECONDS, shouldFail);
	}

    public <K> Optional<K> waitFor(ExpectedCondition<K> condition, long time, TemporalUnit unit, boolean shouldFail) {
        try {
        	System.out.println(condition.toString());
            K result = new FluentWait<>(driver)
                    .pollingEvery(Duration.ofMillis(TestContext.get().getConfig().getTimeouts().getPolling()))
                    .withTimeout(Duration.of(time, unit))
                    .withMessage(condition.toString())
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class)
                    .until(new ExpectedCondition<K>() {
                        final long start = currentTimeMillis();

                        @Override
                        public K apply(@Nullable WebDriver driver) {
                            if (true) {
                                long remainingTimeMs = Duration.of(time, unit).toMillis() - (currentTimeMillis() - start);
                                getLogger().info(format("Remaining time for condition: %d ms. Condition is: %s", remainingTimeMs, condition.toString()));
                            }
                            return condition.apply(driver);
                        }

                    });
            return Optional.of(result);
        } catch (TimeoutException toe) {
            if (shouldFail) {
                throw new FrameworkTimeoutException(condition.toString(), time, unit);
            }
        }
        return empty();
    }

}