package lowered.com.fasterxml.jackson.core.io;

/** UTF32Reader.java (com.fasterxml.jackson.core.io.UTF32Reader) */
public final class UTF32Reader {
    public static final int LAST_VALID_UNICODE_CHAR = 1114111;
    public static char NC;
    public boolean _bigEndian;
    /** [B */
    public byte[] _buffer;
    public int _byteCount;
    public int _charCount;
    /** Lcom/fasterxml/jackson/core/io/IOContext; */
    public Object _context;
    /** Ljava/io/InputStream; */
    public Object _in;
    public int _length;
    public boolean _managedBuffers;
    public int _ptr;
    public char _surrogate;
    /** [C */
    public char[] _tmpBuf;

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;Ljava/io/InputStream;[BIIZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.Reader) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._surrogate = i0;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._context = arg1;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._in = arg2;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer = arg3;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr = arg4;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length = arg5;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._bigEndian = arg6;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._managedBuffers = i0;
                    return;
            }
        }
    }

    /** freeBuffers()V */
    public static void freeBuffers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer = o1;
                    o1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._context;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseReadIOBuffer(o0);
                case 2:
                    return;
            }
        }
    }

    /** loadMore(I)Z */
    public static int loadMore(Object self, int arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._byteCount;
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length;
                    i1 = i1 - arg1;
                    i0 = i0 + i1;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._byteCount = i0;
                    i0 = -1;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg1 <= 0) { block = 4; continue; }
                case 1:
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr;
                    if (i3 <= 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer;
                    api.java.lang.System.arraycopy(o4, i3, o4, i2, arg1);
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr = i2;
                case 3:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length = arg1;
                    block = 14; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._in;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    arg1 = i0;
                    block = 7; continue;
                case 6:
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer;
                    arg1 = ((api.java.io.InputStream) oA1).read(o3);
                case 7:
                    if (arg1 >= i1) { block = 13; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length = i2;
                    if (arg1 >= 0) { block = 12; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._managedBuffers;
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).freeBuffers();
                case 11:
                    return i2;
                case 12:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).reportStrangeStream();
                case 13:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length = arg1;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length;
                    i2 = 4;
                    if (arg1 >= i2) { block = 25; continue; }
                case 15:
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._in;
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    arg1 = i0;
                    block = 18; continue;
                case 17:
                    o4 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i5 = i5 - arg1;
                    arg1 = ((api.java.io.InputStream) o3).read(o4, arg1, i5);
                case 18:
                    if (arg1 >= i1) { block = 24; continue; }
                case 19:
                    if (arg1 >= 0) { block = 23; continue; }
                case 20:
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._managedBuffers;
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).freeBuffers();
                case 22:
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).reportUnexpectedEOF(i3, i2);
                case 23:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).reportStrangeStream();
                case 24:
                    i2 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length;
                    i2 = i2 + arg1;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length = i2;
                    block = 14; continue;
                case 25:
                    return i1;
            }
        }
    }

    /** reportBounds([CII)V */
    public static void reportBounds(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int iA1 = 0;
        o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "read(buf,";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        oA2 = ",";
        ((api.java.lang.StringBuilder) o1).append(oA2);
        ((api.java.lang.StringBuilder) o1).append(arg3);
        oA2 = "), cbuf[";
        ((api.java.lang.StringBuilder) o1).append(oA2);
        iA1 = java.lang.reflect.Array.getLength(arg1);
        ((api.java.lang.StringBuilder) o1).append(iA1);
        arg1 = "]";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** reportInvalid(IILjava/lang/String;)V */
    public static void reportInvalid(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._byteCount;
        i1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr;
        i0 = i0 + i1;
        i0 = i0 + -1;
        i1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._charCount;
        i1 = i1 + arg2;
        oA2 = api.java.io.CharConversionException.$allocate();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Invalid UTF-32 character 0x";
        ((api.java.lang.StringBuilder) o2).append(o3);
        oA1 = api.java.lang.Integer.toHexString(arg1);
        ((api.java.lang.StringBuilder) o2).append(oA1);
        ((api.java.lang.StringBuilder) o2).append(arg3);
        oA1 = " at char #";
        ((api.java.lang.StringBuilder) o2).append(oA1);
        ((api.java.lang.StringBuilder) o2).append(i1);
        oA1 = ", byte #";
        ((api.java.lang.StringBuilder) o2).append(oA1);
        ((api.java.lang.StringBuilder) o2).append(i0);
        oA1 = ")";
        ((api.java.lang.StringBuilder) o2).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.java.io.CharConversionException) oA2).$init(oA1);
        throw (Throwable) oA2;
    }

    /** reportStrangeStream()V */
    public static void reportStrangeStream(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.io.IOException.$allocate();
        o1 = "Strange I/O stream, returned 0 bytes on read";
        ((api.java.io.IOException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** reportUnexpectedEOF(II)V */
    public static void reportUnexpectedEOF(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._byteCount;
        i0 = i0 + arg1;
        i1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._charCount;
        o2 = api.java.io.CharConversionException.$allocate();
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Unexpected EOF in the middle of a 4-byte UTF-32 char: got ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(arg1);
        oA1 = ", needed ";
        ((api.java.lang.StringBuilder) o3).append(oA1);
        ((api.java.lang.StringBuilder) o3).append(arg2);
        oA1 = ", at char #";
        ((api.java.lang.StringBuilder) o3).append(oA1);
        ((api.java.lang.StringBuilder) o3).append(i1);
        oA1 = ", byte #";
        ((api.java.lang.StringBuilder) o3).append(oA1);
        ((api.java.lang.StringBuilder) o3).append(i0);
        oA1 = ")";
        ((api.java.lang.StringBuilder) o3).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.java.io.CharConversionException) o2).$init(oA1);
        throw (Throwable) o2;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._in;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._in = o1;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).freeBuffers();
                    ((api.java.io.InputStream) o0).close();
                case 2:
                    return;
            }
        }
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._tmpBuf;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = new char[i1];
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._tmpBuf = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._tmpBuf;
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).read(o0, i2, i1);
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    i0 = -1;
                    return i0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._tmpBuf;
                    i0 = ((char[]) o0)[i2];
                    return i0;
            }
        }
    }

    /** read([CII)I */
    public static int read$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer;
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 1;
                    if (arg3 >= i0) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    if (arg2 < 0) { block = 6; continue; }
                case 5:
                    i0 = arg2 + arg3;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 <= i2) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).reportBounds(arg1, arg2, arg3);
                case 7:
                    arg3 = arg3 + arg2;
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._surrogate;
                    i2 = 4;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i1 = arg2 + 1;
                    ((char[]) arg1)[arg2] = (char) i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._surrogate = i0;
                    block = 15; continue;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length;
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr;
                    i0 = i0 - i3;
                    if (i0 >= i2) { block = 14; continue; }
                case 10:
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).loadMore(i0);
                    if (i3 != 0) { block = 14; continue; }
                case 11:
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length;
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr;
                    i0 = i0 - i1;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).reportUnexpectedEOF(i0, i2);
                case 14:
                    i1 = arg2;
                case 15:
                    i0 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._length;
                    i0 = i0 - i2;
                case 16:
                    if (i1 >= arg3) { block = 30; continue; }
                case 17:
                    i2 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr;
                    i3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._bigEndian;
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer;
                    i4 = ((byte[]) o3)[i2];
                    i4 = i4 << 8;
                    i5 = i2 + 1;
                    i5 = ((byte[]) o3)[i5];
                    i5 = i5 & 255;
                    i4 = i4 | i5;
                    i5 = i2 + 2;
                    i5 = ((byte[]) o3)[i5];
                    i5 = i5 & 255;
                    i5 = i5 << 8;
                    i6 = i2 + 3;
                    i3 = ((byte[]) o3)[i6];
                    i3 = i3 & 255;
                    i3 = i3 | i5;
                    block = 20; continue;
                case 19:
                    o3 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._buffer;
                    i4 = ((byte[]) o3)[i2];
                    i4 = i4 & 255;
                    i5 = i2 + 1;
                    i5 = ((byte[]) o3)[i5];
                    i5 = i5 & 255;
                    i5 = i5 << 8;
                    i4 = i4 | i5;
                    i5 = i2 + 2;
                    i5 = ((byte[]) o3)[i5];
                    i5 = i5 & 255;
                    i6 = i2 + 3;
                    i3 = ((byte[]) o3)[i6];
                    i3 = i3 << 8;
                    i3 = i3 | i5;
                    i7 = i4;
                    i4 = i3;
                    i3 = i7;
                case 20:
                    i2 = i2 + 4;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr = i2;
                    if (i4 == 0) { block = 27; continue; }
                case 21:
                    i2 = 65535;
                    i2 = i2 & i4;
                    i4 = i2 + -1;
                    i5 = 16;
                    i4 = i4 << i5;
                    i3 = i3 | i4;
                    if (i2 <= i5) { block = 23; continue; }
                case 22:
                    i2 = i1 - arg2;
                    i4 = 0x10ffff;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = " (above 0x%08x)";
                    o4 = api.java.lang.String.format(o5, o4);
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self).reportInvalid(i3, i2, o4);
                case 23:
                    i2 = i1 + 1;
                    i4 = i3 >> 10;
                    i5 = 55296;
                    i4 = i4 + i5;
                    i4 = (char) i4;
                    ((char[]) arg1)[i1] = (char) i4;
                    i1 = i3 & 1023;
                    i4 = 56320;
                    i1 = i1 | i4;
                    if (i2 < arg3) { block = 26; continue; }
                case 24:
                    iA1 = (char) i3;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._surrogate = iA1;
                case 25:
                    i1 = i2;
                    block = 30; continue;
                case 26:
                    i3 = i1;
                    i1 = i2;
                case 27:
                    i2 = i1 + 1;
                    i3 = (char) i3;
                    ((char[]) arg1)[i1] = (char) i3;
                    i1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._ptr;
                    if (i1 <= i0) { block = 29; continue; }
                case 28:
                    block = 25; continue;
                case 29:
                    i1 = i2;
                    block = 16; continue;
                case 30:
                    i1 = i1 - arg2;
                    iA1 = ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._charCount;
                    iA1 = iA1 + i1;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) self)._charCount = iA1;
                    return i1;
            }
        }
    }
}
