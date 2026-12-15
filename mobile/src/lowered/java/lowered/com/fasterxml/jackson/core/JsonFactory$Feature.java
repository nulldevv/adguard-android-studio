package lowered.com.fasterxml.jackson.core;

/** JsonFactory.java (com.fasterxml.jackson.core.JsonFactory$Feature) */
public final class JsonFactory$Feature {
    /** [Lcom/fasterxml/jackson/core/JsonFactory$Feature; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/JsonFactory$Feature; */
    public static Object CANONICALIZE_FIELD_NAMES;
    /** Lcom/fasterxml/jackson/core/JsonFactory$Feature; */
    public static Object FAIL_ON_SYMBOL_HASH_OVERFLOW;
    /** Lcom/fasterxml/jackson/core/JsonFactory$Feature; */
    public static Object INTERN_FIELD_NAMES;
    /** Lcom/fasterxml/jackson/core/JsonFactory$Feature; */
    public static Object USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING;
    public boolean _defaultState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.$allocate();
        o1 = "INTERN_FIELD_NAMES";
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o0).$init(o1, i2, i3);
        api.com.fasterxml.jackson.core.JsonFactory$Feature.INTERN_FIELD_NAMES = o0;
        o1 = api.com.fasterxml.jackson.core.JsonFactory$Feature.$allocate();
        o2 = "CANONICALIZE_FIELD_NAMES";
        ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o1).$init(o2, i3, i3);
        api.com.fasterxml.jackson.core.JsonFactory$Feature.CANONICALIZE_FIELD_NAMES = o1;
        o2 = api.com.fasterxml.jackson.core.JsonFactory$Feature.$allocate();
        o4 = "FAIL_ON_SYMBOL_HASH_OVERFLOW";
        i5 = 2;
        ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o2).$init(o4, i5, i3);
        api.com.fasterxml.jackson.core.JsonFactory$Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW = o2;
        o4 = api.com.fasterxml.jackson.core.JsonFactory$Feature.$allocate();
        o5 = "USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING";
        i6 = 3;
        ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o4).$init(o5, i6, i3);
        api.com.fasterxml.jackson.core.JsonFactory$Feature.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING = o4;
        o0 = new api.com.fasterxml.jackson.core.JsonFactory$Feature[] {(api.com.fasterxml.jackson.core.JsonFactory$Feature) o0, (api.com.fasterxml.jackson.core.JsonFactory$Feature) o1, (api.com.fasterxml.jackson.core.JsonFactory$Feature) o2, (api.com.fasterxml.jackson.core.JsonFactory$Feature) o4};
        api.com.fasterxml.jackson.core.JsonFactory$Feature.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.JsonFactory$Feature) self)._defaultState = arg3;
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
                    o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o4).enabledByDefault();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o4).getMask();
                    i3 = i3 | i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonFactory$Feature; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonFactory$Feature.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/JsonFactory$Feature; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_JsonFactory$Feature$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.JsonFactory$Feature[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) self).getMask();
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
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = ((api.java.lang.Enum) self).ordinal();
        i0 = i0 << i1;
        return i0;
    }
}
