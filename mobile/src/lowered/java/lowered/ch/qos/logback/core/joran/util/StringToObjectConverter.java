package lowered.ch.qos.logback.core.joran.util;

/** ch.qos.logback.core.joran.util.StringToObjectConverter */
public final class StringToObjectConverter {
    /** [Ljava/lang/Class; */
    public static Object[] STING_CLASS_PARAMETER;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.String.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
        api.ch.qos.logback.core.joran.util.StringToObjectConverter.STING_CLASS_PARAMETER = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** canBeBuiltFromSimpleString(Ljava/lang/Class;)Z */
    public static int canBeBuiltFromSimpleString(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getPackage();
                    i1 = ((api.java.lang.Class) arg1).isPrimitive();
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o1 = "java.lang";
                    o0 = ((api.java.lang.Package) o0).getName();
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    i0 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.followsTheValueOfConvention(arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    i0 = ((api.java.lang.Class) arg1).isEnum();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    iA0 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.isOfTypeCharset(arg1);
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** convertArg(Lch/qos/logback/core/spi/ContextAware;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object convertArg(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.java.lang.String) arg2).trim();
                    o2 = api.java.lang.String.class;
                    i2 = ((api.java.lang.Class) o2).isAssignableFrom(arg3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o2 = api.java.lang.Integer.TYPE;
                    i2 = ((api.java.lang.Class) o2).isAssignableFrom(arg3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Integer.valueOf(o1);
                    return arg1;
                case 6:
                    o2 = api.java.lang.Long.TYPE;
                    i2 = ((api.java.lang.Class) o2).isAssignableFrom(arg3);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.Long.valueOf(o1);
                    return arg1;
                case 8:
                    o2 = api.java.lang.Float.TYPE;
                    i2 = ((api.java.lang.Class) o2).isAssignableFrom(arg3);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.java.lang.Float.valueOf(o1);
                    return arg1;
                case 10:
                    o2 = api.java.lang.Double.TYPE;
                    i2 = ((api.java.lang.Class) o2).isAssignableFrom(arg3);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.Double.valueOf(o1);
                    return arg1;
                case 12:
                    o2 = api.java.lang.Boolean.TYPE;
                    i2 = ((api.java.lang.Class) o2).isAssignableFrom(arg3);
                    if (i2 == 0) { block = 17; continue; }
                case 13:
                    arg1 = "true";
                    iA0 = ((api.java.lang.String) arg1).equalsIgnoreCase(o1);
                    if (iA0 == 0) { block = 15; continue; }
                case 14:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 15:
                    arg1 = "false";
                    iA0 = ((api.java.lang.String) arg1).equalsIgnoreCase(o1);
                    if (iA0 == 0) { block = 23; continue; }
                case 16:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 17:
                    i2 = ((api.java.lang.Class) arg3).isEnum();
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    arg1 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.convertToEnum(arg1, o1, arg3);
                    return arg1;
                case 19:
                    i2 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.followsTheValueOfConvention(arg3);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.convertByValueOfMethod(arg1, arg3, o1);
                    return arg1;
                case 21:
                    iA2 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.isOfTypeCharset(arg3);
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    arg1 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.convertToCharset(arg1, arg2);
                    return arg1;
                case 23:
                    return o0;
            }
        }
    }

    /** convertByValueOfMethod(Lch/qos/logback/core/spi/ContextAware;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object convertByValueOfMethod(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "valueOf";
                        o2 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.STING_CLASS_PARAMETER;
                        o1 = ((api.java.lang.Class) arg2).getMethod(o1, o2);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                        arg1 = ((api.java.lang.reflect.Method) o1).invoke(o0, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to invoke valueOf{} method in class [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "] with value [";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    arg2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addError(arg2);
                    return o0;
            }
        }
    }

    /** convertToCharset(Lch/qos/logback/core/spi/ContextAware;Ljava/lang/String;)Ljava/nio/charset/Charset; */
    public static Object convertToCharset(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.nio.charset.Charset.forName(arg2);
                    } catch (caught.api.java.nio.charset.UnsupportedCharsetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to get charset [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAware) arg1).addError(arg2, o0);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** convertToEnum(Lch/qos/logback/core/spi/ContextAware;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object convertToEnum(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.java.lang.Enum.valueOf(arg3, arg2);
        return arg1;
    }

    /** followsTheValueOfConvention(Ljava/lang/Class;)Z */
    public static int followsTheValueOfConvention(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.getValueOfMethod(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    iA0 = ((api.java.lang.reflect.Method) arg1).getModifiers();
                    iA0 = api.java.lang.reflect.Modifier.isStatic(iA0);
                    return iA0;
            }
        }
    }

    /** getValueOfMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object getValueOfMethod(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "valueOf";
                        o2 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.STING_CLASS_PARAMETER;
                        arg1 = ((api.java.lang.Class) arg1).getMethod(o1, o2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    return o0;
            }
        }
    }

    /** isOfTypeCharset(Ljava/lang/Class;)Z */
    public static int isOfTypeCharset(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.nio.charset.Charset.class;
        iA0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
        return iA0;
    }

    /** isBuildableFromSimpleString()Z */
    public static int isBuildableFromSimpleString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
