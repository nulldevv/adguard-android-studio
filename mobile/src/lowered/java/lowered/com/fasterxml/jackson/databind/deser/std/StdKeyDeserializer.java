package lowered.com.fasterxml.jackson.databind.deser.std;

/** StdKeyDeserializer.java (com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) */
public final class StdKeyDeserializer {
    public static final int TYPE_BOOLEAN = 1;
    public static final int TYPE_BYTE = 2;
    public static final int TYPE_BYTE_ARRAY = 17;
    public static final int TYPE_CALENDAR = 11;
    public static final int TYPE_CHAR = 4;
    public static final int TYPE_CLASS = 15;
    public static final int TYPE_CURRENCY = 16;
    public static final int TYPE_DATE = 10;
    public static final int TYPE_DOUBLE = 8;
    public static final int TYPE_FLOAT = 7;
    public static final int TYPE_INT = 5;
    public static final int TYPE_LOCALE = 9;
    public static final int TYPE_LONG = 6;
    public static final int TYPE_SHORT = 3;
    public static final int TYPE_URI = 13;
    public static final int TYPE_URL = 14;
    public static final int TYPE_UUID = 12;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/std/FromStringDeserializer; */
    public Object _deser;
    /** Ljava/lang/Class; */
    public Object _keyClass;
    public int _kind;

