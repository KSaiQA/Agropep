package com.testing.pepsico.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <pre>
 *     Logging is an interface supporting direct logging for every class.
 * </pre>
 */
public interface Logging {

	default Logger getLogger() {
		return LoggerFactory.getLogger(getClass());
	}

}
