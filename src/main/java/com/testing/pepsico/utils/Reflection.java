package com.testing.pepsico.utils;

import org.slf4j.Logger;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static java.lang.String.format;
import static java.util.Arrays.asList;
import static java.util.stream.Collectors.toList;
import static org.slf4j.LoggerFactory.getLogger;

/**
 * <pre>
 *     Reflection is a Helper utility class to handle typical reflective operations.
 * </pre>
 */
public final class Reflection {

    private static final Logger LOG = getLogger(Reflection.class);

    private Reflection() {
    }

    public static boolean isInstanceOf(Class<?> expected, Object o) {
        if (o == null) {
            return false;
        }
        Class<?> objClass = o.getClass();
        boolean isInstance = false;
        while (objClass != null) {
            if (objClass.equals(expected)) {
                isInstance = true;
                break;
            }
            objClass = objClass.getSuperclass();
        }
        return isInstance;
    }

    public static boolean fieldIsSubClassOf(Field field, Class<?> aClass) {
        return aClass != null && aClass.isAssignableFrom(field.getType());
    }

    public static Object createOwnDefaultInstance(Field field) {
        try {
            return field.getType().getConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            LOG.error(format("Could not add default instance for %s", field.getType()), e);
        }
        return null;
    }

    public static void setField(Field field, Object target, Object value) {
        field.setAccessible(true);
        try {
            field.set(target, value);
        } catch (IllegalAccessException e) {
            LOG.error(format("Could not set field %s in %s using %s", field.getName(), target.toString(), value.toString()), e);
        }
    }

    public static Object injectFieldOwnInstance(Field field, Object target) {
        Object instance = createOwnDefaultInstance(field);
        setField(field, target, instance);
        return instance;
    }

    public static List<Field> getFieldsFilteringBy(Object object, Predicate<Field> filter, boolean includeParents) {
        if (object == null) {
            throw new IllegalArgumentException("Object cannot be null!");
        }
        List<Field> fields = new ArrayList<>(asList(object.getClass().getDeclaredFields()));
        if (includeParents) {
            Class<?> cls = object.getClass().getSuperclass();
            while (cls != null) {
                fields.addAll(asList(cls.getDeclaredFields()));
                cls = cls.getSuperclass();
            }
        }
        return fields.stream().filter(filter).collect(toList());
    }

    public static List<Field> getFieldsAnnotatedWith(Object object, Class<? extends Annotation> annotationClass, boolean includeParents) {
        return getFieldsFilteringBy(object, f -> f.isAnnotationPresent(annotationClass), includeParents);
    }

    public static List<?> getFieldValuesAnnotatedWith(Object object, Class<? extends Annotation> annotationClass, boolean includeParents) {
        return getFieldsAnnotatedWith(object, annotationClass, includeParents).stream().map(f -> {
            try {
                f.setAccessible(true);
                return f.get(object);
            } catch (IllegalAccessException e) {
                LOG.error(format("Could not retrieve %s annotated with %s!", f.getName(), annotationClass), e);
                return null;
            }
        }).collect(toList());
    }

//    public static List<TestCase> extractTestCasesFromDescription(Description description) {
//        return extractAnnotationsFromDescription(description, TestCase.class);
//    }
//
//    public static <T extends Annotation> Optional<T> extractAnnotationFromDescription(Description description, Class<T> annotation) {
//        return stream(description.getTestClass().getMethods())
//                .filter(m -> m.getName().equals(description.getMethodName()))
//                .filter(m -> m.isAnnotationPresent(annotation))
//                .map(m -> m.getAnnotation(annotation))
//                .findFirst();
//    }
//
//    static <T extends Annotation> List<T> extractAnnotationsFromDescription(Description description, Class<T> annotation) {
//        return stream(description.getTestClass().getMethods())
//                .filter(m -> m.getName().equals(description.getMethodName()))
//                .filter(m -> m.isAnnotationPresent(annotation))
//                .map(m -> m.getAnnotation(annotation))
//                .collect(toList());
//    }

}