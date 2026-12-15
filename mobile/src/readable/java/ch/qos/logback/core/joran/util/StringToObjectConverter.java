package ch.qos.logback.core.joran.util;

import ch.qos.logback.core.spi.ContextAware;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

public class StringToObjectConverter {
    private static final Class[] STING_CLASS_PARAMETER = new Class[]{String.class};

    public static boolean canBeBuiltFromSimpleString(Class type) {
        Package value = type.getPackage();
        if (type.isPrimitive()) {
            return true;
        } else if (value != null && "java.lang".equals(value.getName())) {
            return true;
        } else if (followsTheValueOfConvention(type)) {
            return true;
        } else {
            return type.isEnum() ? true : isOfTypeCharset(type);
        }
    }

    public static Object convertArg(ContextAware contextAware, String text, Class type) {
        if (text == null) {
            return null;
        } else {
            String text2 = text.trim();
            if (String.class.isAssignableFrom(type)) {
                return text2;
            } else if (int.class.isAssignableFrom(type)) {
                return Integer.valueOf(text2);
            } else if (long.class.isAssignableFrom(type)) {
                return Long.valueOf(text2);
            } else if (float.class.isAssignableFrom(type)) {
                return Float.valueOf(text2);
            } else if (double.class.isAssignableFrom(type)) {
                return Double.valueOf(text2);
            } else {
                if (boolean.class.isAssignableFrom(type)) {
                    if ("true".equalsIgnoreCase(text2)) {
                        return Boolean.TRUE;
                    }

                    if ("false".equalsIgnoreCase(text2)) {
                        return Boolean.FALSE;
                    }
                } else {
                    if (type.isEnum()) {
                        return convertToEnum(contextAware, text2, type);
                    }

                    if (followsTheValueOfConvention(type)) {
                        return convertByValueOfMethod(contextAware, type, text2);
                    }

                    if (isOfTypeCharset(type)) {
                        return convertToCharset(contextAware, text);
                    }
                }

                return null;
            }
        }
    }

    private static Object convertByValueOfMethod(ContextAware contextAware, Class type, String text) {
        try {
            return type.getMethod("valueOf", STING_CLASS_PARAMETER).invoke(null, text);
        } catch (Exception error) {
            StringBuilder builder = new StringBuilder();
            builder.append("Failed to invoke valueOf{} method in class [");
            builder.append(type.getName());
            builder.append("] with value [");
            builder.append(text);
            builder.append("]");
            contextAware.addError(builder.toString());
            return null;
        }
    }

    private static Charset convertToCharset(ContextAware contextAware, String text) {
        try {
            return Charset.forName(text);
        } catch (UnsupportedCharsetException unsupportedCharsetException) {
            StringBuilder builder = new StringBuilder();
            builder.append("Failed to get charset [");
            builder.append(text);
            builder.append("]");
            contextAware.addError(builder.toString(), unsupportedCharsetException);
            return null;
        }
    }

    private static Object convertToEnum(ContextAware contextAware, String text, Class type) {
        return Enum.valueOf(type, text);
    }

    private static boolean followsTheValueOfConvention(Class type) {
        Method method = getValueOfMethod(type);
        return method == null ? false : Modifier.isStatic(method.getModifiers());
    }

    public static Method getValueOfMethod(Class type) {
        try {
            return type.getMethod("valueOf", STING_CLASS_PARAMETER);
        } catch (SecurityException | NoSuchMethodException noSuchMethodException) {
            return null;
        }
    }

    private static boolean isOfTypeCharset(Class type) {
        return Charset.class.isAssignableFrom(type);
    }

    public boolean isBuildableFromSimpleString() {
        return false;
    }
}
