package com.testing.pepsico.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <pre>
 *     NotVisible marks POM {@link org.openqa.selenium.WebElement} fields as not visible, so they do not account for whole page visibility checking.
 * </pre>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface NotVisible {
}