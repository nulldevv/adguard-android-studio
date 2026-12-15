package lowered.com.fasterxml.jackson.core;

/** JsonParser.java (com.fasterxml.jackson.core.JsonParser$Feature) */
public final class JsonParser$Feature {
    /** [Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_COMMENTS;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_MISSING_VALUES;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_NON_NUMERIC_NUMBERS;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_NUMERIC_LEADING_ZEROS;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_SINGLE_QUOTES;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_TRAILING_COMMA;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_UNQUOTED_CONTROL_CHARS;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_UNQUOTED_FIELD_NAMES;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object ALLOW_YAML_COMMENTS;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object AUTO_CLOSE_SOURCE;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object IGNORE_UNDEFINED;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object INCLUDE_SOURCE_IN_LOCATION;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object STRICT_DUPLICATE_DETECTION;
    public boolean _defaultState;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o1 = "AUTO_CLOSE_SOURCE";
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.core.JsonParser$Feature.AUTO_CLOSE_SOURCE = o0;
        o1 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o4 = "ALLOW_COMMENTS";
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o1).$init(o4, i3, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_COMMENTS = o1;
        o4 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o5 = "ALLOW_YAML_COMMENTS";
        i6 = 2;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o4).$init(o5, i6, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_YAML_COMMENTS = o4;
        o5 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o6 = "ALLOW_UNQUOTED_FIELD_NAMES";
        i7 = 3;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o5).$init(o6, i7, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_FIELD_NAMES = o5;
        o6 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o7 = "ALLOW_SINGLE_QUOTES";
        i8 = 4;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o6).$init(o7, i8, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES = o6;
        o7 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o8 = "ALLOW_UNQUOTED_CONTROL_CHARS";
        i9 = 5;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o7).$init(o8, i9, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_CONTROL_CHARS = o7;
        o8 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o9 = "ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER";
        i10 = 6;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o8).$init(o9, i10, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER = o8;
        o9 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o10 = "ALLOW_NUMERIC_LEADING_ZEROS";
        i11 = 7;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o9).$init(o10, i11, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NUMERIC_LEADING_ZEROS = o9;
        o10 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o11 = "ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS";
        i12 = 8;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o10).$init(o11, i12, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS = o10;
        o11 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o12 = "ALLOW_NON_NUMERIC_NUMBERS";
        i13 = 9;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o11).$init(o12, i13, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS = o11;
        o12 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o13 = "ALLOW_MISSING_VALUES";
        i14 = 10;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o12).$init(o13, i14, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_MISSING_VALUES = o12;
        o13 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o14 = "ALLOW_TRAILING_COMMA";
        i15 = 11;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o13).$init(o14, i15, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_TRAILING_COMMA = o13;
        o14 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o15 = "STRICT_DUPLICATE_DETECTION";
        i3 = 12;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o14).$init(o15, i3, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.STRICT_DUPLICATE_DETECTION = o14;
        o15 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o3 = "IGNORE_UNDEFINED";
        o16 = o14;
        i14 = 13;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o15).$init(o3, i14, i2);
        api.com.fasterxml.jackson.core.JsonParser$Feature.IGNORE_UNDEFINED = o15;
        o14 = api.com.fasterxml.jackson.core.JsonParser$Feature.$allocate();
        o2 = "INCLUDE_SOURCE_IN_LOCATION";
        i3 = 14;
        o17 = o15;
        i15 = 1;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) o14).$init(o2, i3, i15);
        api.com.fasterxml.jackson.core.JsonParser$Feature.INCLUDE_SOURCE_IN_LOCATION = o14;
        o2 = o4;
        o3 = o5;
        o4 = o6;
        o5 = o7;
        o6 = o8;
        o7 = o9;
        o8 = o10;
        o9 = o11;
        o10 = o12;
        o11 = o13;
        o12 = o16;
        o13 = o17;
        o0 = new api.com.fasterxml.jackson.core.JsonParser$Feature[] {(api.com.fasterxml.jackson.core.JsonParser$Feature) o0, (api.com.fasterxml.jackson.core.JsonParser$Feature) o1, (api.com.fasterxml.jackson.core.JsonParser$Feature) o2, (api.com.fasterxml.jackson.core.JsonParser$Feature) o3, (api.com.fasterxml.jackson.core.JsonParser$Feature) o4, (api.com.fasterxml.jackson.core.JsonParser$Feature) o5, (api.com.fasterxml.jackson.core.JsonParser$Feature) o6, (api.com.fasterxml.jackson.core.JsonParser$Feature) o7, (api.com.fasterxml.jackson.core.JsonParser$Feature) o8, (api.com.fasterxml.jackson.core.JsonParser$Feature) o9, (api.com.fasterxml.jackson.core.JsonParser$Feature) o10, (api.com.fasterxml.jackson.core.JsonParser$Feature) o11, (api.com.fasterxml.jackson.core.JsonParser$Feature) o12, (api.com.fasterxml.jackson.core.JsonParser$Feature) o13, (api.com.fasterxml.jackson.core.JsonParser$Feature) o14};
        api.com.fasterxml.jackson.core.JsonParser$Feature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) self)._mask = iA1;
        ((api.com.fasterxml.jackson.core.JsonParser$Feature) self)._defaultState = arg3;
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
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o4).enabledByDefault();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o4).getMask();
                    i3 = i3 | i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonParser$Feature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_JsonParser$Feature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.JsonParser$Feature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) self)._mask;
        return i0;
    }
}
