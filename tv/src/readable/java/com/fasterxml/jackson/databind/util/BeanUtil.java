package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.JsonInclude$Include;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class BeanUtil {
    public static String checkUnsupportedType(JavaType javaType) {
        Class rawClass = javaType.getRawClass();
        String text;
        String text2;
        if (isJava8TimeClass(rawClass)) {
            text2 = "Java 8 date/time";
            text = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310";
        } else {
            if (!isJodaTimeClass(rawClass)) {
                return null;
            }

            text2 = "Joda date/time";
            text = "com.fasterxml.jackson.datatype:jackson-datatype-joda";
        }

        return String.format("%s type %s not supported by default: add Module \"%s\" to enable handling", text2, ClassUtil.getTypeDescription(javaType), text);
    }

    public static Object getDefaultValue(JavaType javaType) {
        Class rawClass = javaType.getRawClass();
        Class type = ClassUtil.primitiveType(rawClass);
        if (type != null) {
            return ClassUtil.defaultValue(type);
        } else if (javaType.isContainerType() || javaType.isReferenceType()) {
            return JsonInclude$Include.NON_EMPTY;
        } else if (rawClass == String.class) {
            return "";
        } else if (javaType.isTypeOrSubTypeOf(Date.class)) {
            return new Date(0L);
        } else if (javaType.isTypeOrSubTypeOf(Calendar.class)) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        } else {
            return null;
        }
    }

    public static boolean isCglibGetCallbacks(AnnotatedMethod annotatedMethod) {
        Class rawType = annotatedMethod.getRawType();
        boolean flag = rawType.isArray();
        boolean flag2 = false;
        boolean flag3 = flag2;
        if (flag) {
            String componentType = rawType.getComponentType().getName();
            flag3 = flag2;
            if (componentType.contains(".cglib")) {
                if (!componentType.startsWith("net.sf.cglib") && !componentType.startsWith("org.hibernate.repackage.cglib") && !componentType.startsWith("org.springframework.cglib")) {
                    return flag2;
                }

                flag3 = true;
            }
        }

        return flag3;
    }

    public static boolean isGroovyMetaClassGetter(AnnotatedMethod annotatedMethod) {
        return annotatedMethod.getRawType().getName().startsWith("groovy.lang");
    }

    public static boolean isJava8TimeClass(Class type) {
        return type.getName().startsWith("java.time.");
    }

    public static boolean isJodaTimeClass(Class type) {
        return type.getName().startsWith("org.joda.time.");
    }

    public static String legacyManglePropertyName(String text, int number) {
        int number2 = text.length();
        if (number2 == number) {
            return null;
        } else {
            char character = text.charAt(number);
            char character2 = Character.toLowerCase(character);
            if (character == character2) {
                return text.substring(number);
            } else {
                StringBuilder builder = new StringBuilder(number2 - number);
                builder.append(character2);

                while (++number < number2) {
                    character2 = text.charAt(number);
                    character = Character.toLowerCase(character2);
                    if (character2 == character) {
                        builder.append(text, number, number2);
                        break;
                    }

                    builder.append(character);
                }

                return builder.toString();
            }
        }
    }

    public static String okNameForGetter(AnnotatedMethod annotatedMethod, boolean flag) {
        String name = annotatedMethod.getName();
        String text = okNameForIsGetter(annotatedMethod, name, flag);
        String text2 = text;
        if (text == null) {
            text2 = okNameForRegularGetter(annotatedMethod, name, flag);
        }

        return text2;
    }

    public static String okNameForIsGetter(AnnotatedMethod annotatedMethod, String text, boolean flag) {
        if (text.startsWith("is")) {
            Class rawType = annotatedMethod.getRawType();
            if (rawType == Boolean.class || rawType == boolean.class) {
                String text2;
                if (flag) {
                    text2 = stdManglePropertyName(text, 2);
                } else {
                    text2 = legacyManglePropertyName(text, 2);
                }

                return text2;
            }
        }

        return null;
    }

    public static String okNameForMutator(AnnotatedMethod annotatedMethod, String text, boolean flag) {
        String name = annotatedMethod.getName();
        if (name.startsWith(text)) {
            String text2;
            if (flag) {
                text2 = stdManglePropertyName(name, text.length());
            } else {
                text2 = legacyManglePropertyName(name, text.length());
            }

            return text2;
        } else {
            return null;
        }
    }

    public static String okNameForRegularGetter(AnnotatedMethod annotatedMethod, String text, boolean flag) {
        if (text.startsWith("get")) {
            if ("getCallbacks".equals(text)) {
                if (isCglibGetCallbacks(annotatedMethod)) {
                    return null;
                }
            } else if ("getMetaClass".equals(text) && isGroovyMetaClassGetter(annotatedMethod)) {
                return null;
            }

            String text2;
            if (flag) {
                text2 = stdManglePropertyName(text, 3);
            } else {
                text2 = legacyManglePropertyName(text, 3);
            }

            return text2;
        } else {
            return null;
        }
    }

    public static String okNameForSetter(AnnotatedMethod annotatedMethod, boolean flag) {
        return okNameForMutator(annotatedMethod, "set", flag);
    }

    public static String stdManglePropertyName(String text, int number) {
        int number2 = text.length();
        if (number2 == number) {
            return null;
        } else {
            char character = text.charAt(number);
            char character2 = Character.toLowerCase(character);
            if (character == character2) {
                return text.substring(number);
            } else {
                int number3 = number + 1;
                if (number3 < number2 && Character.isUpperCase(text.charAt(number3))) {
                    return text.substring(number);
                } else {
                    StringBuilder builder = new StringBuilder(number2 - number);
                    builder.append(character2);
                    builder.append(text, number3, number2);
                    return builder.toString();
                }
            }
        }
    }
}
