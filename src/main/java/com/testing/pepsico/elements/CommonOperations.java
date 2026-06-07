package com.testing.pepsico.elements;

import com.testing.pepsico.utils.Constants;
import com.testing.pepsico.annotations.NoText;
import com.testing.pepsico.annotations.NotVisible;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.ui.ExpectedCondition;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.time.temporal.TemporalUnit;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static com.testing.pepsico.elements.Elements.*;
import static com.testing.pepsico.utils.Lazy.lazily;
import static com.testing.pepsico.utils.Reflection.getFieldsAnnotatedWith;
import static com.testing.pepsico.utils.Strings.getHumanFriendlyName;
import static java.awt.Toolkit.getDefaultToolkit;
import static java.awt.datatransfer.DataFlavor.stringFlavor;
import static java.lang.String.format;
import static java.time.temporal.ChronoUnit.MILLIS;
import static java.time.temporal.ChronoUnit.SECONDS;
import static java.util.Arrays.stream;
import static java.util.Collections.emptyList;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;
import static org.apache.commons.lang3.StringUtils.isEmpty;
import static org.apache.commons.text.StringEscapeUtils.escapeHtml4;
import static org.openqa.selenium.support.ui.ExpectedConditions.attributeContains;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElement;

/**
 * <pre>
 *     CommonOperations base class holding basic functionality for both Pages and Components, Web and Mobile.
 * </pre>
 */
public abstract class CommonOperations extends WebDriverOperations {

	@Override
	public String toString() {
		return getHumanFriendlyName(getClass().getSimpleName());
	}

	public boolean isVisible() {
		return areVisibleAndTextPresent(getOwnVisibleWebElements());
	}

	public boolean isNotVisible() {
		return getOwnWebElements().stream().allMatch(e -> isNotVisible(e, 3L, SECONDS));
	}

	protected <T extends WebElement> boolean isVisible(T element) {
		return waitFor(visibilityOf(element), false).orElse(false);
	}

	protected boolean isVisible(WebElement element, long timeOut) {
		return isVisible(element, timeOut, SECONDS);
	}

	protected boolean isVisible(WebElement element, long timeOut, TemporalUnit unit) {
		return waitFor(visibilityOf(element), timeOut, unit, false).orElse(false);
	}

	protected <T extends WebElement> boolean isNotVisible(T element) {
		return isNotVisible(element, getConfig().getTimeouts().getExplicit(), SECONDS);
	}

	protected <T extends WebElement> boolean isNotVisible(T element, long timeOut) {
		return isNotVisible(element, timeOut, SECONDS);
	}

	protected <T extends WebElement> boolean isNotVisible(T element, long timeOut, TemporalUnit unit) {
		return waitFor(invisibilityOf(element), timeOut, unit, false).orElse(false);
	}

	protected <T extends WebElement> boolean areVisible(List<T> elements, long timeOut) {
		return !elements.isEmpty() && elements.stream().allMatch(element -> isVisible(element, timeOut));
	}

	protected <T extends WebElement> boolean areVisible(T... elements) {
		return stream(elements).allMatch(this::isVisible);
	}

	protected <T extends WebElement> boolean areVisible(long timeOut, T... elements) {
		return elements.length > 0 && stream(elements).allMatch(element -> isVisible(element, timeOut));
	}

	protected <T extends WebElement> boolean hasAttribute(T element, String attribute, String value, long timeOut) {
		return waitFor(attributeContains(element, attribute, value), timeOut, SECONDS, false).orElse(false);
	}

	protected boolean isTextPresent(WebElement element, String text) {
		return waitFor(textToBePresentInElement(element, text), false).orElse(false);
	}

	protected <T extends WebElement> boolean isPresent(T element, long timeout) {
		return waitFor(presenceOf(element), timeout, SECONDS, false).orElse(false);
	}

	protected List<WebElement> getOwnVisibleWebElements() {
		return getWebElementsWithAnnotationsAndDo(a -> getVisibleWebElements(a, false));
	}

	protected List<WebElement> getOwnWebElements() {
		return getWebElementsWithAnnotationsAndDo(a -> getAllWebElements(a, false));
	}

	protected List<WebElement> getAllWebElements() {
		return getWebElementsWithAnnotationsAndDo(a -> getAllWebElements(a, true));
	}

	protected List<WebElement> getAllVisibleWebElements() {
		return getWebElementsWithAnnotationsAndDo(a -> getVisibleWebElements(a, true));
	}

