package lowered.com.fasterxml.jackson.databind.deser.std;

/** FromStringDeserializer.java (com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) */
public final class FromStringDeserializer$Std {
    public static final int STD_CHARSET = 9;
    public static final int STD_CLASS = 4;
    public static final int STD_CURRENCY = 6;
    public static final int STD_FILE = 1;
    public static final int STD_INET_ADDRESS = 11;
    public static final int STD_INET_SOCKET_ADDRESS = 12;
    public static final int STD_JAVA_TYPE = 5;
    public static final int STD_LOCALE = 8;
    public static final int STD_PATTERN = 7;
    public static final int STD_TIME_ZONE = 10;
    public static final int STD_URI = 3;
    public static final int STD_URL = 2;
    public static final long serialVersionUID = 1L;
    public int _kind;

    /** <init>(Ljava/lang/Class;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) self)._kind = arg2;
        return;
    }

    /** _deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) self)._kind;
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 1: block = 29; continue;
                        case 2: block = 28; continue;
                        case 3: block = 27; continue;
                        case 4: block = 24; continue;
                        case 5: block = 23; continue;
                        case 6: block = 22; continue;
                        case 7: block = 21; continue;
                        case 8: block = 16; continue;
                        case 9: block = 15; continue;
                        case 10: block = 14; continue;
                        case 11: block = 13; continue;
                        case 12: block = 2; continue;
                    }
                case 1:
                    api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "[";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    i2 = 58;
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    i0 = 93;
                    i0 = ((api.java.lang.String) arg1).lastIndexOf(i0);
                    i3 = -1;
                    if (i0 == i3) { block = 8; continue; }
                case 4:
                    iA2 = ((api.java.lang.String) arg1).indexOf(i2, i0);
                    if (iA2 <= i3) { block = 6; continue; }
                case 5:
                    iA2 = iA2 + 1;
                    arg2 = ((api.java.lang.String) arg1).substring(iA2);
                    iA2 = api.java.lang.Integer.parseInt(arg2);
                    block = 7; continue;
                case 6:
                    iA2 = i1;
                case 7:
                    o2 = api.java.net.InetSocketAddress.$allocate();
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
                    ((api.java.net.InetSocketAddress) o2).$init(arg1, iA2);
                    return o2;
                case 8:
                    o0 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getParser();
                    o1 = "Bracketed IPv6 address must contain closing bracket";
                    o2 = api.java.net.InetSocketAddress.class;
                    ((api.com.fasterxml.jackson.databind.exc.InvalidFormatException) o0).$init(arg2, o1, arg1, o2);
                    throw (Throwable) o0;
                case 9:
                    iA2 = ((api.java.lang.String) arg1).indexOf(i2);
                    if (iA2 < 0) { block = 12; continue; }
                case 10:
                    i0 = iA2 + 1;
                    i2 = ((api.java.lang.String) arg1).indexOf(i2, i0);
                    if (i2 >= 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.java.lang.String) arg1).substring(i0);
                    i0 = api.java.lang.Integer.parseInt(o0);
                    o2 = api.java.net.InetSocketAddress.$allocate();
                    arg1 = ((api.java.lang.String) arg1).substring(i1, iA2);
                    ((api.java.net.InetSocketAddress) o2).$init(arg1, i0);
                    return o2;
                case 12:
                    arg2 = api.java.net.InetSocketAddress.$allocate();
                    ((api.java.net.InetSocketAddress) arg2).$init(arg1, i1);
                    return arg2;
                case 13:
                    arg1 = api.java.net.InetAddress.getByName(arg1);
                    return arg1;
                case 14:
                    arg1 = api.java.util.TimeZone.getTimeZone(arg1);
                    return arg1;
                case 15:
                    arg1 = api.java.nio.charset.Charset.forName(arg1);
                    return arg1;
                case 16:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) self)._firstHyphenOrUnderscore(arg1);
                    if (iA2 >= 0) { block = 18; continue; }
                case 17:
                    arg2 = api.java.util.Locale.$allocate();
                    ((api.java.util.Locale) arg2).$init(arg1);
                    return arg2;
                case 18:
                    o0 = ((api.java.lang.String) arg1).substring(i1, iA2);
                    iA2 = iA2 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(iA2);
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) self)._firstHyphenOrUnderscore(arg1);
                    if (iA2 >= 0) { block = 20; continue; }
                case 19:
                    arg2 = api.java.util.Locale.$allocate();
                    ((api.java.util.Locale) arg2).$init(o0, arg1);
                    return arg2;
                case 20:
                    o1 = ((api.java.lang.String) arg1).substring(i1, iA2);
                    o2 = api.java.util.Locale.$allocate();
                    iA2 = iA2 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(iA2);
                    ((api.java.util.Locale) o2).$init(o0, o1, arg1);
                    return o2;
                case 21:
                    arg1 = api.java.util.regex.Pattern.compile(arg1);
                    return arg1;
                case 22:
                    arg1 = api.java.util.Currency.getInstance(arg1);
                    return arg1;
                case 23:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getTypeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg2).constructFromCanonical(arg1);
                    return arg1;
                case 24:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findClass(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    return arg1;
                case 26:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._valueClass;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o1, arg1, o0);
                    return arg1;
                case 27:
                    arg1 = api.java.net.URI.create(arg1);
                    return arg1;
                case 28:
                    arg2 = api.java.net.URL.$allocate();
                    ((api.java.net.URL) arg2).$init(arg1);
                    return arg2;
                case 29:
                    arg2 = api.java.io.File.$allocate();
                    ((api.java.io.File) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** _deserializeFromEmptyStringDefault(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeFromEmptyStringDefault(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) self).getEmptyValue(arg1);
        return arg1;
    }

    /** _firstHyphenOrUnderscore(Ljava/lang/String;)I */
    public static int _firstHyphenOrUnderscore(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 95;
                    if (i2 == i3) { block = 6; continue; }
                case 3:
                    i3 = 45;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
                case 7:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer$Std) self)._kind;
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 8;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$parent$getEmptyValue(arg1);
                    return arg1;
                case 3:
                    arg1 = api.java.util.Locale.ROOT;
                    return arg1;
                case 4:
                    arg1 = "";
                    arg1 = api.java.net.URI.create(arg1);
                    return arg1;
            }
        }
    }
}
