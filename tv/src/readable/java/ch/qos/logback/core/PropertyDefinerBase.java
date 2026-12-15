package ch.qos.logback.core;

import ch.qos.logback.core.spi.ContextAwareBase;
import ch.qos.logback.core.spi.PropertyDefiner;

public abstract class PropertyDefinerBase extends ContextAwareBase implements PropertyDefiner {
    public static String booleanAsStr(boolean flag) {
        Boolean value;
        if (flag) {
            value = Boolean.TRUE;
        } else {
            value = Boolean.FALSE;
        }

        return value.toString();
    }
}
