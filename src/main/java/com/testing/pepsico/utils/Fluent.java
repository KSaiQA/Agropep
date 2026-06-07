package com.testing.pepsico.utils;

import java.util.function.Supplier;

public final class Fluent {

	private Fluent() {
	}

	public static <T> T doWithTryCatch(final Supplier<T> action, final T otherWise) {
		try {
			return action.get();
		} catch (RuntimeException ex) {
			return otherWise;
		}
	}

}
