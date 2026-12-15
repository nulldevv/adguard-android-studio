package lowered.com.fasterxml.jackson.core;

/** JsonGenerator.java (com.fasterxml.jackson.core.JsonGenerator$Feature) */
public final class JsonGenerator$Feature {
    /** [Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object AUTO_CLOSE_JSON_CONTENT;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object AUTO_CLOSE_TARGET;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object ESCAPE_NON_ASCII;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object FLUSH_PASSED_TO_STREAM;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object IGNORE_UNKNOWN;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object QUOTE_FIELD_NAMES;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object QUOTE_NON_NUMERIC_NUMBERS;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object STRICT_DUPLICATE_DETECTION;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object WRITE_BIGDECIMAL_AS_PLAIN;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object WRITE_NUMBERS_AS_STRINGS;
    public boolean _defaultState;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o1 = "AUTO_CLOSE_TARGET";
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.AUTO_CLOSE_TARGET = o0;
        o1 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o4 = "AUTO_CLOSE_JSON_CONTENT";
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o1).$init(o4, i3, i3);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.AUTO_CLOSE_JSON_CONTENT = o1;
        o4 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o5 = "FLUSH_PASSED_TO_STREAM";
        i6 = 2;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o4).$init(o5, i6, i3);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM = o4;
        o5 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o6 = "QUOTE_FIELD_NAMES";
        i7 = 3;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o5).$init(o6, i7, i3);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_FIELD_NAMES = o5;
        o6 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o7 = "QUOTE_NON_NUMERIC_NUMBERS";
        i8 = 4;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o6).$init(o7, i8, i3);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_NON_NUMERIC_NUMBERS = o6;
        o7 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o3 = "ESCAPE_NON_ASCII";
        i8 = 5;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o7).$init(o3, i8, i2);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII = o7;
        o8 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o3 = "WRITE_NUMBERS_AS_STRINGS";
        i9 = 6;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o8).$init(o3, i9, i2);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS = o8;
        o9 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o3 = "WRITE_BIGDECIMAL_AS_PLAIN";
        i10 = 7;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o9).$init(o3, i10, i2);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_BIGDECIMAL_AS_PLAIN = o9;
        o10 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o3 = "STRICT_DUPLICATE_DETECTION";
        i11 = 8;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o10).$init(o3, i11, i2);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION = o10;
        o11 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$allocate();
        o3 = "IGNORE_UNKNOWN";
        i12 = 9;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o11).$init(o3, i12, i2);
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.IGNORE_UNKNOWN = o11;
        o2 = o4;
        o3 = o5;
        o4 = o6;
        o5 = o7;
        o6 = o8;
        o7 = o9;
        o8 = o10;
        o9 = o11;
        o0 = new api.com.fasterxml.jackson.core.JsonGenerator$Feature[] {(api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o1, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o2, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o3, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o4, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o5, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o6, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o7, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o8, (api.com.fasterxml.jackson.core.JsonGenerator$Feature) o9};
        api.com.fasterxml.jackson.core.JsonGenerator$Feature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) self)._defaultState = arg3;
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) self)._mask = iA1;
        return;
    }

    /** collectDefaults()I */
    public static int collectDefaults() throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o4).enabledByDefault();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o4).getMask();
                    i3 = i3 | i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonGenerator$Feature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_JsonGenerator$Feature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.JsonGenerator$Feature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) self)._defaultState;
        return i0;
    }

    /** enabledIn(I)Z */
    public static int enabledIn(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) self)._mask;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** getMask()I */
    public static int getMask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) self)._mask;
        return i0;
    }
}
