package ch.qos.logback.core.pattern.util;

public class AlmostAsIsEscapeUtil extends ch.qos.logback.core.pattern.util.RestrictedEscapeUtil {
    public AlmostAsIsEscapeUtil() {
        super();
    }

    public void escape(String text, StringBuffer stringBuffer, char value, int value2) {
        super.escape("%)", stringBuffer, value, value2);
    }
}
