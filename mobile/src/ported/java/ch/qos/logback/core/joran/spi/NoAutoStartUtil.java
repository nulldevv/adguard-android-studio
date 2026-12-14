package ch.qos.logback.core.joran.spi;

public class NoAutoStartUtil {
    public NoAutoStartUtil() {}

    public static boolean notMarkedWithNoAutoStart(Object object) {
        if (object != null) {
            Class type = object.getClass();
            Class type2 = ch.qos.logback.core.joran.spi.NoAutoStart.class;
            java.lang.annotation.Annotation annotation = type.getAnnotation(type2);
            ch.qos.logback.core.joran.spi.NoAutoStart noAutoStart = (ch.qos.logback.core.joran.spi.NoAutoStart) annotation;
            if (noAutoStart != null) {
                return false;
            }
            return true;
        }
        return false;
    }
}
