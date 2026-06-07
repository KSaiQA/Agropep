package com.testing.pepsico.utils;

import java.util.function.Supplier;

/**
 * <pre>
 *     Lazy is a Supplier that allows for lazy instantiation of objects.
 * </pre>
 */
public final class Lazy {

    private Lazy() {
    }

    public static <T> Supplier<T> lazily(Supplier<T> supplier) {
        return new Supplier<T>() {

            private T value;

            @Override
            public T get() {
                if (value == null) {
                    value = supplier.get();
                }
                return value;
            }
        };
    }

}