	protected <R, T extends WebElement> List<R> toListOfEntities(final List<T> elements, Class<R> type, long timeOut) {
		ExpectedCondition<List<T>> condition = listToHaveVisibleElements(elements);

		return waitFor(condition, timeOut, MILLIS, false).orElse(emptyList()).stream().map(e -> {
			try {
				Constructor<R> ctor = type.getConstructor(WebElement.class);
				return ctor.newInstance(e);
			} catch (InstantiationException | IllegalAccessException | InvocationTargetException
					| NoSuchMethodException ex) {
				getLogger().error(ex.getLocalizedMessage(), ex);
				return null;
			}
		}).filter(Objects::nonNull).collect(toList());
	}

	protected <R, T extends WebElement> List<R> toListOfEntities(final List<T> elements, Class<R> type) {
		return toListOfEntities(elements, type, getConfig().getTimeouts().getExplicit());
	}

	protected <R, T extends WebElement> List<R> toListOfEntities(final List<T> elements, Function<T, R> as,
			long timeOut) {
		ExpectedCondition<List<T>> condition = listToHaveVisibleElements(elements);

		return waitFor(condition, timeOut, MILLIS, false).orElse(emptyList()).stream().map(as).filter(Objects::nonNull)
				.collect(toList());
	}

	protected <R, T extends WebElement> List<R> toListOfEntities(final List<T> elements, Function<T, R> as) {
		return toListOfEntities(elements, as, getConfig().getTimeouts().getExplicit());
	}

	protected <T> Supplier<List<T>> toCachedListOfEntities(final List<? extends WebElement> elements, Class<T> type) {
		return lazily(() -> toListOfEntities(elements, type));
	}

	protected <T> Supplier<List<T>> toCachedListOfEntities(final List<? extends WebElement> elements, Class<T> type,
			long timeOut) {
		return lazily(() -> toListOfEntities(elements, type, timeOut));
	}

	protected <R, T extends WebElement> Supplier<List<R>> toCachedListOfEntities(final List<T> elements,
			Function<T, R> as) {
		return lazily(() -> toListOfEntities(elements, as));
	}

	protected <R, T extends WebElement> Supplier<List<R>> toCachedListOfEntities(final List<T> elements,
			Function<T, R> as, long timeOut) {
		return lazily(() -> toListOfEntities(elements, as, timeOut));
	}

	protected <T extends WebElement> boolean areVisibleAndTextPresent(List<T> elements) {
		StringBuilder message = new StringBuilder();
		message.append("Verifying visibility & text present for element(s):").append(Constants.BR)
				.append(escapeHtml4(format("%s ",
						elements.stream().map(element -> getNameForField(this, element)).collect(joining(", ")))))
				.append(" at ").append(Constants.B_BEGIN).append(this.getClass().getSimpleName()).append(Constants.B_END);

		WebElementAndVisible<T> webElementAndVisible = areVisible(elements, message);

		if (!webElementAndVisible.elements.isEmpty()) {
			List<T> textPresent = webElementAndVisible.elements.stream().filter(v -> {
				Optional<Field> field = getField(this, v);
				if (field.isPresent()) {
					return !field.get().isAnnotationPresent(NoText.class);
				}
				return false;
			}).collect(toList());

			if (!textPresent.isEmpty()) {
				webElementAndVisible.visible = areTextsPresent(textPresent, message) ? webElementAndVisible.visible
						: false;
			}
		}

		REPORTER.storeTemporalMessage(message.toString());

		return webElementAndVisible.visible;
	}

	protected boolean hasText(WebElement element) {
		String value = element.getAttribute("value");
		return !isEmpty(value) || !isEmpty(element.getText());
	}

	protected <T extends WebElement> boolean areTextsPresent(List<T> elements) {
		StringBuilder message = new StringBuilder();
		message.append("Verifying text present for element(s):").append(Constants.BR)
				.append(escapeHtml4(format("%s ",
						elements.stream().map(element -> getNameForField(this, element)).collect(joining(", ")))))
				.append(" at ").append(Constants.B_BEGIN).append(this.getClass().getSimpleName()).append(Constants.B_END);

		boolean areTextsPresent = areTextsPresent(elements, message);

		REPORTER.storeTemporalMessage(message.toString());

		return areTextsPresent;
	}

//    protected String getCountry() {
//        return TestContext.get().getApplication().getCountry().toUpperCase();
//    }

