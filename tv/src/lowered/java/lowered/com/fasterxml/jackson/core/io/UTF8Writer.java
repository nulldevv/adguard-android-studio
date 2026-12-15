package lowered.com.fasterxml.jackson.core.io;

/** UTF8Writer.java (com.fasterxml.jackson.core.io.UTF8Writer) */
public final class UTF8Writer {
    public static final int SURR1_FIRST = 55296;
    public static final int SURR1_LAST = 56319;
    public static final int SURR2_FIRST = 56320;
    public static final int SURR2_LAST = 57343;
    /** Lcom/fasterxml/jackson/core/io/IOContext; */
    public Object _context;
    /** Ljava/io/OutputStream; */
    public Object _out;
    /** [B */
    public byte[] _outBuffer;
    public int _outBufferEnd;
    public int _outPtr;
    public int _surrogate;

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.io.Writer) self).$init();
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._context = arg1;
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out = arg2;
        arg1 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).allocWriteEncodingBuffer();
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer = arg1;
        iA1 = java.lang.reflect.Array.getLength(arg1);
        iA1 = iA1 + -4;
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBufferEnd = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = iA1;
        return;
    }

    /** illegalSurrogate(I)V */
    public static void illegalSurrogate(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.java.io.IOException.$allocate();
        oA0 = api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogateDesc(arg1);
        ((api.java.io.IOException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** illegalSurrogateDesc(I)Ljava/lang/String; */
    public static Object illegalSurrogateDesc(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x10ffff;
                    o1 = "Illegal character point (0x";
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA0 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    oA0 = ") to output; max is 0x10FFFF as per RFC 4627";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
                case 2:
                    i0 = 55296;
                    if (arg1 < i0) { block = 6; continue; }
                case 3:
                    i0 = 56319;
                    o1 = ")";
                    if (arg1 > i0) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Unmatched first part of surrogate pair (0x";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    oA0 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Unmatched second part of surrogate pair (0x";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    oA0 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA0 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    oA0 = ") to output";
                    ((api.java.lang.StringBuilder) o0).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
            }
        }
    }

    /** append(C)Ljava/io/Writer; */
    public static Object append(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).write(arg1);
        return self;
    }

    /** append(C)Ljava/lang/Appendable; */
    public static Object append$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).append(arg1);
        return oA1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr;
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    ((api.java.io.OutputStream) o0).write(o3, i2, i1);
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i2;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out = o1;
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer = o1;
                    o1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._context;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseWriteEncodingBuffer(o3);
                case 5:
                    ((api.java.io.OutputStream) o0).close();
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate;
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate = i2;
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogate(i0);
                case 7:
                    return;
            }
        }
    }

    /** convertSurrogate(I)I */
    public static int convertSurrogate(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate = i1;
                    i1 = 56320;
                    if (arg1 < i1) { block = 3; continue; }
                case 1:
                    i2 = 57343;
                    if (arg1 > i2) { block = 3; continue; }
                case 2:
                    i2 = 55296;
                    i0 = i0 - i2;
                    i0 = i0 << 10;
                    i2 = 0x10000;
                    i0 = i0 + i2;
                    arg1 = arg1 - i1;
                    i0 = i0 + arg1;
                    return i0;
                case 3:
                    o1 = api.java.io.IOException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Broken surrogate pair: first char 0x";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ", second 0x";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    oA1 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = "; illegal combination";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.IOException) o1).$init(oA1);
                    throw (Throwable) o1;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr;
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i3 = 0;
                    o3 = null;
                    ((api.java.io.OutputStream) o0).write(o2, i3, i1);
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i3;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out;
                    ((api.java.io.OutputStream) o0).flush();
                case 4:
                    return;
            }
        }
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).convertSurrogate(arg1);
                    block = 7; continue;
                case 2:
                    i0 = 55296;
                    if (arg1 < i0) { block = 7; continue; }
                case 3:
                    i0 = 57343;
                    if (arg1 > i0) { block = 7; continue; }
                case 4:
                    i0 = 56319;
                    if (arg1 <= i0) { block = 6; continue; }
                case 5:
                    api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogate(arg1);
                case 6:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate = arg1;
                    return;
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr;
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBufferEnd;
                    if (i0 < i1) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out;
                    o2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i3 = 0;
                    o3 = null;
                    ((api.java.io.OutputStream) o1).write(o2, i3, i0);
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i3;
                case 9:
                    i0 = 128;
                    if (arg1 >= i0) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i2;
                    arg1 = (byte) arg1;
                    ((byte[]) o0)[i1] = (byte) arg1;
                    block = 19; continue;
                case 11:
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr;
                    i2 = 2048;
                    if (arg1 >= i2) { block = 13; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i3 = i1 + 1;
                    i4 = arg1 >> 6;
                    i4 = i4 | 192;
                    i4 = (byte) i4;
                    ((byte[]) o2)[i1] = (byte) i4;
                    i1 = i1 + 2;
                    arg1 = arg1 & 63;
                    arg1 = arg1 | i0;
                    arg1 = (byte) arg1;
                    ((byte[]) o2)[i3] = (byte) arg1;
                    block = 18; continue;
                case 13:
                    i2 = 65535;
                    if (arg1 > i2) { block = 15; continue; }
                case 14:
                    o2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i3 = i1 + 1;
                    i4 = arg1 >> 12;
                    i4 = i4 | 224;
                    i4 = (byte) i4;
                    ((byte[]) o2)[i1] = (byte) i4;
                    i4 = i1 + 2;
                    i5 = arg1 >> 6;
                    i5 = i5 & 63;
                    i5 = i5 | i0;
                    i5 = (byte) i5;
                    ((byte[]) o2)[i3] = (byte) i5;
                    i1 = i1 + 3;
                    arg1 = arg1 & 63;
                    arg1 = arg1 | i0;
                    arg1 = (byte) arg1;
                    ((byte[]) o2)[i4] = (byte) arg1;
                    block = 18; continue;
                case 15:
                    i2 = 0x10ffff;
                    if (arg1 <= i2) { block = 17; continue; }
                case 16:
                    api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogate(arg1);
                case 17:
                    o2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i3 = i1 + 1;
                    i4 = arg1 >> 18;
                    i4 = i4 | 240;
                    i4 = (byte) i4;
                    ((byte[]) o2)[i1] = (byte) i4;
                    i4 = i1 + 2;
                    i5 = arg1 >> 12;
                    i5 = i5 & 63;
                    i5 = i5 | i0;
                    i5 = (byte) i5;
                    ((byte[]) o2)[i3] = (byte) i5;
                    i3 = i1 + 3;
                    i5 = arg1 >> 6;
                    i5 = i5 & 63;
                    i5 = i5 | i0;
                    i5 = (byte) i5;
                    ((byte[]) o2)[i4] = (byte) i5;
                    i1 = i1 + 4;
                    arg1 = arg1 & 63;
                    arg1 = arg1 | i0;
                    arg1 = (byte) arg1;
                    ((byte[]) o2)[i3] = (byte) arg1;
                case 18:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i1;
                case 19:
                    return;
            }
        }
    }

    /** write(Ljava/lang/String;)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.java.lang.String) arg1).length();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).write(arg1, i1, i0);
        return;
    }

    /** write(Ljava/lang/String;II)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg3 >= i0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg3 != i0) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.String) arg1).charAt(arg2);
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).write(iA1);
                case 3:
                    return;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate;
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    i0 = arg2 + 1;
                    arg2 = ((api.java.lang.String) arg1).charAt(arg2);
                    arg3 = arg3 + -1;
                    arg2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).convertSurrogate(arg2);
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).write(arg2);
                    arg2 = i0;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr;
                    o1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBufferEnd;
                    arg3 = arg3 + arg2;
                case 7:
                    if (arg2 >= arg3) { block = 33; continue; }
                case 8:
                    if (i0 < i2) { block = 10; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out;
                    i4 = 0;
                    o4 = null;
                    ((api.java.io.OutputStream) o3).write(o1, i4, i0);
                    i0 = i4;
                case 10:
                    i3 = arg2 + 1;
                    arg2 = ((api.java.lang.String) arg1).charAt(arg2);
                    i4 = 128;
                    if (arg2 >= i4) { block = 19; continue; }
                case 11:
                    i5 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = arg3 - i3;
                    i0 = i2 - i5;
                    if (arg2 <= i0) { block = 13; continue; }
                case 12:
                    arg2 = i0;
                case 13:
                    i6 = arg2 + i3;
                case 14:
                    arg2 = i3;
                    i0 = i5;
                    if (arg2 < i6) { block = 16; continue; }
                case 15:
                    block = 7; continue;
                case 16:
                    i3 = arg2 + 1;
                    arg2 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (arg2 < i4) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i5 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    block = 14; continue;
                case 19:
                    i5 = 2048;
                    if (arg2 >= i5) { block = 21; continue; }
                case 20:
                    i5 = i0 + 1;
                    i6 = arg2 >> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | i4;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i5] = (byte) arg2;
                    block = 32; continue;
                case 21:
                    i5 = 55296;
                    if (arg2 < i5) { block = 31; continue; }
                case 22:
                    i5 = 57343;
                    if (arg2 <= i5) { block = 24; continue; }
                case 23:
                    block = 31; continue;
                case 24:
                    i5 = 56319;
                    if (arg2 <= i5) { block = 26; continue; }
                case 25:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i0;
                    api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogate(arg2);
                case 26:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate = arg2;
                    if (i3 < arg3) { block = 28; continue; }
                case 27:
                    block = 33; continue;
                case 28:
                    arg2 = i3 + 1;
                    i3 = ((api.java.lang.String) arg1).charAt(i3);
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).convertSurrogate(i3);
                    i5 = 0x10ffff;
                    if (i3 <= i5) { block = 30; continue; }
                case 29:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i0;
                    api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogate(i3);
                case 30:
                    i5 = i0 + 1;
                    i6 = i3 >> 18;
                    i6 = i6 | 240;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i6 = i0 + 2;
                    i7 = i3 >> 12;
                    i7 = i7 & 63;
                    i7 = i7 | i4;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i5] = (byte) i7;
                    i5 = i0 + 3;
                    i7 = i3 >> 6;
                    i7 = i7 & 63;
                    i7 = i7 | i4;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i6] = (byte) i7;
                    i0 = i0 + 4;
                    i3 = i3 & 63;
                    i3 = i3 | i4;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i5] = (byte) i3;
                    block = 7; continue;
                case 31:
                    i5 = i0 + 1;
                    i6 = arg2 >> 12;
                    i6 = i6 | 224;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i6 = i0 + 2;
                    i7 = arg2 >> 6;
                    i7 = i7 & 63;
                    i7 = i7 | i4;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i5] = (byte) i7;
                    i0 = i0 + 3;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | i4;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i6] = (byte) arg2;
                case 32:
                    arg2 = i3;
                    block = 7; continue;
                case 33:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i0;
                    return;
            }
        }
    }

    /** write([C)V */
    public static void write$4(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).write$2(arg1, i1, i0);
        return;
    }

    /** write([CII)V */
    public static void write$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg3 >= i0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg3 != i0) { block = 3; continue; }
                case 2:
                    iA1 = ((char[]) arg1)[arg2];
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).write(iA1);
                case 3:
                    return;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate;
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    i0 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    arg3 = arg3 + -1;
                    arg2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).convertSurrogate(arg2);
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).write(arg2);
                    arg2 = i0;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr;
                    o1 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outBufferEnd;
                    arg3 = arg3 + arg2;
                case 7:
                    if (arg2 >= arg3) { block = 33; continue; }
                case 8:
                    if (i0 < i2) { block = 10; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._out;
                    i4 = 0;
                    o4 = null;
                    ((api.java.io.OutputStream) o3).write(o1, i4, i0);
                    i0 = i4;
                case 10:
                    i3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    i4 = 128;
                    if (arg2 >= i4) { block = 19; continue; }
                case 11:
                    i5 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = arg3 - i3;
                    i0 = i2 - i5;
                    if (arg2 <= i0) { block = 13; continue; }
                case 12:
                    arg2 = i0;
                case 13:
                    i6 = arg2 + i3;
                case 14:
                    arg2 = i3;
                    i0 = i5;
                    if (arg2 < i6) { block = 16; continue; }
                case 15:
                    block = 7; continue;
                case 16:
                    i3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    if (arg2 < i4) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i5 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    block = 14; continue;
                case 19:
                    i5 = 2048;
                    if (arg2 >= i5) { block = 21; continue; }
                case 20:
                    i5 = i0 + 1;
                    i6 = arg2 >> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | i4;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i5] = (byte) arg2;
                    block = 32; continue;
                case 21:
                    i5 = 55296;
                    if (arg2 < i5) { block = 31; continue; }
                case 22:
                    i5 = 57343;
                    if (arg2 <= i5) { block = 24; continue; }
                case 23:
                    block = 31; continue;
                case 24:
                    i5 = 56319;
                    if (arg2 <= i5) { block = 26; continue; }
                case 25:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i0;
                    api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogate(arg2);
                case 26:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._surrogate = arg2;
                    if (i3 < arg3) { block = 28; continue; }
                case 27:
                    block = 33; continue;
                case 28:
                    arg2 = i3 + 1;
                    i3 = ((char[]) arg1)[i3];
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF8Writer) self).convertSurrogate(i3);
                    i5 = 0x10ffff;
                    if (i3 <= i5) { block = 30; continue; }
                case 29:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i0;
                    api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogate(i3);
                case 30:
                    i5 = i0 + 1;
                    i6 = i3 >> 18;
                    i6 = i6 | 240;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i6 = i0 + 2;
                    i7 = i3 >> 12;
                    i7 = i7 & 63;
                    i7 = i7 | i4;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i5] = (byte) i7;
                    i5 = i0 + 3;
                    i7 = i3 >> 6;
                    i7 = i7 & 63;
                    i7 = i7 | i4;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i6] = (byte) i7;
                    i0 = i0 + 4;
                    i3 = i3 & 63;
                    i3 = i3 | i4;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i5] = (byte) i3;
                    block = 7; continue;
                case 31:
                    i5 = i0 + 1;
                    i6 = arg2 >> 12;
                    i6 = i6 | 224;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i6 = i0 + 2;
                    i7 = arg2 >> 6;
                    i7 = i7 & 63;
                    i7 = i7 | i4;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i5] = (byte) i7;
                    i0 = i0 + 3;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | i4;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i6] = (byte) arg2;
                case 32:
                    arg2 = i3;
                    block = 7; continue;
                case 33:
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) self)._outPtr = i0;
                    return;
            }
        }
    }
}
