package lowered.com.fasterxml.jackson.core;

/** StreamWriteCapability.java (com.fasterxml.jackson.core.StreamWriteCapability) */
public final class StreamWriteCapability {
    /** [Lcom/fasterxml/jackson/core/StreamWriteCapability; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/StreamWriteCapability; */
    public static Object CAN_WRITE_BINARY_NATIVELY;
    /** Lcom/fasterxml/jackson/core/StreamWriteCapability; */
    public static Object CAN_WRITE_FORMATTED_NUMBERS;
    public boolean _defaultState;
    public int _mask;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.core.StreamWriteCapability.$allocate();
        o1 = "CAN_WRITE_BINARY_NATIVELY";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.StreamWriteCapability) o0).$init(o1, i2, i2);
        api.com.fasterxml.jackson.core.StreamWriteCapability.CAN_WRITE_BINARY_NATIVELY = o0;
        o1 = api.com.fasterxml.jackson.core.StreamWriteCapability.$allocate();
        o3 = "CAN_WRITE_FORMATTED_NUMBERS";
        i4 = 1;
        ((api.com.fasterxml.jackson.core.StreamWriteCapability) o1).$init(o3, i4, i2);
        api.com.fasterxml.jackson.core.StreamWriteCapability.CAN_WRITE_FORMATTED_NUMBERS = o1;
        o0 = new api.com.fasterxml.jackson.core.StreamWriteCapability[] {(api.com.fasterxml.jackson.core.StreamWriteCapability) o0, (api.com.fasterxml.jackson.core.StreamWriteCapability) o1};
        api.com.fasterxml.jackson.core.StreamWriteCapability.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.StreamWriteCapability) self)._defaultState = arg3;
        iA1 = 1;
        arg2 = ((api.java.lang.Enum) self).ordinal();
        iA1 = iA1 << arg2;
        ((api.com.fasterxml.jackson.core.StreamWriteCapability) self)._mask = iA1;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/StreamWriteCapability; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.StreamWriteCapability.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.StreamWriteCapability.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/StreamWriteCapability; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.StreamWriteCapability.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_StreamWriteCapability$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.StreamWriteCapability[].class);
        return o0;
    }

    /** enabledByDefault()Z */
    public static int enabledByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.StreamWriteCapability) self)._defaultState;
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
                    i0 = ((api.com.fasterxml.jackson.core.StreamWriteCapability) self)._mask;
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
        i0 = ((api.com.fasterxml.jackson.core.StreamWriteCapability) self)._mask;
        return i0;
    }
}
