package lowered.com.fasterxml.jackson.core.format;

/** InputAccessor.java (com.fasterxml.jackson.core.format.InputAccessor$Std) */
public final class InputAccessor$Std {
    /** [B */
    public byte[] _buffer;
    public int _bufferedEnd;
    public int _bufferedStart;
    /** Ljava/io/InputStream; */
    public Object _in;
    public int _ptr;

    /** <init>(Ljava/io/InputStream;[B)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._in = arg1;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._buffer = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedStart = iA1;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr = iA1;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedEnd = iA1;
        return;
    }

    /** <init>([B)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self).$init(arg1, i1, i0);
        return;
    }

    /** <init>([BII)V */
    public static void initialize$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._in = o0;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._buffer = arg1;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr = arg2;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedStart = arg2;
        arg2 = arg2 + arg3;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedEnd = arg2;
        return;
    }

    /** createMatcher(Lcom/fasterxml/jackson/core/JsonFactory;Lcom/fasterxml/jackson/core/format/MatchStrength;)Lcom/fasterxml/jackson/core/format/DataFormatMatcher; */
    public static Object createMatcher(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        o7 = api.com.fasterxml.jackson.core.format.DataFormatMatcher.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._in;
        o2 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._buffer;
        i3 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedStart;
        i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedEnd;
        i4 = i0 - i3;
        o0 = o7;
        o5 = arg1;
        o6 = arg2;
        ((api.com.fasterxml.jackson.core.format.DataFormatMatcher) o0).$init(o1, o2, i3, i4, o5, o6);
        return o7;
    }

    /** hasMoreBytes()Z */
    public static int hasMoreBytes(Object self) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr;
                    i1 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedEnd;
                    i2 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._in;
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._buffer;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i5 = i5 - i0;
                    if (i5 >= i2) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    i0 = ((api.java.io.InputStream) o1).read(o4, i0, i5);
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedEnd;
                    i1 = i1 + i0;
                    ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedEnd = i1;
                    return i2;
            }
        }
    }

    /** nextByte()B */
    public static int nextByte(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr;
                    i1 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self).hasMoreBytes();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.io.EOFException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed auto-detect: could not read more than ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " bytes (max buffer size: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._buffer;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.EOFException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._buffer;
                    i1 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr = i2;
                    i0 = ((byte[]) o0)[i1];
                    return i0;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._bufferedStart;
        ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) self)._ptr = i0;
        return;
    }
}
