package com.testing.pepsico.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * <pre>
 *     NoText marks POM {@link org.openqa.selenium.WebElement} fields with texts validation, avoiding the validation for the field.
 * </pre>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface NoText {
}
