package lowered.com.fasterxml.jackson.core;

/** JsonToken.java (com.fasterxml.jackson.core.JsonToken) */
public final class JsonToken {
    /** [Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object END_ARRAY;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object END_OBJECT;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object FIELD_NAME;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object NOT_AVAILABLE;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object START_ARRAY;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object START_OBJECT;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object VALUE_EMBEDDED_OBJECT;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object VALUE_FALSE;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object VALUE_NULL;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object VALUE_NUMBER_FLOAT;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object VALUE_NUMBER_INT;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object VALUE_STRING;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object VALUE_TRUE;
    public int _id;
    public boolean _isBoolean;
    public boolean _isNumber;
    public boolean _isScalar;
    public boolean _isStructEnd;
    public boolean _isStructStart;
    public String _serialized;
    /** [B */
    public byte[] _serializedBytes;
    /** [C */
    public char[] _serializedChars;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        i1 = -1;
        o2 = "NOT_AVAILABLE";
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        ((api.com.fasterxml.jackson.core.JsonToken) o0).$init(o2, i3, o4, i1);
        api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE = o0;
        o1 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        i2 = 1;
        o3 = "{";
        o5 = "START_OBJECT";
        ((api.com.fasterxml.jackson.core.JsonToken) o1).$init(o5, i2, o3, i2);
        api.com.fasterxml.jackson.core.JsonToken.START_OBJECT = o1;
        o2 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        i3 = 2;
        o5 = "}";
        o6 = "END_OBJECT";
        ((api.com.fasterxml.jackson.core.JsonToken) o2).$init(o6, i3, o5, i3);
        api.com.fasterxml.jackson.core.JsonToken.END_OBJECT = o2;
        o3 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        i5 = 3;
        o6 = "[";
        o7 = "START_ARRAY";
        ((api.com.fasterxml.jackson.core.JsonToken) o3).$init(o7, i5, o6, i5);
        api.com.fasterxml.jackson.core.JsonToken.START_ARRAY = o3;
        o5 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        i6 = 4;
        o7 = "]";
        o8 = "END_ARRAY";
        ((api.com.fasterxml.jackson.core.JsonToken) o5).$init(o8, i6, o7, i6);
        api.com.fasterxml.jackson.core.JsonToken.END_ARRAY = o5;
        o6 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o7 = "FIELD_NAME";
        i8 = 5;
        ((api.com.fasterxml.jackson.core.JsonToken) o6).$init(o7, i8, o4, i8);
        api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME = o6;
        o7 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o8 = "VALUE_EMBEDDED_OBJECT";
        i9 = 6;
        i10 = 12;
        ((api.com.fasterxml.jackson.core.JsonToken) o7).$init(o8, i9, o4, i10);
        api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT = o7;
        o8 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o11 = "VALUE_STRING";
        i12 = 7;
        ((api.com.fasterxml.jackson.core.JsonToken) o8).$init(o11, i12, o4, i9);
        api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING = o8;
        o9 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o11 = "VALUE_NUMBER_INT";
        i13 = 8;
        ((api.com.fasterxml.jackson.core.JsonToken) o9).$init(o11, i13, o4, i12);
        api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT = o9;
        o11 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o12 = "VALUE_NUMBER_FLOAT";
        i14 = 9;
        ((api.com.fasterxml.jackson.core.JsonToken) o11).$init(o12, i14, o4, i13);
        api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT = o11;
        o12 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o4 = "true";
        o13 = "VALUE_TRUE";
        i15 = 10;
        ((api.com.fasterxml.jackson.core.JsonToken) o12).$init(o13, i15, o4, i14);
        api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE = o12;
        o13 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o4 = "false";
        o14 = "VALUE_FALSE";
        i10 = 11;
        ((api.com.fasterxml.jackson.core.JsonToken) o13).$init(o14, i10, o4, i15);
        api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE = o13;
        o14 = api.com.fasterxml.jackson.core.JsonToken.$allocate();
        o4 = "VALUE_NULL";
        o15 = "null";
        o16 = o13;
        i13 = 12;
        ((api.com.fasterxml.jackson.core.JsonToken) o14).$init(o4, i13, o15, i10);
        api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL = o14;
        o4 = o5;
        o5 = o6;
        o6 = o7;
        o7 = o8;
        o8 = o9;
        o9 = o11;
        o10 = o12;
        o11 = o16;
        o12 = o14;
        o0 = new api.com.fasterxml.jackson.core.JsonToken[] {(api.com.fasterxml.jackson.core.JsonToken) o0, (api.com.fasterxml.jackson.core.JsonToken) o1, (api.com.fasterxml.jackson.core.JsonToken) o2, (api.com.fasterxml.jackson.core.JsonToken) o3, (api.com.fasterxml.jackson.core.JsonToken) o4, (api.com.fasterxml.jackson.core.JsonToken) o5, (api.com.fasterxml.jackson.core.JsonToken) o6, (api.com.fasterxml.jackson.core.JsonToken) o7, (api.com.fasterxml.jackson.core.JsonToken) o8, (api.com.fasterxml.jackson.core.JsonToken) o9, (api.com.fasterxml.jackson.core.JsonToken) o10, (api.com.fasterxml.jackson.core.JsonToken) o11, (api.com.fasterxml.jackson.core.JsonToken) o12};
        api.com.fasterxml.jackson.core.JsonToken.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Enum) self).$init(arg1, arg2);
                    iA1 = 0;
                    arg1 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._serialized = oA2;
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedChars = oA2;
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedBytes = oA2;
                    block = 5; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._serialized = arg3;
                    oA2 = ((api.java.lang.String) arg3).toCharArray();
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedChars = oA2;
                    arg2 = java.lang.reflect.Array.getLength(oA2);
                    arg3 = new byte[arg2];
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedBytes = arg3;
                    iA3 = iA1;
                case 3:
                    if (iA3 >= arg2) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedBytes;
                    o1 = ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedChars;
                    i1 = ((char[]) o1)[iA3];
                    i1 = (byte) i1;
                    ((byte[]) o0)[iA3] = (byte) i1;
                    iA3 = iA3 + 1;
                    block = 3; continue;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._id = arg4;
                    arg2 = 10;
                    iA3 = 1;
                    if (arg4 == arg2) { block = 9; continue; }
                case 6:
                    arg2 = 9;
                    if (arg4 != arg2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg2 = iA1;
                    block = 10; continue;
                case 9:
                    arg2 = iA3;
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._isBoolean = arg2;
                    arg2 = 7;
                    if (arg4 == arg2) { block = 14; continue; }
                case 11:
                    arg2 = 8;
                    if (arg4 != arg2) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    arg2 = iA1;
                    block = 15; continue;
                case 14:
                    arg2 = iA3;
                case 15:
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._isNumber = arg2;
                    if (arg4 == iA3) { block = 19; continue; }
                case 16:
                    arg2 = 3;
                    if (arg4 != arg2) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    arg2 = iA1;
                    block = 20; continue;
                case 19:
                    arg2 = iA3;
                case 20:
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._isStructStart = arg2;
                    i0 = 2;
                    if (arg4 == i0) { block = 24; continue; }
                case 21:
                    i0 = 4;
                    if (arg4 != i0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i0 = iA1;
                    block = 25; continue;
                case 24:
                    i0 = iA3;
                case 25:
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._isStructEnd = i0;
                    if (arg2 != 0) { block = 30; continue; }
                case 26:
                    if (i0 != 0) { block = 30; continue; }
                case 27:
                    arg2 = 5;
                    if (arg4 == arg2) { block = 30; continue; }
                case 28:
                    arg2 = -1;
                    if (arg4 == arg2) { block = 30; continue; }
                case 29:
                    iA1 = iA3;
                case 30:
                    ((api.com.fasterxml.jackson.core.JsonToken) self)._isScalar = iA1;
                    return;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonToken.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_core_JsonToken$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.JsonToken[].class);
        return o0;
    }

    /** asByteArray()[B */
    public static Object asByteArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedBytes;
        return o0;
    }

    /** asCharArray()[C */
    public static Object asCharArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._serializedChars;
        return o0;
    }

    /** asString()Ljava/lang/String; */
    public static Object asString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._serialized;
        return o0;
    }

    /** id()I */
    public static int id(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._id;
        return i0;
    }

    /** isBoolean()Z */
    public static int isBoolean(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._isBoolean;
        return i0;
    }

    /** isNumeric()Z */
    public static int isNumeric(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._isNumber;
        return i0;
    }

    /** isScalarValue()Z */
    public static int isScalarValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._isScalar;
        return i0;
    }

    /** isStructEnd()Z */
    public static int isStructEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._isStructEnd;
        return i0;
    }

    /** isStructStart()Z */
    public static int isStructStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonToken) self)._isStructStart;
        return i0;
    }
}
