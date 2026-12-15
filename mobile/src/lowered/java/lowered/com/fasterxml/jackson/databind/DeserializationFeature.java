package lowered.com.fasterxml.jackson.databind;

/** DeserializationFeature.java (com.fasterxml.jackson.databind.DeserializationFeature) */
public final class DeserializationFeature {
    /** [Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object ACCEPT_EMPTY_STRING_AS_NULL_OBJECT;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object ACCEPT_FLOAT_AS_INT;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object ACCEPT_SINGLE_VALUE_AS_ARRAY;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object ADJUST_DATES_TO_CONTEXT_TIME_ZONE;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object EAGER_DESERIALIZER_FETCH;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_IGNORED_PROPERTIES;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_INVALID_SUBTYPE;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_MISSING_CREATOR_PROPERTIES;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_NULL_CREATOR_PROPERTIES;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_NULL_FOR_PRIMITIVES;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_NUMBERS_FOR_ENUMS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_READING_DUP_TREE_KEY;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_TRAILING_TOKENS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_UNKNOWN_PROPERTIES;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object FAIL_ON_UNRESOLVED_OBJECT_IDS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object READ_DATE_TIMESTAMPS_AS_NANOSECONDS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object READ_ENUMS_USING_TO_STRING;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object READ_UNKNOWN_ENUM_VALUES_AS_NULL;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object UNWRAP_ROOT_VALUE;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object UNWRAP_SINGLE_VALUE_ARRAYS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object USE_BIG_DECIMAL_FOR_FLOATS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object USE_BIG_INTEGER_FOR_INTS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object USE_JAVA_ARRAY_FOR_JSON_ARRAY;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object USE_LONG_FOR_INTS;
    /** Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object WRAP_EXCEPTIONS;
    public boolean _defaultState;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o0 = o1;
        o2 = "USE_BIG_DECIMAL_FOR_FLOATS";
        i15 = 0;
        o15 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o1).$init(o2, i15, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS = o1;
        o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o1 = o2;
        o3 = "USE_BIG_INTEGER_FOR_INTS";
        i14 = 1;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o2).$init(o3, i14, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_INTEGER_FOR_INTS = o2;
        o3 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o2 = o3;
        o4 = "USE_LONG_FOR_INTS";
        i5 = 2;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o3).$init(o4, i5, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.USE_LONG_FOR_INTS = o3;
        o4 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o3 = o4;
        o5 = "USE_JAVA_ARRAY_FOR_JSON_ARRAY";
        i6 = 3;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o4).$init(o5, i6, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.USE_JAVA_ARRAY_FOR_JSON_ARRAY = o4;
        o5 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o4 = o5;
        o6 = "FAIL_ON_UNKNOWN_PROPERTIES";
        i7 = 4;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o5).$init(o6, i7, i14);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES = o5;
        o6 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o5 = o6;
        o7 = "FAIL_ON_NULL_FOR_PRIMITIVES";
        i8 = 5;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o6).$init(o7, i8, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES = o6;
        o7 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o6 = o7;
        o8 = "FAIL_ON_NUMBERS_FOR_ENUMS";
        i9 = 6;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o7).$init(o8, i9, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS = o7;
        o8 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o7 = o8;
        o9 = "FAIL_ON_INVALID_SUBTYPE";
        i10 = 7;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o8).$init(o9, i10, i14);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_INVALID_SUBTYPE = o8;
        o9 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o8 = o9;
        o10 = "FAIL_ON_READING_DUP_TREE_KEY";
        i11 = 8;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o9).$init(o10, i11, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY = o9;
        o10 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o9 = o10;
        o11 = "FAIL_ON_IGNORED_PROPERTIES";
        i12 = 9;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o10).$init(o11, i12, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES = o10;
        o11 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o10 = o11;
        o12 = "FAIL_ON_UNRESOLVED_OBJECT_IDS";
        i13 = 10;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o11).$init(o12, i13, i14);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS = o11;
        o12 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o11 = o12;
        o13 = "FAIL_ON_MISSING_CREATOR_PROPERTIES";
        i14 = 11;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o12).$init(o13, i14, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES = o12;
        o13 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o12 = o13;
        o14 = "FAIL_ON_NULL_CREATOR_PROPERTIES";
        o28 = o0;
        i0 = 12;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o13).$init(o14, i0, i15);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES = o13;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o13 = o0;
        o14 = "FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY";
        i15 = 13;
        o29 = o1;
        i1 = 1;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o14, i15, i1);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o14 = o0;
        o15 = "FAIL_ON_TRAILING_TOKENS";
        i1 = 14;
        o30 = o2;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o15, i1, i2);
        api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        i1 = i2;
        o15 = o0;
        o2 = "WRAP_EXCEPTIONS";
        i1 = 15;
        o31 = o3;
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o2, i1, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o16 = o0;
        o1 = "ACCEPT_SINGLE_VALUE_AS_ARRAY";
        i2 = 16;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o17 = o0;
        o1 = "UNWRAP_SINGLE_VALUE_ARRAYS";
        i2 = 17;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o18 = o0;
        o1 = "UNWRAP_ROOT_VALUE";
        i2 = 18;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_ROOT_VALUE = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o19 = o0;
        o1 = "ACCEPT_EMPTY_STRING_AS_NULL_OBJECT";
        i2 = 19;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o20 = o0;
        o1 = "ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT";
        i2 = 20;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o21 = o0;
        o1 = "ACCEPT_FLOAT_AS_INT";
        i2 = 21;
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_FLOAT_AS_INT = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o22 = o0;
        o1 = "READ_ENUMS_USING_TO_STRING";
        i2 = 22;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.READ_ENUMS_USING_TO_STRING = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o23 = o0;
        o1 = "READ_UNKNOWN_ENUM_VALUES_AS_NULL";
        i2 = 23;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o24 = o0;
        o1 = "READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE";
        i2 = 24;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o25 = o0;
        o1 = "READ_DATE_TIMESTAMPS_AS_NANOSECONDS";
        i2 = 25;
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o26 = o0;
        o1 = "ADJUST_DATES_TO_CONTEXT_TIME_ZONE";
        i2 = 26;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE = o0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$allocate();
        o27 = o0;
        o1 = "EAGER_DESERIALIZER_FETCH";
        i2 = 27;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.DeserializationFeature.EAGER_DESERIALIZER_FETCH = o0;
        o0 = o28;
        o1 = o29;
        o2 = o30;
        o3 = o31;
        o0 = new api.com.fasterxml.jackson.databind.DeserializationFeature[] {(api.com.fasterxml.jackson.databind.DeserializationFeature) o0, (api.com.fasterxml.jackson.databind.DeserializationFeature) o1, (api.com.fasterxml.jackson.databind.DeserializationFeature) o2, (api.com.fasterxml.jackson.databind.DeserializationFeature) o3, (api.com.fasterxml.jackson.databind.DeserializationFeature) o4, (api.com.fasterxml.jackson.databind.DeserializationFeature) o5, (api.com.fasterxml.jackson.databind.DeserializationFeature) o6, (api.com.fasterxml.jackson.databind.DeserializationFeature) o7, (api.com.fasterxml.jackson.databind.DeserializationFeature) o8, (api.com.fasterxml.jackson.databind.DeserializationFeature) o9, (api.com.fasterxml.jackson.databind.DeserializationFeature) o10, (api.com.fasterxml.jackson.databind.DeserializationFeature) o11, (api.com.fasterxml.jackson.databind.DeserializationFeature) o12, (api.com.fasterxml.jackson.databind.DeserializationFeature) o13, (api.com.fasterxml.jackson.databind.DeserializationFeature) o14, (api.com.fasterxml.jackson.databind.DeserializationFeature) o15, (api.com.fasterxml.jackson.databind.DeserializationFeature) o16, (api.com.fasterxml.jackson.databind.DeserializationFeature) o17, (api.com.fasterxml.jackson.databind.DeserializationFeature) o18, (api.com.fasterxml.jackson.databind.DeserializationFeature) o19, (api.com.fasterxml.jackson.databind.DeserializationFeature) o20, (api.com.fasterxml.jackson.databind.DeserializationFeature) o21, (api.com.fasterxml.jackson.databind.DeserializationFeature) o22, (api.com.fasterxml.jackson.databind.DeserializationFeature) o23, (api.com.fasterxml.jackson.databind.DeserializationFeature) o24, (api.com.fasterxml.jackson.databind.DeserializationFeature) o25, (api.com.fasterxml.jackson.databind.DeserializationFeature) o26, (api.com.fasterxml.jackson.databind.DeserializationFeature) o27};
        api.com.fasterxml.jackson.databind.DeserializationFeature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) self)._defaultState = arg3;
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.databind.DeserializationFeature) self)._mask = iA1;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationFeature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/DeserializationFeature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_DeserializationFeature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationFeature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) self)._mask;
        return i0;
    }
}