    /** <init>(ILjava/lang/Class;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(ILjava/lang/Class;Lcom/fasterxml/jackson/databind/deser/std/FromStringDeserializer;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.KeyDeserializer) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._kind = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._deser = arg3;
        return;
    }

    /** forType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/deser/std/StdKeyDeserializer; */
    public static Object forType(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.class;
                    if (arg1 == o0) { block = 41; continue; }
                case 1:
                    o0 = api.java.lang.Object.class;
                    if (arg1 == o0) { block = 41; continue; }
                case 2:
                    o0 = api.java.lang.CharSequence.class;
                    if (arg1 == o0) { block = 41; continue; }
                case 3:
                    o0 = api.java.io.Serializable.class;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    block = 41; continue;
                case 5:
                    o0 = api.java.util.UUID.class;
                    if (arg1 != o0) { block = 7; continue; }
                case 6:
                    i0 = 12;
                    block = 39; continue;
                case 7:
                    o0 = api.java.lang.Integer.class;
                    if (arg1 != o0) { block = 9; continue; }
                case 8:
                    i0 = 5;
                    block = 39; continue;
                case 9:
                    o0 = api.java.lang.Long.class;
                    if (arg1 != o0) { block = 11; continue; }
                case 10:
                    i0 = 6;
                    block = 39; continue;
                case 11:
                    o0 = api.java.util.Date.class;
                    if (arg1 != o0) { block = 13; continue; }
                case 12:
                    i0 = 10;
                    block = 39; continue;
                case 13:
                    o0 = api.java.util.Calendar.class;
                    if (arg1 != o0) { block = 15; continue; }
                case 14:
                    i0 = 11;
                    block = 39; continue;
                case 15:
                    o0 = api.java.lang.Boolean.class;
                    if (arg1 != o0) { block = 17; continue; }
                case 16:
                    i0 = 1;
                    block = 39; continue;
                case 17:
                    o0 = api.java.lang.Byte.class;
                    if (arg1 != o0) { block = 19; continue; }
                case 18:
                    i0 = 2;
                    block = 39; continue;
                case 19:
                    o0 = api.java.lang.Character.class;
                    if (arg1 != o0) { block = 21; continue; }
                case 20:
                    i0 = 4;
                    block = 39; continue;
                case 21:
                    o0 = api.java.lang.Short.class;
                    if (arg1 != o0) { block = 23; continue; }
                case 22:
                    i0 = 3;
                    block = 39; continue;
                case 23:
                    o0 = api.java.lang.Float.class;
                    if (arg1 != o0) { block = 25; continue; }
                case 24:
                    i0 = 7;
                    block = 39; continue;
                case 25:
                    o0 = api.java.lang.Double.class;
                    if (arg1 != o0) { block = 27; continue; }
                case 26:
                    i0 = 8;
                    block = 39; continue;
                case 27:
                    o0 = api.java.net.URI.class;
                    if (arg1 != o0) { block = 29; continue; }
                case 28:
                    i0 = 13;
                    block = 39; continue;
                case 29:
                    o0 = api.java.net.URL.class;
                    if (arg1 != o0) { block = 31; continue; }
                case 30:
                    i0 = 14;
                    block = 39; continue;
                case 31:
                    o0 = api.java.lang.Class.class;
                    if (arg1 != o0) { block = 33; continue; }
                case 32:
                    i0 = 15;
                    block = 39; continue;
                case 33:
                    o0 = api.java.util.Locale.class;
                    if (arg1 != o0) { block = 35; continue; }
                case 34:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer.findDeserializer(o0);
                    o1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer.$allocate();
                    i2 = 9;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) o1).$init(i2, arg1, o0);
                    return o1;
                case 35:
                    o0 = api.java.util.Currency.class;
                    if (arg1 != o0) { block = 37; continue; }
                case 36:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer.findDeserializer(o0);
                    o1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer.$allocate();
                    i2 = 16;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) o1).$init(i2, arg1, o0);
                    return o1;
                case 37:
                    o0 = byte[].class;
                    if (arg1 != o0) { block = 40; continue; }
                case 38:
                    i0 = 17;
                case 39:
                    o1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) o1).$init(i0, arg1);
                    return o1;
                case 40:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 41:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$StringKD.forType(arg1);
                    return arg1;
            }
        }
    }

    /** _parse(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _parse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._kind;
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 1: block = 42; continue;
                        case 2: block = 37; continue;
                        case 3: block = 32; continue;
                        case 4: block = 29; continue;
                        case 5: block = 28; continue;
                        case 6: block = 27; continue;
                        case 7: block = 26; continue;
                        case 8: block = 25; continue;
                        case 9: block = 22; continue;
                        case 10: block = 21; continue;
                        case 11: block = 20; continue;
                        case 12: block = 17; continue;
                        case 13: block = 14; continue;
                        case 14: block = 11; continue;
                        case 15: block = 8; continue;
                        case 16: block = 5; continue;
                        case 17: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Internal error: unknown key type ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getConfig();
                        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getBase64Variant();
                        arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) o0).decode(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    o0 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._weirdKey(arg2, arg1, o0);
                    return arg1;
                case 5:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._deser;
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) o0)._deserialize(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    o0 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._weirdKey(arg2, arg1, o0);
                    return arg1;
                case 8:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findClass(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    return arg1;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    o2 = "unable to parse key as Class";
                    o1 = new api.java.lang.Object[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o0, arg1, o2, o1);
                    return arg1;
                case 11:
                    try {
                        o0 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) o0).$init(arg1);
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return o0;
                case 13:
                    o0 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._weirdKey(arg2, arg1, o0);
                    return arg1;
                case 14:
                    try {
                        arg1 = api.java.net.URI.create(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    return arg1;
                case 16:
                    o0 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._weirdKey(arg2, arg1, o0);
                    return arg1;
                case 17:
                    try {
                        arg1 = api.java.util.UUID.fromString(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    return arg1;
                case 19:
                    o0 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._weirdKey(arg2, arg1, o0);
                    return arg1;
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).parseDate(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).constructCalendar(arg1);
                    return arg1;
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).parseDate(arg1);
                    return arg1;
                case 22:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._deser;
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) o0)._deserialize(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    return arg1;
                case 24:
                    o0 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._weirdKey(arg2, arg1, o0);
                    return arg1;
                case 25:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._parseDouble(arg1));
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                    return arg1;
                case 26:
                    lA1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._parseDouble(arg1));
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA1));
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
                case 27:
                    lA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._parseLong(arg1);
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    return arg1;
                case 28:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._parseInt(arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 29:
                    i0 = ((api.java.lang.String) arg1).length();
                    i2 = 1;
                    if (i0 != i2) { block = 31; continue; }
                case 30:
                    iA1 = ((api.java.lang.String) arg1).charAt(i1);
                    arg1 = api.java.lang.Character.valueOf(iA1);
                    return arg1;
                case 31:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    o2 = "can only convert 1-character Strings";
                    o1 = new api.java.lang.Object[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o0, arg1, o2, o1);
                    return arg1;
                case 32:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._parseInt(arg1);
                    i2 = -32768;
                    if (i0 < i2) { block = 36; continue; }
                case 33:
                    i2 = 32767;
                    if (i0 <= i2) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    iA1 = (short) i0;
                    arg1 = api.java.lang.Short.valueOf(iA1);
                    return arg1;
                case 36:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    o2 = "overflow, value cannot be represented as 16-bit value";
                    o1 = new api.java.lang.Object[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o0, arg1, o2, o1);
                    return arg1;
                case 37:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._parseInt(arg1);
                    i2 = -128;
                    if (i0 < i2) { block = 41; continue; }
                case 38:
                    i2 = 255;
                    if (i0 <= i2) { block = 40; continue; }
                case 39:
                    block = 41; continue;
                case 40:
                    iA1 = (byte) i0;
                    arg1 = api.java.lang.Byte.valueOf(iA1);
                    return arg1;
                case 41:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    o2 = "overflow, value cannot be represented as 8-bit value";
                    o1 = new api.java.lang.Object[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o0, arg1, o2, o1);
                    return arg1;
                case 42:
                    o0 = "true";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 44:
                    o0 = "false";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 46:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    o2 = "value not \'true\' or \'false\'";
                    o1 = new api.java.lang.Object[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o0, arg1, o2, o1);
                    return arg1;
            }
        }
    }

    /** _parseDouble(Ljava/lang/String;)D */
    public static double _parseDouble(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseDouble(arg1));
        return Double.longBitsToDouble(l0);
    }

    /** _parseInt(Ljava/lang/String;)I */
    public static int _parseInt(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.java.lang.Integer.parseInt(arg1);
        return iA1;
    }

    /** _parseLong(Ljava/lang/String;)J */
    public static long _parseLong(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = api.java.lang.Long.parseLong(arg1);
        return l0;
    }

    /** _weirdKey(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/Object; */
    public static Object _weirdKey(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
        arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg3);
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
        o1 = "problem: %s";
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdKey(o0, arg2, o1, arg3);
        return arg1;
    }

    /** deserializeKey(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeKey(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._parse(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getConfig();
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).isEnabled(o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "not a valid representation";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o0, arg1, o2, o1);
                    return arg1;
                case 9:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o0};
                    o2 = "not a valid representation, problem: (%s) %s";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o1, arg1, o2, o0);
                    return arg1;
            }
        }
    }

    /** getKeyClass()Ljava/lang/Class; */
    public static Object getKeyClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
        return o0;
    }
}
