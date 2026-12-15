package lowered.com.fasterxml.jackson.core.json;

/** JsonWriteFeature.java (com.fasterxml.jackson.core.json.JsonWriteFeature) */
public final class JsonWriteFeature {
    /** [Lcom/fasterxml/jackson/core/json/JsonWriteFeature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/json/JsonWriteFeature; */
    public static Object ESCAPE_NON_ASCII;
    /** Lcom/fasterxml/jackson/core/json/JsonWriteFeature; */
    public static Object QUOTE_FIELD_NAMES;
    /** Lcom/fasterxml/jackson/core/json/JsonWriteFeature; */
    public static Object WRITE_NAN_AS_STRINGS;
    /** Lcom/fasterxml/jackson/core/json/JsonWriteFeature; */
    public static Object WRITE_NUMBERS_AS_STRINGS;
    public boolean _defaultState;
    /** Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public Object _mappedFeature;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.core.json.JsonWriteFeature.$allocate();
        o1 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_FIELD_NAMES;
        o2 = "QUOTE_FIELD_NAMES";
        i3 = 0;
        o3 = null;
        i4 = 1;
        ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o0).$init(o2, i3, i4, o1);
        api.com.fasterxml.jackson.core.json.JsonWriteFeature.QUOTE_FIELD_NAMES = o0;
        o1 = api.com.fasterxml.jackson.core.json.JsonWriteFeature.$allocate();
        o2 = "WRITE_NAN_AS_STRINGS";
        o5 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_NON_NUMERIC_NUMBERS;
        ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o1).$init(o2, i4, i4, o5);
        api.com.fasterxml.jackson.core.json.JsonWriteFeature.WRITE_NAN_AS_STRINGS = o1;
        o2 = api.com.fasterxml.jackson.core.json.JsonWriteFeature.$allocate();
        i4 = 2;
        o5 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
        o6 = "WRITE_NUMBERS_AS_STRINGS";
        ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o2).$init(o6, i4, i3, o5);
        api.com.fasterxml.jackson.core.json.JsonWriteFeature.WRITE_NUMBERS_AS_STRINGS = o2;
        o4 = api.com.fasterxml.jackson.core.json.JsonWriteFeature.$allocate();
        i5 = 3;
        o6 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII;
        o7 = "ESCAPE_NON_ASCII";
        ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o4).$init(o7, i5, i3, o6);
        api.com.fasterxml.jackson.core.json.JsonWriteFeature.ESCAPE_NON_ASCII = o4;
        o0 = new api.com.fasterxml.jackson.core.json.JsonWriteFeature[] {(api.com.fasterxml.jackson.core.json.JsonWriteFeature) o0, (api.com.fasterxml.jackson.core.json.JsonWriteFeature) o1, (api.com.fasterxml.jackson.core.json.JsonWriteFeature) o2, (api.com.fasterxml.jackson.core.json.JsonWriteFeature) o4};
        api.com.fasterxml.jackson.core.json.JsonWriteFeature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/JsonGenerator$Feature;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) self)._defaultState = arg3;
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) self)._mask = iA1;
        ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) self)._mappedFeature = arg4;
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
                    o0 = api.com.fasterxml.jackson.core.json.JsonWriteFeature.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o4).enabledByDefault();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o4).getMask();
                    i3 = i3 | i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/json/JsonWriteFeature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.json.JsonWriteFeature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.json.JsonWriteFeature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/json/JsonWriteFeature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.json.JsonWriteFeature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_json_JsonWriteFeature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.json.JsonWriteFeature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) self)._mask;
        return i0;
    }

    /** mappedFeature()Lcom/fasterxml/jackson/core/JsonGenerator$Feature; */
    public static Object mappedFeature(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) self)._mappedFeature;
        return o0;
    }
}
