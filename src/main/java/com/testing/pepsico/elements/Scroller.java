package com.testing.pepsico.elements;

import com.testing.pepsico.logging.Logging;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import static com.testing.pepsico.elements.Elements.isVisible;

public class Scroller implements Logging {

	private final JavascriptExecutor js;

	Scroller(JavascriptExecutor js) {
		this.js = js;
	}

	/**
	 * Scrolls to the top of the web page
	 */
	public void top() {
//		REPORTER.info(false, "Scrolling to top of page");
		executeJs("scrollTo(0,0);");
	}

	/**
	 * Scrolls to the bottom of the web page
	 */
	public void bottom() {
//		REPORTER.info(false, "Scrolling to bottom of page");
		executeJs("window.scrollTo(0, document.body.scrollHeight);");
	}

	/**
	 * Scrolls window to a given {@link WebElement} location.
	 *
	 * @param element {@link WebElement} to scroll to.
	 */
	public void element(WebElement element) {
		executeJs("window.scrollBy(0, arguments[0].getBoundingClientRect().top - (window.innerHeight>>1));", element);
	}

	/**
	 * Scrolls window to a given {@link WebElement} location, if needed. If element
	 * is not visible after first scrolling then perform a scroll into view.
	 *
	 * @param element element {@link WebElement} to scroll to.
	 */
	public void elementIfNeeded(WebElement element) {
		executeJs("return arguments[0].scrollIntoViewIfNeeded();", element);
		if (!isVisible(element)) {
			executeJs("return arguments[0].scrollIntoView(true);", element);
		}
	}

	private void executeJs(String script, Object... args) {
		try {
			js.executeScript(script, args);
		} catch (Exception ignored) {
		}
	}

}
