package com.testing.pepsico.elements;

import com.testing.pepsico.utils.Fluent;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import org.openqa.selenium.*;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedCondition;

import javax.annotation.Nullable;
import java.util.List;

import static java.lang.String.format;
import static java.util.stream.Collectors.joining;

/**
 * <pre>
 *     Elements supports for custom explicit wait implementations.
 * </pre>
 */
public final class Elements {

	private Elements() {
	}

	public static <T> boolean isEmpty(List<T> list) {
		return list != null && list.isEmpty();
	}

	public static <T extends WebElement> boolean isStale(final T element) {
		return Fluent.doWithTryCatch(() -> element.getTagName().isEmpty(), true); // Should return false always unless stalled
	}

	public static <T extends WebElement> boolean hasSize(final T e) {
		return Fluent.doWithTryCatch(() -> e.getSize().height > 0 && e.getSize().width > 0, false);
	}

	public static <T extends WebElement> boolean isVisible(final T e) {
		return Fluent.doWithTryCatch(e::isDisplayed, false);
	}

	private static <T extends WebElement> boolean isInvisible(final T e) {
		return Fluent.doWithTryCatch(() -> {
			boolean visible = e.isDisplayed();
			return !visible;
		}, true);
	}

	public static <T extends WebElement> boolean isEnabled(final T e) {
		return Fluent.doWithTryCatch(e::isEnabled, false);
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> clickabilityOf(final T e) {
		return new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver webDriver) {
				return isEnabled(e) && isVisible(e);
			}

			@Override
			public String toString() {
				return format("clickable state of element [%s]", e.toString());
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> visibilityOf(final T e) {
		return new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver webDriver) {
				return isVisible(e);
			}

			@Override
			public String toString() {
				return format("visibility of element [%s]", e.toString());
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> invisibilityOf(final T e) {
		return new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver webDriver) {
				return isInvisible(e);
			}

			@Override
			public String toString() {
				return format("invisibility of element [%s]", e.toString());
			}
		};
	}

	private static <T extends WebElement> String getElementsAsString(final List<T> elements) {
		return elements == null ? "[null list]"
				: isEmpty(elements) ? "[empty list]"
						: "\n" + elements.stream().map(Object::toString).collect(joining("\n"));
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> visibilityOfAll(final List<T> elements) {
		return new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver webDriver) {
				return elements != null && !elements.isEmpty() && elements.stream().allMatch(Elements::isVisible);
			}

			@Override
			public String toString() {
				return format("visibility of all elements: %s", getElementsAsString(elements));
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> invisibilityOfAll(final List<T> elements) {
		return new ExpectedCondition<Boolean>() {

			@Override
			public Boolean apply(WebDriver webDriver) {
				return elements != null && (elements.isEmpty() || elements.stream().allMatch(Elements::isInvisible));
			}

			@Override
			public String toString() {
				return format("invisibility of all elements: %s", getElementsAsString(elements));
			}

		};
	}

	public static <T extends WebElement> ExpectedCondition<List<T>> visibilityOfAllElements(final List<T> elements) {
		return new ExpectedCondition<List<T>>() {
			@Override
			public List<T> apply(WebDriver webDriver) {
				return elements != null && !elements.isEmpty() && elements.stream().allMatch(Elements::isVisible)
						? elements
						: null;
			}

			@Override
			public String toString() {
				return format("visibility of all elements: %s", getElementsAsString(elements));
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<List<T>> invisibilityOfAllElements(final List<T> elements) {
		return new ExpectedCondition<List<T>>() {
			@Override
			public List<T> apply(WebDriver webDriver) {
				return elements != null && (elements.isEmpty() || elements.stream().allMatch(Elements::isInvisible))
						? elements
						: null;
			}

			@Override
			public String toString() {
				return format("invisibility of all elements: %s", getElementsAsString(elements));
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> presenceOf(final T element) {
		return new ExpectedCondition<Boolean>() {
			@Nullable
			@Override
			public Boolean apply(@Nullable WebDriver webDriver) {
				return Fluent.doWithTryCatch(() -> !element.getTagName().isEmpty(), false);
			}

			@Override
			public String toString() {
				return format("presence in DOM of element: %s", element);
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> isSelected(T e) {
		return new ExpectedCondition<Boolean>() {
			@Nullable
			@Override
			public Boolean apply(@Nullable WebDriver webDriver) {
				return Fluent.doWithTryCatch(e::isSelected, false);
			}

			@Override
			public String toString() {
				return "element to be selected";
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> listNotToBeEmpty(final List<T> elements) {
		return new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(@Nullable WebDriver driver) {
				return !isEmpty(elements) && elements.stream().noneMatch(Elements::isStale);
			}

			@Override
			public String toString() {
				return format("list not to be empty: %s", getElementsAsString(elements));
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<List<T>> listToHaveElements(final List<T> elements) {
		return new ExpectedCondition<List<T>>() {
			@Override
			public List<T> apply(@Nullable WebDriver driver) {
				return listNotToBeEmpty(elements).apply(driver) ? elements : null;
			}

			@Override
			public String toString() {
				return format("list to have elements: %s", getElementsAsString(elements));
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<List<T>> listToHaveVisibleElements(final List<T> elements) {
		return new ExpectedCondition<List<T>>() {
			@Nullable
			@Override
			public List<T> apply(@Nullable WebDriver d) {
				return visibilityOfAllElements(listToHaveElements(elements).apply(d)).apply(d);
			}

			@Override
			public String toString() {
				return format("list to have visible elements: %s", getElementsAsString(elements));
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> listToHaveVisibleElements(final List<T> elements,
			int size) {
		return new ExpectedCondition<Boolean>() {
			@Nullable
			@Override
			public Boolean apply(@Nullable WebDriver d) {
				return visibilityOfAllElements(elements).apply(d).size() == size;
			}

			@Override
			public String toString() {
				return format("list to have visible elements: %s", getElementsAsString(elements));
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> cssAttributeContains(final T element,
			String attribute, String value) {
		return new ExpectedCondition<Boolean>() {
			@Nullable
			@Override
			public Boolean apply(@Nullable WebDriver d) {
				return element.getCssValue(attribute).contains(value);
			}

			@Override
			public String toString() {
				return format("element CSS attribute '%s' is %s", attribute, value);
			}
		};
	}

	public static <T extends WebElement> ExpectedCondition<Boolean> cssAttributeContains(final T element,
			String attribute, Color expected) {
		return new ExpectedCondition<Boolean>() {
			@Nullable
			@Override
			public Boolean apply(@Nullable WebDriver d) {
				Color actual = Color.fromString(element.getCssValue(attribute));
				return expected.asHex().equals(actual.asHex());
			}

			@Override
			public String toString() {
				return format("element CSS attribute '%s' color is %s", attribute, expected.asHex());
			}
		};
	}

	public static ExpectedCondition<Boolean> scrollerBarBetween(Long min, Long max) {
		return new ExpectedCondition<Boolean>() {
			final String js = "return window.pageYOffset;";

			@Nullable
			@Override
			public Boolean apply(@Nullable WebDriver d) {
				Long position = (Long) ((JavascriptExecutor) d).executeScript(js);
				return min < position && position < max;
			}

			@Override
			public String toString() {
				return format("current scroller bar position between min(%s) and max(%s)", min, max);
			}
		};
	}

	public static ExpectedCondition<Boolean> pageLoaded(PageLoadStrategy strategy) {
		return new ExpectedCondition<Boolean>() {
			final String jsReadyState = "return document.readyState;";
			final String jsAjaxState = "return JQuery.active == 0;";

			@Nullable
			@Override
			public Boolean apply(@Nullable WebDriver d) {
				String readyState = String.valueOf(((JavascriptExecutor) d).executeScript(jsReadyState));
				boolean ajaxState = (boolean) ((JavascriptExecutor) d).executeScript(jsAjaxState);
				switch (strategy) {
				case NORMAL:
					return "complete".equals(readyState) && ajaxState;
				case EAGER:
					return "complete".equals(readyState) || "interactive".equals(readyState) && ajaxState;
				default:
					return true;
				}
			}

			@Override
			public String toString() {
				return format("page to be loaded using strategy %s", strategy.toString().toUpperCase());
			}
		};
	}

	public static ExpectedCondition<Boolean> hasCookie(Cookie expected) {
		return new ExpectedCondition<Boolean>() {
			@NullableDecl
			@Override
			public Boolean apply(@NullableDecl WebDriver webDriver) {
				Cookie actual = webDriver.manage().getCookieNamed(expected.getName());
				return actual != null && actual.getValue().equals(expected.getValue());
			}

			@Override
			public String toString() {
				return format("cookie '%s' to be set", expected.getName());
			}
		};
	}

}