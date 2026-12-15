package lowered.com.fasterxml.jackson.databind;

/** SerializationFeature.java (com.fasterxml.jackson.databind.SerializationFeature) */
public final class SerializationFeature {
    /** [Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object CLOSE_CLOSEABLE;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object EAGER_SERIALIZER_FETCH;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object FAIL_ON_EMPTY_BEANS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object FAIL_ON_SELF_REFERENCES;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object FLUSH_AFTER_WRITE_VALUE;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object INDENT_OUTPUT;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object ORDER_MAP_ENTRIES_BY_KEYS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object USE_EQUALITY_FOR_OBJECT_ID;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRAP_EXCEPTIONS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRAP_ROOT_VALUE;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_BIGDECIMAL_AS_PLAIN;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_DATES_AS_TIMESTAMPS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_DATES_WITH_ZONE_ID;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_DATE_KEYS_AS_TIMESTAMPS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_DURATIONS_AS_TIMESTAMPS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_EMPTY_JSON_ARRAYS;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_ENUMS_USING_INDEX;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_ENUMS_USING_TO_STRING;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_ENUM_KEYS_USING_INDEX;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_NULL_MAP_VALUES;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_SELF_REFERENCES_AS_NULL;
    /** Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
    public boolean _defaultState;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        o1 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o0 = o1;
        o2 = "WRAP_ROOT_VALUE";
        i15 = 0;
        o15 = null;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o1).$init(o2, i15, i15);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE = o1;
        o2 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o1 = o2;
        o3 = "INDENT_OUTPUT";
        i14 = 1;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o2).$init(o3, i14, i15);
        api.com.fasterxml.jackson.databind.SerializationFeature.INDENT_OUTPUT = o2;
        o3 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o2 = o3;
        o4 = "FAIL_ON_EMPTY_BEANS";
        i5 = 2;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o3).$init(o4, i5, i14);
        api.com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_EMPTY_BEANS = o3;
        o4 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o3 = o4;
        o5 = "FAIL_ON_SELF_REFERENCES";
        i6 = 3;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o4).$init(o5, i6, i14);
        api.com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_SELF_REFERENCES = o4;
        o5 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o4 = o5;
        o6 = "WRAP_EXCEPTIONS";
        i7 = 4;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o5).$init(o6, i7, i14);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_EXCEPTIONS = o5;
        o6 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o5 = o6;
        o7 = "FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS";
        i8 = 5;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o6).$init(o7, i8, i14);
        api.com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS = o6;
        o7 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o6 = o7;
        o8 = "WRITE_SELF_REFERENCES_AS_NULL";
        i9 = 6;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o7).$init(o8, i9, i15);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SELF_REFERENCES_AS_NULL = o7;
        o8 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o7 = o8;
        o9 = "CLOSE_CLOSEABLE";
        i10 = 7;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o8).$init(o9, i10, i15);
        api.com.fasterxml.jackson.databind.SerializationFeature.CLOSE_CLOSEABLE = o8;
        o9 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o8 = o9;
        o10 = "FLUSH_AFTER_WRITE_VALUE";
        i11 = 8;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o9).$init(o10, i11, i14);
        api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE = o9;
        o10 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o9 = o10;
        o11 = "WRITE_DATES_AS_TIMESTAMPS";
        i12 = 9;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o10).$init(o11, i12, i14);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS = o10;
        o11 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o10 = o11;
        o12 = "WRITE_DATE_KEYS_AS_TIMESTAMPS";
        i13 = 10;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o11).$init(o12, i13, i15);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS = o11;
        o12 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o11 = o12;
        o13 = "WRITE_DATES_WITH_ZONE_ID";
        i14 = 11;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o12).$init(o13, i14, i15);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_WITH_ZONE_ID = o12;
        o13 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o12 = o13;
        o14 = "WRITE_DURATIONS_AS_TIMESTAMPS";
        i15 = 12;
        o25 = o0;
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o13).$init(o14, i15, i0);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DURATIONS_AS_TIMESTAMPS = o13;
        o14 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o13 = o14;
        o15 = "WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS";
        i0 = 13;
        o26 = o1;
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o14).$init(o15, i0, i1);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS = o14;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        i15 = 1;
        o14 = o0;
        o15 = "WRITE_ENUMS_USING_TO_STRING";
        o27 = o2;
        i2 = 14;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o15, i2, i1);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_TO_STRING = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        i2 = 1;
        o15 = o0;
        o2 = "WRITE_ENUMS_USING_INDEX";
        o28 = o3;
        i3 = 15;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o2, i3, i1);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_INDEX = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o16 = o0;
        o2 = "WRITE_ENUM_KEYS_USING_INDEX";
        i3 = 16;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o2, i3, i1);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUM_KEYS_USING_INDEX = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o17 = o0;
        o2 = "WRITE_NULL_MAP_VALUES";
        i3 = 17;
        i1 = 1;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o2, i3, i1);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_NULL_MAP_VALUES = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o18 = o0;
        o2 = "WRITE_EMPTY_JSON_ARRAYS";
        i3 = 18;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o2, i3, i1);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_EMPTY_JSON_ARRAYS = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o19 = o0;
        o1 = "WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED";
        i2 = 19;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o20 = o0;
        o1 = "WRITE_BIGDECIMAL_AS_PLAIN";
        i2 = 20;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_BIGDECIMAL_AS_PLAIN = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o21 = o0;
        o1 = "WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS";
        i2 = 21;
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o22 = o0;
        o1 = "ORDER_MAP_ENTRIES_BY_KEYS";
        i2 = 22;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o23 = o0;
        o1 = "EAGER_SERIALIZER_FETCH";
        i2 = 23;
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.SerializationFeature.EAGER_SERIALIZER_FETCH = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$allocate();
        o24 = o0;
        o1 = "USE_EQUALITY_FOR_OBJECT_ID";
        i2 = 24;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.databind.SerializationFeature.USE_EQUALITY_FOR_OBJECT_ID = o0;
        o0 = o25;
        o1 = o26;
        o2 = o27;
        o3 = o28;
        o0 = new api.com.fasterxml.jackson.databind.SerializationFeature[] {(api.com.fasterxml.jackson.databind.SerializationFeature) o0, (api.com.fasterxml.jackson.databind.SerializationFeature) o1, (api.com.fasterxml.jackson.databind.SerializationFeature) o2, (api.com.fasterxml.jackson.databind.SerializationFeature) o3, (api.com.fasterxml.jackson.databind.SerializationFeature) o4, (api.com.fasterxml.jackson.databind.SerializationFeature) o5, (api.com.fasterxml.jackson.databind.SerializationFeature) o6, (api.com.fasterxml.jackson.databind.SerializationFeature) o7, (api.com.fasterxml.jackson.databind.SerializationFeature) o8, (api.com.fasterxml.jackson.databind.SerializationFeature) o9, (api.com.fasterxml.jackson.databind.SerializationFeature) o10, (api.com.fasterxml.jackson.databind.SerializationFeature) o11, (api.com.fasterxml.jackson.databind.SerializationFeature) o12, (api.com.fasterxml.jackson.databind.SerializationFeature) o13, (api.com.fasterxml.jackson.databind.SerializationFeature) o14, (api.com.fasterxml.jackson.databind.SerializationFeature) o15, (api.com.fasterxml.jackson.databind.SerializationFeature) o16, (api.com.fasterxml.jackson.databind.SerializationFeature) o17, (api.com.fasterxml.jackson.databind.SerializationFeature) o18, (api.com.fasterxml.jackson.databind.SerializationFeature) o19, (api.com.fasterxml.jackson.databind.SerializationFeature) o20, (api.com.fasterxml.jackson.databind.SerializationFeature) o21, (api.com.fasterxml.jackson.databind.SerializationFeature) o22, (api.com.fasterxml.jackson.databind.SerializationFeature) o23, (api.com.fasterxml.jackson.databind.SerializationFeature) o24};
        api.com.fasterxml.jackson.databind.SerializationFeature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.SerializationFeature) self)._defaultState = arg3;
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.databind.SerializationFeature) self)._mask = iA1;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationFeature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_SerializationFeature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationFeature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.SerializationFeature) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationFeature) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.databind.SerializationFeature) self)._mask;
        return i0;
    }
}
