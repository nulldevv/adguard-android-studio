package lowered.com.fasterxml.jackson.core;

/** StreamReadFeature.java (com.fasterxml.jackson.core.StreamReadFeature) */
public final class StreamReadFeature {
    /** [Lcom/fasterxml/jackson/core/StreamReadFeature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/StreamReadFeature; */
    public static Object AUTO_CLOSE_SOURCE;
    /** Lcom/fasterxml/jackson/core/StreamReadFeature; */
    public static Object IGNORE_UNDEFINED;
    /** Lcom/fasterxml/jackson/core/StreamReadFeature; */
    public static Object INCLUDE_SOURCE_IN_LOCATION;
    /** Lcom/fasterxml/jackson/core/StreamReadFeature; */
    public static Object STRICT_DUPLICATE_DETECTION;
    public boolean _defaultState;
    /** Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public Object _mappedFeature;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.core.StreamReadFeature.$allocate();
        i1 = 0;
        o1 = null;
        o2 = api.com.fasterxml.jackson.core.JsonParser$Feature.AUTO_CLOSE_SOURCE;
        o3 = "AUTO_CLOSE_SOURCE";
        ((api.com.fasterxml.jackson.core.StreamReadFeature) o0).$init(o3, i1, o2);
        api.com.fasterxml.jackson.core.StreamReadFeature.AUTO_CLOSE_SOURCE = o0;
        o1 = api.com.fasterxml.jackson.core.StreamReadFeature.$allocate();
        i2 = 1;
        o3 = api.com.fasterxml.jackson.core.JsonParser$Feature.STRICT_DUPLICATE_DETECTION;
        o4 = "STRICT_DUPLICATE_DETECTION";
        ((api.com.fasterxml.jackson.core.StreamReadFeature) o1).$init(o4, i2, o3);
        api.com.fasterxml.jackson.core.StreamReadFeature.STRICT_DUPLICATE_DETECTION = o1;
        o2 = api.com.fasterxml.jackson.core.StreamReadFeature.$allocate();
        i3 = 2;
        o4 = api.com.fasterxml.jackson.core.JsonParser$Feature.IGNORE_UNDEFINED;
        o5 = "IGNORE_UNDEFINED";
        ((api.com.fasterxml.jackson.core.StreamReadFeature) o2).$init(o5, i3, o4);
        api.com.fasterxml.jackson.core.StreamReadFeature.IGNORE_UNDEFINED = o2;
        o3 = api.com.fasterxml.jackson.core.StreamReadFeature.$allocate();
        i4 = 3;
        o5 = api.com.fasterxml.jackson.core.JsonParser$Feature.INCLUDE_SOURCE_IN_LOCATION;
        o6 = "INCLUDE_SOURCE_IN_LOCATION";
        ((api.com.fasterxml.jackson.core.StreamReadFeature) o3).$init(o6, i4, o5);
        api.com.fasterxml.jackson.core.StreamReadFeature.INCLUDE_SOURCE_IN_LOCATION = o3;
        o0 = new api.com.fasterxml.jackson.core.StreamReadFeature[] {(api.com.fasterxml.jackson.core.StreamReadFeature) o0, (api.com.fasterxml.jackson.core.StreamReadFeature) o1, (api.com.fasterxml.jackson.core.StreamReadFeature) o2, (api.com.fasterxml.jackson.core.StreamReadFeature) o3};
        api.com.fasterxml.jackson.core.StreamReadFeature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILcom/fasterxml/jackson/core/JsonParser$Feature;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.StreamReadFeature) self)._mappedFeature = arg3;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg3).getMask();
        ((api.com.fasterxml.jackson.core.StreamReadFeature) self)._mask = iA1;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg3).enabledByDefault();
        ((api.com.fasterxml.jackson.core.StreamReadFeature) self)._defaultState = iA1;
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
                    o0 = api.com.fasterxml.jackson.core.StreamReadFeature.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.com.fasterxml.jackson.core.StreamReadFeature) o4).enabledByDefault();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.StreamReadFeature) o4).getMask();
                    i3 = i3 | i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/StreamReadFeature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.StreamReadFeature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.StreamReadFeature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/StreamReadFeature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.StreamReadFeature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_StreamReadFeature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.StreamReadFeature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.StreamReadFeature) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.core.StreamReadFeature) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.core.StreamReadFeature) self)._mask;
        return i0;
    }

    /** mappedFeature()Lcom/fasterxml/jackson/core/JsonParser$Feature; */
    public static Object mappedFeature(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.StreamReadFeature) self)._mappedFeature;
        return o0;
    }
}
