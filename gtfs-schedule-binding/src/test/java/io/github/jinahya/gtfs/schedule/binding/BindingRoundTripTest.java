package io.github.jinahya.gtfs.schedule.binding;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.xml.bind.JAXBContext;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import javax.xml.namespace.QName;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BindingRoundTripTest {

    private static Jsonb jsonb;

    @BeforeAll
    static void createJsonb() {
        jsonb = JsonbBuilder.create();
    }

    @AfterAll
    static void closeJsonb() throws Exception {
        jsonb.close();
    }

    static List<Class<?>> classes() {
        return List.copyOf(GtfsFiles.TYPES.values());
    }

    private static <T> T populated(final Class<T> type) throws ReflectiveOperationException {
        final T instance = type.getDeclaredConstructor().newInstance();
        int i = 1;
        for (final Field field : type.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers())) {
                continue;
            }
            field.setAccessible(true);
            final Class<?> t = field.getType();
            if (t == String.class) {
                field.set(instance, field.getName() + i);
            } else if (t == Integer.class) {
                field.set(instance, i);
            } else if (t == Double.class) {
                field.set(instance, i + .5d);
            } else if (t == BigDecimal.class) {
                field.set(instance, new BigDecimal(i + ".25"));
            } else {
                throw new AssertionError("unhandled type: " + t + " of " + field);
            }
            i++;
        }
        return instance;
    }

    @SuppressWarnings("unchecked")
    private static List<String> columnNames(final Class<?> type) throws ReflectiveOperationException {
        return (List<String>) type.getField("COLUMN_NAMES").get(null);
    }

    private static String snake(final String camel) {
        return camel.replaceAll("([a-z0-9])([A-Z])", "$1_$2").toLowerCase();
    }

    private static List<String> fieldNames(final Class<?> type) {
        return java.util.Arrays.stream(type.getDeclaredFields())
                .filter(f -> !Modifier.isStatic(f.getModifiers()))
                .map(Field::getName)
                .filter(n -> !n.equals(n.toLowerCase()))
                .toList();
    }

    @MethodSource("classes")
    @ParameterizedTest
    <T> void xml(final Class<T> type) throws Exception {
        final T expected = populated(type);
        final JAXBContext context = JAXBContext.newInstance(type);
        final StringWriter writer = new StringWriter();
        context.createMarshaller().marshal(expected, writer);
        final String xml = writer.toString();
        final QName root = context.createJAXBIntrospector().getElementName(expected);
        assertEquals(JakartaXmlBindingConstants.NAMESPACE_URI, root.getNamespaceURI());
        assertEquals(snake(type.getSimpleName()), root.getLocalPart());
        final String prefix = JakartaXmlBindingConstants.NAMESPACE_PREFIX + ':';
        assertTrue(xml.contains("xmlns:" + JakartaXmlBindingConstants.NAMESPACE_PREFIX + "=\"" + JakartaXmlBindingConstants.NAMESPACE_URI + '"'), xml);
        assertTrue(xml.contains('<' + prefix + root.getLocalPart() + ' '), xml);
        for (final String name : columnNames(type)) {
            assertTrue(xml.contains('<' + prefix + name + '>'), () -> name + " not in " + xml);
        }
        for (final String name : fieldNames(type)) {
            assertFalse(xml.contains(':' + name + '>'), () -> name + " in " + xml);
        }
        final Object actual = context.createUnmarshaller().unmarshal(new StringReader(xml));
        assertEquals(expected, actual);
    }

    @MethodSource("classes")
    @ParameterizedTest
    <T> void json(final Class<T> type) throws Exception {
        final T expected = populated(type);
        final String json = jsonb.toJson(expected);
        for (final String name : columnNames(type)) {
            assertTrue(json.contains('"' + name + '"'), () -> name + " not in " + json);
        }
        for (final String name : fieldNames(type)) {
            assertFalse(json.contains('"' + name + '"'), () -> name + " in " + json);
        }
        final T actual = jsonb.fromJson(json, type);
        assertEquals(expected, actual);
    }
}
