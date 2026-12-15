package lowered.com.fasterxml.jackson.databind.deser.std;

/** UUIDDeserializer.java (com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) */
public final class UUIDDeserializer {
    /** [I */
    public static int[] HEX_DIGITS;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 127;
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer.HEX_DIGITS = o0;
                    i1 = -1;
                    api.java.util.Arrays.fill$2(o0, i1);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 10;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer.HEX_DIGITS;
                    i3 = i1 + 48;
                    ((int[]) o2)[i3] = i1;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    i1 = 6;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer.HEX_DIGITS;
                    i2 = i0 + 97;
                    i3 = i0 + 10;
                    ((int[]) o1)[i2] = i3;
                    i2 = i0 + 65;
                    ((int[]) o1)[i2] = i3;
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.UUID.class;
        ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self).$init(o0);
        return;
    }

    /** _badFormat(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/UUID; */
    public static Object _badFormat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o2 = "UUID has to be represented by standard 36-char representation";
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(o0, arg1, o2, o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.UUID.class);
        return arg1;
    }

    /** _fromBytes([BLcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/UUID; */
    public static Object _fromBytes(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 16;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg2 = api.java.util.UUID.$allocate();
                    i0 = 0;
                    o0 = null;
                    l0 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer._long(arg1, i0);
                    i2 = 8;
                    l2 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer._long(arg1, i2);
                    ((api.java.util.UUID) arg2).$init(l0, l2);
                    return arg2;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getParser();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Can only construct UUIDs from byte[16]; got ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " bytes";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.from(arg2, o0, arg1, o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _int([BI)I */
    public static int _int(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = ((byte[]) arg1)[arg2];
        i0 = i0 << 24;
        i1 = arg2 + 1;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 16;
        i0 = i0 | i1;
        i1 = arg2 + 2;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 8;
        i0 = i0 | i1;
        arg2 = arg2 + 3;
        iA0 = ((byte[]) arg1)[arg2];
        iA0 = iA0 & 255;
        iA0 = iA0 | i0;
        return iA0;
    }

    /** _long([BI)J */
    public static long _long(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i2 = 0, iA0 = 0;
        long l0 = 0L, lA0 = 0L;
        i0 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer._int(arg1, arg2);
        l0 = (long) i0;
        i2 = 32;
        l0 = l0 << i2;
        arg2 = arg2 + 4;
        iA0 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer._int(arg1, arg2);
        lA0 = (long) iA0;
        lA0 = lA0 << i2;
        lA0 = lA0 >>> i2;
        lA0 = lA0 | l0;
        return lA0;
    }

    /** _badChar(Ljava/lang/String;ILcom/fasterxml/jackson/databind/DeserializationContext;C)I */
    public static int _badChar(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA4 = null;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
        o0 = api.java.lang.Character.valueOf(arg4);
        oA4 = api.java.lang.Integer.toHexString(arg4);
        oA4 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) oA4};
        o0 = "Non-hex character \'%c\' (value 0x%s), not valid for UUID String";
        oA4 = api.java.lang.String.format(o0, oA4);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg3).weirdStringException(arg1, oA2, oA4);
        throw (Throwable) arg1;
    }

    /** _deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._deserialize(arg1, arg2);
        return arg1;
    }

    /** _deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/UUID; */
    public static Object _deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l0 = 0L, l4 = 0L, l7 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 36;
                    i2 = 24;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) o0).decode(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._fromBytes(arg1, arg2);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._badFormat(arg1, arg2);
                    return arg1;
                case 4:
                    i0 = 8;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 45;
                    if (i0 != i1) { block = 8; continue; }
                case 5:
                    i0 = 13;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    if (i0 != i1) { block = 8; continue; }
                case 6:
                    i0 = 18;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    i0 = 23;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._badFormat(arg1, arg2);
                case 9:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).intFromChars(arg1, i0, arg2);
                    l0 = (long) i0;
                    i3 = 32;
                    l0 = l0 << i3;
                    i4 = 9;
                    i4 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).shortFromChars(arg1, i4, arg2);
                    l4 = (long) i4;
                    i6 = 16;
                    l4 = l4 << i6;
                    i7 = 14;
                    i7 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).shortFromChars(arg1, i7, arg2);
                    l7 = (long) i7;
                    l4 = l4 | l7;
                    l0 = l0 + l4;
                    i4 = 19;
                    i4 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).shortFromChars(arg1, i4, arg2);
                    i4 = i4 << i6;
                    i2 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).shortFromChars(arg1, i2, arg2);
                    i2 = i2 | i4;
                    l4 = (long) i2;
                    l4 = l4 << i3;
                    i2 = 28;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).intFromChars(arg1, i2, arg2);
                    lA1 = (long) iA1;
                    lA1 = lA1 << i3;
                    lA1 = lA1 >>> i3;
                    lA1 = lA1 | l4;
                    o2 = api.java.util.UUID.$allocate();
                    ((api.java.util.UUID) o2).$init(l0, lA1);
                    return o2;
            }
        }
    }

    /** _deserializeEmbedded(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _deserializeEmbedded(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._deserializeEmbedded(arg1, arg2);
        return arg1;
    }

    /** _deserializeEmbedded(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/util/UUID; */
    public static Object _deserializeEmbedded$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._fromBytes(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.FromStringDeserializer) self).$parent$_deserializeEmbedded(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.UUID.class);
                    return arg1;
            }
        }
    }

    /** byteFromChars(Ljava/lang/String;ILcom/fasterxml/jackson/databind/DeserializationContext;)I */
    public static int byteFromChars(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).charAt(arg2);
                    i1 = arg2 + 1;
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 127;
                    if (i0 > i3) { block = 4; continue; }
                case 1:
                    if (i2 > i3) { block = 4; continue; }
                case 2:
                    o4 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer.HEX_DIGITS;
                    i5 = ((int[]) o4)[i0];
                    i5 = i5 << 4;
                    i4 = ((int[]) o4)[i2];
                    i4 = i4 | i5;
                    if (i4 < 0) { block = 4; continue; }
                case 3:
                    return i4;
                case 4:
                    if (i0 > i3) { block = 8; continue; }
                case 5:
                    o3 = api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer.HEX_DIGITS;
                    i3 = ((int[]) o3)[i0];
                    if (i3 >= 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._badChar(arg1, i1, arg3, i2);
                    return iA1;
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self)._badChar(arg1, arg2, arg3, i0);
                    return iA1;
            }
        }
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        arg1 = api.java.util.UUID.$allocate();
        l0 = 0L;
        ((api.java.util.UUID) arg1).$init(l0, l0);
        return arg1;
    }

    /** intFromChars(Ljava/lang/String;ILcom/fasterxml/jackson/databind/DeserializationContext;)I */
    public static int intFromChars(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).byteFromChars(arg1, arg2, arg3);
        i0 = i0 << 24;
        i1 = arg2 + 2;
        i1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).byteFromChars(arg1, i1, arg3);
        i1 = i1 << 16;
        i0 = i0 + i1;
        i1 = arg2 + 4;
        i1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).byteFromChars(arg1, i1, arg3);
        i1 = i1 << 8;
        i0 = i0 + i1;
        arg2 = arg2 + 6;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).byteFromChars(arg1, arg2, arg3);
        i0 = i0 + iA1;
        return i0;
    }

    /** shortFromChars(Ljava/lang/String;ILcom/fasterxml/jackson/databind/DeserializationContext;)I */
    public static int shortFromChars(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).byteFromChars(arg1, arg2, arg3);
        i0 = i0 << 8;
        arg2 = arg2 + 2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.std.UUIDDeserializer) self).byteFromChars(arg1, arg2, arg3);
        i0 = i0 + iA1;
        return i0;
    }
}
