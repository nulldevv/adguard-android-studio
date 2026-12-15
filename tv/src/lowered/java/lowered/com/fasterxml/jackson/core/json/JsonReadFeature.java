package lowered.com.fasterxml.jackson.core.json;

/** JsonReadFeature.java (com.fasterxml.jackson.core.json.JsonReadFeature) */
public final class JsonReadFeature {
    /** [Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_JAVA_COMMENTS;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_LEADING_ZEROS_FOR_NUMBERS;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_MISSING_VALUES;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_NON_NUMERIC_NUMBERS;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_SINGLE_QUOTES;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_TRAILING_COMMA;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_UNESCAPED_CONTROL_CHARS;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_UNQUOTED_FIELD_NAMES;
    /** Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object ALLOW_YAML_COMMENTS;
    public boolean _defaultState;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public Object _mappedFeature;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        o1 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_COMMENTS;
        o2 = "ALLOW_JAVA_COMMENTS";
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o0).$init(o2, i3, i3, o1);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_JAVA_COMMENTS = o0;
        o1 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i2 = 1;
        o4 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_YAML_COMMENTS;
        o5 = "ALLOW_YAML_COMMENTS";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o1).$init(o5, i2, i3, o4);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_YAML_COMMENTS = o1;
        o2 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i4 = 2;
        o5 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES;
        o6 = "ALLOW_SINGLE_QUOTES";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o2).$init(o6, i4, i3, o5);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_SINGLE_QUOTES = o2;
        o4 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i5 = 3;
        o6 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_FIELD_NAMES;
        o7 = "ALLOW_UNQUOTED_FIELD_NAMES";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o4).$init(o7, i5, i3, o6);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_UNQUOTED_FIELD_NAMES = o4;
        o5 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i6 = 4;
        o7 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_CONTROL_CHARS;
        o8 = "ALLOW_UNESCAPED_CONTROL_CHARS";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o5).$init(o8, i6, i3, o7);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS = o5;
        o6 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i7 = 5;
        o8 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER;
        o9 = "ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o6).$init(o9, i7, i3, o8);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER = o6;
        o7 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i8 = 6;
        o9 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NUMERIC_LEADING_ZEROS;
        o10 = "ALLOW_LEADING_ZEROS_FOR_NUMBERS";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o7).$init(o10, i8, i3, o9);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_LEADING_ZEROS_FOR_NUMBERS = o7;
        o8 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i9 = 7;
        o10 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS;
        o11 = "ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o8).$init(o11, i9, i3, o10);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS = o8;
        o9 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i10 = 8;
        o11 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS;
        o12 = "ALLOW_NON_NUMERIC_NUMBERS";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o9).$init(o12, i10, i3, o11);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_NON_NUMERIC_NUMBERS = o9;
        o10 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i11 = 9;
        o12 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_MISSING_VALUES;
        o13 = "ALLOW_MISSING_VALUES";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o10).$init(o13, i11, i3, o12);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_MISSING_VALUES = o10;
        o11 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$allocate();
        i12 = 10;
        o13 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_TRAILING_COMMA;
        o14 = "ALLOW_TRAILING_COMMA";
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o11).$init(o14, i12, i3, o13);
        api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_TRAILING_COMMA = o11;
        o3 = o4;
        o4 = o5;
        o5 = o6;
        o6 = o7;
        o7 = o8;
        o8 = o9;
        o9 = o10;
        o10 = o11;
        o0 = new api.com.fasterxml.jackson.core.json.JsonReadFeature[] {(api.com.fasterxml.jackson.core.json.JsonReadFeature) o0, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o1, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o2, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o3, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o4, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o5, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o6, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o7, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o8, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o9, (api.com.fasterxml.jackson.core.json.JsonReadFeature) o10};
        api.com.fasterxml.jackson.core.json.JsonReadFeature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/JsonParser$Feature;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) self)._defaultState = arg3;
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) self)._mask = iA1;
        ((api.com.fasterxml.jackson.core.json.JsonReadFeature) self)._mappedFeature = arg4;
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
                    o0 = api.com.fasterxml.jackson.core.json.JsonReadFeature.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o4).enabledByDefault();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o4).getMask();
                    i3 = i3 | i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.json.JsonReadFeature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.json.JsonReadFeature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/json/JsonReadFeature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.json.JsonReadFeature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_json_JsonReadFeature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.json.JsonReadFeature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) self)._mask;
        return i0;
    }

    /** mappedFeature()Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object mappedFeature(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) self)._mappedFeature;
        return o0;
    }
}