	protected String getValueFromClipboard() {
		try {
			return String.valueOf(getDefaultToolkit().getSystemClipboard().getData(stringFlavor));
		} catch (Exception e) {
			getLogger().error(format("Unable to perform copy operation - %s", e.getLocalizedMessage()));
			return "COULD NOT GET COPIED VALUE";
		}
	}

	private <T extends WebElement> WebElementAndVisible<T> areVisible(List<T> elements, StringBuilder message) {
		WebElementAndVisible<T> webElementAndVisible = new WebElementAndVisible<>();

		List<T> visible = new ArrayList<>();

		String notVisibleMessage = elements.stream().filter(element -> {
			boolean isVisible = isVisible(element);
			if (isVisible) {
				visible.add(element);
			}
			return !isVisible;
		}).map(element -> getNameForField(this, element)).collect(joining(", "));

		webElementAndVisible.elements = visible;

		if (!notVisibleMessage.isEmpty()) {
			message.append(Constants.BR).append("Element(s) ").append(Constants.B_BEGIN).append("NOT VISIBLE: ").append(Constants.B_END)
					.append(escapeHtml4(notVisibleMessage));
			webElementAndVisible.visible = false;
		} else {
			webElementAndVisible.visible = true;
		}

		return webElementAndVisible;
	}

	private <T extends WebElement> boolean areTextsPresent(List<T> elements, StringBuilder message) {
		String textNotPresent = elements.stream().filter(element -> !hasText(element)).map(element -> {
			String value = getText(element);
			return value.isEmpty() ? getNameForField(this, element) : value;
		}).collect(joining(", "));

		boolean areTextsPresent = true;

		if (!textNotPresent.isEmpty()) {
			message.append(Constants.BR).append("Element(s) ").append(Constants.B_BEGIN).append("NO TEXT PRESENT: ").append(Constants.B_END)
					.append(escapeHtml4(textNotPresent));
			areTextsPresent = false;
		}

		return areTextsPresent;
	}

	private <T extends WebElement> List<T> getWebElementsByFilter(Predicate<Field> filter,
			Class<? extends Annotation> findBy, boolean includeParents) {
		List<Object> fieldsFiltered = getFieldsAnnotatedWith(this, findBy, includeParents).stream().filter(filter)
				.map(f -> {
					try {
						f.setAccessible(true);
						return f.get(this);
					} catch (IllegalAccessException e) {
						getLogger().error(format("Could not retrieve %s annotated with %s!", f.getName(), findBy), e);
						return null;
					}
				}).collect(toList());

		List<T> elementFields = new ArrayList<>();
		for (Object filteredField : fieldsFiltered) {
			if (filteredField instanceof WebElement) {
				elementFields.add((T) filteredField);
			} else {
				elementFields.addAll((Collection<T>) filteredField);
			}
		}
		return elementFields;
	}

	private <T extends WebElement> List<T> getVisibleWebElements(Class<? extends Annotation> findBy,
			boolean includeParents) {
		return getWebElementsByFilter(f -> !f.isAnnotationPresent(NotVisible.class), findBy, includeParents);
	}

	private <T extends WebElement> List<T> getAllWebElements(Class<? extends Annotation> findBy,
			boolean includeParents) {
		List<Object> visibleFields = getFieldsAnnotatedWith(this, findBy, includeParents).stream().map(f -> {
			try {
				f.setAccessible(true);
				return f.get(this);
			} catch (IllegalAccessException e) {
				getLogger().error(format("Could not retrieve %s annotated with %s!", f.getName(), findBy), e);
				return null;
			}
		}).collect(toList());

		List<T> elementFields = new ArrayList<>();
		for (Object visibleField : visibleFields) {
			if (visibleField instanceof WebElement) {
				elementFields.add((T) visibleField);
			} else {
				elementFields.addAll((Collection<T>) visibleField);
			}
		}
		return elementFields;
	}

	private List<WebElement> getWebElementsWithAnnotationsAndDo(
			Function<Class<? extends Annotation>, List<WebElement>> action) {
		Stream<Class<? extends Annotation>> elements = Stream.of(FindBy.class, FindBys.class, FindAll.class);
		return elements.map(action).flatMap(List::stream).collect(toList());
	}

	private final class WebElementAndVisible<T extends WebElement> {
		private List<T> elements;
		private Boolean visible;
	}

}
