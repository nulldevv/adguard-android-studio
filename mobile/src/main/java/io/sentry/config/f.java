package io.sentry.config;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/** PropertiesProvider.java */
public interface f {
    Map a(String text);

    default Boolean b(String property) {
        property = this.getProperty(property);
        Boolean value;
        if (property != null) {
            value = Boolean.valueOf(property);
        } else {
            value = null;
        }

        return value;
    }

    default Long c(String property) {
        property = this.getProperty(property);
        if (property != null) {
            try {
                return Long.valueOf(property);
            } catch (NumberFormatException numberFormatException) {
            }
        }

        return null;
    }

    default Double d(String property) {
        property = this.getProperty(property);
        if (property != null) {
            try {
                return Double.valueOf(property);
            } catch (NumberFormatException numberFormatException) {
            }
        }

        return null;
    }

    default String e(String property, String text) {
        property = this.getProperty(property);
        if (property != null) {
            text = property;
        }

        return text;
    }

    default List f(String property) {
        property = this.getProperty(property);
        List list;
        if (property != null) {
            list = Arrays.asList(property.split(","));
        } else {
            list = Collections.emptyList();
        }

        return list;
    }

    String getProperty(String text);
}
