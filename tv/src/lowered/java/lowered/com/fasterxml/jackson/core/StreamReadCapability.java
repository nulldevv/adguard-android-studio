package lowered.com.fasterxml.jackson.core;

/** StreamReadCapability.java (com.fasterxml.jackson.core.StreamReadCapability) */
public final class StreamReadCapability {
    /** [Lcom/fasterxml/jackson/core/StreamReadCapability; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/StreamReadCapability; */
    public static Object DUPLICATE_PROPERTIES;
    /** Lcom/fasterxml/jackson/core/StreamReadCapability; */
    public static Object SCALARS_AS_OBJECTS;
    /** Lcom/fasterxml/jackson/core/StreamReadCapability; */
    public static Object UNTYPED_SCALARS;
    public boolean _defaultState;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.core.StreamReadCapability.$allocate();
        o1 = "DUPLICATE_PROPERTIES";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.StreamReadCapability) o0).$init(o1, i2, i2);
        api.com.fasterxml.jackson.core.StreamReadCapability.DUPLICATE_PROPERTIES = o0;
        o1 = api.com.fasterxml.jackson.core.StreamReadCapability.$allocate();
        o3 = "SCALARS_AS_OBJECTS";
        i4 = 1;
        ((api.com.fasterxml.jackson.core.StreamReadCapability) o1).$init(o3, i4, i2);
        api.com.fasterxml.jackson.core.StreamReadCapability.SCALARS_AS_OBJECTS = o1;
        o3 = api.com.fasterxml.jackson.core.StreamReadCapability.$allocate();
        o4 = "UNTYPED_SCALARS";
        i5 = 2;
        ((api.com.fasterxml.jackson.core.StreamReadCapability) o3).$init(o4, i5, i2);
        api.com.fasterxml.jackson.core.StreamReadCapability.UNTYPED_SCALARS = o3;
        o0 = new api.com.fasterxml.jackson.core.StreamReadCapability[] {(api.com.fasterxml.jackson.core.StreamReadCapability) o0, (api.com.fasterxml.jackson.core.StreamReadCapability) o1, (api.com.fasterxml.jackson.core.StreamReadCapability) o3};
        api.com.fasterxml.jackson.core.StreamReadCapability.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.StreamReadCapability) self)._defaultState = arg3;
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.core.StreamReadCapability) self)._mask = iA1;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/StreamReadCapability; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.StreamReadCapability.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.StreamReadCapability.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/StreamReadCapability; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.StreamReadCapability.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_StreamReadCapability$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.StreamReadCapability[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.StreamReadCapability) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.core.StreamReadCapability) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.core.StreamReadCapability) self)._mask;
        return i0;
    }
}
