package lowered.com.fasterxml.jackson.core.json;

/** UTF8JsonGenerator.java (com.fasterxml.jackson.core.json.UTF8JsonGenerator) */
public final class UTF8JsonGenerator {
    public static final byte BYTE_0 = 48;
    public static final byte BYTE_BACKSLASH = 92;
    public static final byte BYTE_COLON = 58;
    public static final byte BYTE_COMMA = 44;
    public static final byte BYTE_LBRACKET = 91;
    public static final byte BYTE_LCURLY = 123;
    public static final byte BYTE_RBRACKET = 93;
    public static final byte BYTE_RCURLY = 125;
    public static final byte BYTE_u = 117;
    /** [B */
    public static byte[] FALSE_BYTES;
    /** [B */
    public static byte[] HEX_CHARS;
    public static final int MAX_BYTES_TO_BUFFER = 512;
    /** [B */
    public static byte[] NULL_BYTES;
    /** [B */
    public static byte[] TRUE_BYTES;
    public boolean _bufferRecyclable;
    /** [C */
    public char[] _charBuffer;
    public int _charBufferLength;
    /** [B */
    public byte[] _entityBuffer;
    /** [B */
    public byte[] _outputBuffer;
    public int _outputEnd;
    public int _outputMaxContiguous;
    /** Ljava/io/OutputStream; */
    public Object _outputStream;
    public int _outputTail;
    public byte _quoteChar;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.copyHexBytes();
        api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.HEX_CHARS = o0;
        i0 = 4;
        o1 = new byte[i0];
        ((byte[]) o1)[0] = (byte) 110;
        ((byte[]) o1)[1] = (byte) 117;
        ((byte[]) o1)[2] = (byte) 108;
        ((byte[]) o1)[3] = (byte) 108;
        api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.NULL_BYTES = o1;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 116;
        ((byte[]) o0)[1] = (byte) 114;
        ((byte[]) o0)[2] = (byte) 117;
        ((byte[]) o0)[3] = (byte) 101;
        api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.TRUE_BYTES = o0;
        i0 = 5;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 102;
        ((byte[]) o0)[1] = (byte) 97;
        ((byte[]) o0)[2] = (byte) 108;
        ((byte[]) o0)[3] = (byte) 115;
        ((byte[]) o0)[4] = (byte) 101;
        api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.FALSE_BYTES = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/ObjectCodec;Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0;
        i5 = 34;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o0).$init(o1, i2, o3, o4, i5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/ObjectCodec;Ljava/io/OutputStream;C)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self).$init(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream = arg4;
                    arg2 = (byte) arg5;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar = arg2;
                    arg2 = 34;
                    if (arg5 == arg2) { block = 2; continue; }
                case 1:
                    oA2 = api.com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes(arg5);
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes = oA2;
                case 2:
                    arg2 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._bufferRecyclable = arg2;
                    oA2 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).allocWriteEncodingBuffer();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer = oA2;
                    arg2 = java.lang.reflect.Array.getLength(oA2);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd = arg2;
                    arg2 = arg2 >> 3;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous = arg2;
                    arg1 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).allocConcatBuffer();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer = arg1;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBufferLength = iA1;
                    arg1 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII;
                    iA1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 127;
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self).setHighestNonEscapedChar(iA1);
                case 4:
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/ObjectCodec;Ljava/io/OutputStream;C[BIZ)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3, Object arg4, int arg5, Object arg6, int arg7, int arg8) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self).$init(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream = arg4;
                    arg2 = (byte) arg5;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar = arg2;
                    arg2 = 34;
                    if (arg5 == arg2) { block = 2; continue; }
                case 1:
                    oA2 = api.com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes(arg5);
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes = oA2;
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._bufferRecyclable = arg8;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg7;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer = arg6;
                    arg2 = java.lang.reflect.Array.getLength(arg6);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd = arg2;
                    arg2 = arg2 >> 3;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous = arg2;
                    arg1 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).allocConcatBuffer();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer = arg1;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBufferLength = iA1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/ObjectCodec;Ljava/io/OutputStream;[BIZ)V */
    public static void initialize$4(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i7 = 0, i8 = 0;
        i5 = 34;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o6 = arg5;
        i7 = arg6;
        i8 = arg7;
        ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o0).$init(o1, i2, o3, o4, i5, o6, i7, i8);
        return;
    }

    /** _handleLongCustomEscape([BII[BI)I */
    public static int _handleLongCustomEscape(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    i1 = arg2 + i0;
                    i2 = 0;
                    o2 = null;
                    if (i1 <= arg3) { block = 3; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    ((api.java.io.OutputStream) arg1).write(arg4, i2, i0);
                    return arg2;
                case 3:
                    api.java.lang.System.arraycopy(arg4, i2, arg1, arg2, i0);
                    arg2 = arg2 + i0;
                    arg5 = arg5 * 6;
                    arg5 = arg5 + arg2;
                    if (arg5 <= arg3) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    return iA1;
                case 5:
                    return arg2;
            }
        }
    }

    /** _outputMultiByteChar(II)I */
    public static int _outputMultiByteChar(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = 55296;
                    if (arg1 < i1) { block = 3; continue; }
                case 1:
                    i1 = 57343;
                    if (arg1 > i1) { block = 3; continue; }
                case 2:
                    i1 = arg2 + 1;
                    i2 = 92;
                    ((byte[]) o0)[arg2] = (byte) i2;
                    i2 = arg2 + 2;
                    i3 = 117;
                    ((byte[]) o0)[i1] = (byte) i3;
                    i1 = arg2 + 3;
                    o3 = api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.HEX_CHARS;
                    i4 = arg1 >> 12;
                    i4 = i4 & 15;
                    i4 = ((byte[]) o3)[i4];
                    ((byte[]) o0)[i2] = (byte) i4;
                    i2 = arg2 + 4;
                    i4 = arg1 >> 8;
                    i4 = i4 & 15;
                    i4 = ((byte[]) o3)[i4];
                    ((byte[]) o0)[i1] = (byte) i4;
                    i1 = arg2 + 5;
                    i4 = arg1 >> 4;
                    i4 = i4 & 15;
                    i4 = ((byte[]) o3)[i4];
                    ((byte[]) o0)[i2] = (byte) i4;
                    arg2 = arg2 + 6;
                    arg1 = arg1 & 15;
                    arg1 = ((byte[]) o3)[arg1];
                    ((byte[]) o0)[i1] = (byte) arg1;
                    block = 4; continue;
                case 3:
                    i1 = arg2 + 1;
                    i2 = arg1 >> 12;
                    i2 = i2 | 224;
                    i2 = (byte) i2;
                    ((byte[]) o0)[arg2] = (byte) i2;
                    i2 = arg2 + 2;
                    i3 = arg1 >> 6;
                    i3 = i3 & 63;
                    i3 = i3 | 128;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i1] = (byte) i3;
                    arg2 = arg2 + 3;
                    arg1 = arg1 & 63;
                    arg1 = arg1 | 128;
                    arg1 = (byte) arg1;
                    ((byte[]) o0)[i2] = (byte) arg1;
                case 4:
                    return arg2;
            }
        }
    }

    /** _outputRawMultiByteChar(I[CII)I */
    public static int _outputRawMultiByteChar(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 55296;
                    if (arg1 < i0) { block = 6; continue; }
                case 1:
                    i0 = 57343;
                    if (arg1 > i0) { block = 6; continue; }
                case 2:
                    if (arg3 >= arg4) { block = 4; continue; }
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    oA4 = api.java.lang.Integer.valueOf(arg1);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    o0 = "Split surrogate on writeRaw() input (last character): first character 0x%4x";
                    oA4 = api.java.lang.String.format(o0, oA4);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(oA4);
                case 5:
                    iA2 = ((char[]) arg2)[arg3];
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputSurrogates(arg1, iA2);
                    arg3 = arg3 + 1;
                    return arg3;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = arg4 + 1;
                    i1 = arg1 >> 12;
                    i1 = i1 | 224;
                    i1 = (byte) i1;
                    ((byte[]) arg2)[arg4] = (byte) i1;
                    i1 = arg4 + 2;
                    i2 = arg1 >> 6;
                    i2 = i2 & 63;
                    i2 = i2 | 128;
                    i2 = (byte) i2;
                    ((byte[]) arg2)[i0] = (byte) i2;
                    arg4 = arg4 + 3;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg4;
                    arg1 = arg1 & 63;
                    arg1 = arg1 | 128;
                    arg1 = (byte) arg1;
                    ((byte[]) arg2)[i1] = (byte) arg1;
                    return arg3;
            }
        }
    }

    /** _readMore(Ljava/io/InputStream;[BIII)I */
    public static int _readMore(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (arg3 >= arg4) { block = 3; continue; }
                case 2:
                    i1 = i0 + 1;
                    i2 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    ((byte[]) arg2)[i0] = (byte) arg3;
                    i0 = i1;
                    arg3 = i2;
                    block = 1; continue;
                case 3:
                    arg3 = java.lang.reflect.Array.getLength(arg2);
                    arg3 = api.java.lang.Math.min(arg5, arg3);
                case 4:
                    arg4 = arg3 - i0;
                    if (arg4 != 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    arg4 = ((api.java.io.InputStream) arg1).read(arg2, i0, arg4);
                    if (arg4 >= 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    i0 = i0 + arg4;
                    arg4 = 3;
                    if (i0 < arg4) { block = 4; continue; }
                case 9:
                    return i0;
            }
        }
    }

    /** _writeBytes([B)V */
    public static void _writeBytes(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i1 + i0;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    i3 = 0;
                    o3 = null;
                    if (i1 <= i2) { block = 3; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                    i1 = 512;
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    ((api.java.io.OutputStream) o1).write(arg1, i3, i0);
                    return;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, i3, o1, i2, i0);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                    return;
            }
        }
    }

    /** _writeBytes([BII)V */
    public static void _writeBytes$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + arg3;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 3; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                    i0 = 512;
                    if (arg3 <= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    ((api.java.io.OutputStream) o0).write(arg1, arg2, arg3);
                    return;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + arg3;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                    return;
            }
        }
    }

    /** _writeCustomEscape([BILcom/fasterxml/jackson/core/SerializableString;I)I */
    public static int _writeCustomEscape(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, oA4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o4 = ((api.com.fasterxml.jackson.core.SerializableString) arg3).asUnquotedUTF8();
                    iA3 = java.lang.reflect.Array.getLength(o4);
                    i0 = 6;
                    if (iA3 <= i0) { block = 2; continue; }
                case 1:
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    i5 = arg4;
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o0)._handleLongCustomEscape(o1, i2, i3, o4, i5);
                    return iA1;
                case 2:
                    arg4 = 0;
                    oA4 = null;
                    api.java.lang.System.arraycopy(o4, arg4, arg1, arg2, iA3);
                    arg2 = arg2 + iA3;
                    return arg2;
            }
        }
    }

    /** _writeCustomStringSegment2(Ljava/lang/String;II)V */
    public static void _writeCustomStringSegment2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = arg3 - arg2;
                    i1 = i1 * 6;
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i3 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    if (i3 > 0) { block = 4; continue; }
                case 3:
                    i3 = 65535;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                case 5:
                    if (arg2 >= arg3) { block = 24; continue; }
                case 6:
                    i5 = arg2 + 1;
                    arg2 = ((api.java.lang.String) arg1).charAt(arg2);
                    i6 = 127;
                    if (arg2 > i6) { block = 17; continue; }
                case 7:
                    i6 = ((int[]) o2)[arg2];
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    i6 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = i5;
                    i0 = i6;
                    block = 5; continue;
                case 9:
                    if (i6 <= 0) { block = 12; continue; }
                case 10:
                    arg2 = i0 + 1;
                    i7 = 92;
                    ((byte[]) o1)[i0] = (byte) i7;
                    i0 = i0 + 2;
                    i6 = (byte) i6;
                    ((byte[]) o1)[arg2] = (byte) i6;
                case 11:
                    arg2 = i5;
                    block = 5; continue;
                case 12:
                    i7 = -2;
                    if (i6 != i7) { block = 16; continue; }
                case 13:
                    o6 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) o4).getEscapeSequence(arg2);
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Invalid custom escape definitions; custom escape not found for character code 0x";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    oA2 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o7).append(oA2);
                    oA2 = ", although was supposed to have one";
                    ((api.java.lang.StringBuilder) o7).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(oA2);
                case 15:
                    arg2 = arg3 - i5;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeCustomEscape(o1, i0, o6, arg2);
                    block = 11; continue;
                case 16:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 11; continue;
                case 17:
                    if (arg2 <= i3) { block = 19; continue; }
                case 18:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 11; continue;
                case 19:
                    o6 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) o4).getEscapeSequence(arg2);
                    if (o6 == null) { block = 21; continue; }
                case 20:
                    arg2 = arg3 - i5;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeCustomEscape(o1, i0, o6, arg2);
                    block = 11; continue;
                case 21:
                    i6 = 2047;
                    if (arg2 > i6) { block = 23; continue; }
                case 22:
                    i6 = i0 + 1;
                    i7 = arg2 >> 6;
                    i7 = i7 | 192;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i0] = (byte) i7;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | 128;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i6] = (byte) arg2;
                    block = 11; continue;
                case 23:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMultiByteChar(arg2, i0);
                    i0 = arg2;
                    block = 11; continue;
                case 24:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeCustomStringSegment2([CII)V */
    public static void _writeCustomStringSegment2$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = arg3 - arg2;
                    i1 = i1 * 6;
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i3 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    if (i3 > 0) { block = 4; continue; }
                case 3:
                    i3 = 65535;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                case 5:
                    if (arg2 >= arg3) { block = 24; continue; }
                case 6:
                    i5 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    i6 = 127;
                    if (arg2 > i6) { block = 17; continue; }
                case 7:
                    i6 = ((int[]) o2)[arg2];
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    i6 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = i5;
                    i0 = i6;
                    block = 5; continue;
                case 9:
                    if (i6 <= 0) { block = 12; continue; }
                case 10:
                    arg2 = i0 + 1;
                    i7 = 92;
                    ((byte[]) o1)[i0] = (byte) i7;
                    i0 = i0 + 2;
                    i6 = (byte) i6;
                    ((byte[]) o1)[arg2] = (byte) i6;
                case 11:
                    arg2 = i5;
                    block = 5; continue;
                case 12:
                    i7 = -2;
                    if (i6 != i7) { block = 16; continue; }
                case 13:
                    o6 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) o4).getEscapeSequence(arg2);
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Invalid custom escape definitions; custom escape not found for character code 0x";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    oA2 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o7).append(oA2);
                    oA2 = ", although was supposed to have one";
                    ((api.java.lang.StringBuilder) o7).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(oA2);
                case 15:
                    arg2 = arg3 - i5;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeCustomEscape(o1, i0, o6, arg2);
                    block = 11; continue;
                case 16:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 11; continue;
                case 17:
                    if (arg2 <= i3) { block = 19; continue; }
                case 18:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 11; continue;
                case 19:
                    o6 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) o4).getEscapeSequence(arg2);
                    if (o6 == null) { block = 21; continue; }
                case 20:
                    arg2 = arg3 - i5;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeCustomEscape(o1, i0, o6, arg2);
                    block = 11; continue;
                case 21:
                    i6 = 2047;
                    if (arg2 > i6) { block = 23; continue; }
                case 22:
                    i6 = i0 + 1;
                    i7 = arg2 >> 6;
                    i7 = i7 | 192;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i0] = (byte) i7;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | 128;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i6] = (byte) arg2;
                    block = 11; continue;
                case 23:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMultiByteChar(arg2, i0);
                    i0 = arg2;
                    block = 11; continue;
                case 24:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeGenericEscape(II)I */
    public static int _writeGenericEscape(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = arg2 + 1;
                    i2 = 92;
                    ((byte[]) o0)[arg2] = (byte) i2;
                    i2 = arg2 + 2;
                    i3 = 117;
                    ((byte[]) o0)[i1] = (byte) i3;
                    i1 = 255;
                    if (arg1 <= i1) { block = 2; continue; }
                case 1:
                    i1 = arg1 >> 8;
                    i3 = i1 & 255;
                    i4 = arg2 + 3;
                    o5 = api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.HEX_CHARS;
                    i3 = i3 >> 4;
                    i3 = ((byte[]) o5)[i3];
                    ((byte[]) o0)[i2] = (byte) i3;
                    arg2 = arg2 + 4;
                    i1 = i1 & 15;
                    i1 = ((byte[]) o5)[i1];
                    ((byte[]) o0)[i4] = (byte) i1;
                    arg1 = arg1 & 255;
                    block = 3; continue;
                case 2:
                    i1 = arg2 + 3;
                    i3 = 48;
                    ((byte[]) o0)[i2] = (byte) i3;
                    arg2 = arg2 + 4;
                    ((byte[]) o0)[i1] = (byte) i3;
                case 3:
                    i1 = arg2 + 1;
                    o2 = api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.HEX_CHARS;
                    i3 = arg1 >> 4;
                    i3 = ((byte[]) o2)[i3];
                    ((byte[]) o0)[arg2] = (byte) i3;
                    arg2 = arg2 + 2;
                    arg1 = arg1 & 15;
                    arg1 = ((byte[]) o2)[arg1];
                    ((byte[]) o0)[i1] = (byte) arg1;
                    return arg2;
            }
        }
    }

    /** _writeNull()V */
    public static void _writeNull(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = 4;
                    i0 = i0 + i1;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.NULL_BYTES;
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i4 = 0;
                    o4 = null;
                    api.java.lang.System.arraycopy(o0, i4, o2, i3, i1);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + i1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeQuotedInt(I)V */
    public static void _writeQuotedInt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 13;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i3;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt(arg1, o0, i2);
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[arg1] = (byte) i1;
                    return;
            }
        }
    }

    /** _writeQuotedLong(J)V */
    public static void _writeQuotedLong(Object self, long arg1) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 23;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i3;
                    iA1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputLong(arg1, o0, i2);
                    oA2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = iA1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) oA2)[iA1] = (byte) i0;
                    return;
            }
        }
    }

    /** _writeQuotedRaw(Ljava/lang/String;)V */
    public static void _writeQuotedRaw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(arg1);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i0] = (byte) i1;
                    return;
            }
        }
    }

    /** _writeQuotedRaw([CII)V */
    public static void _writeQuotedRaw$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(arg1, arg2, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg3 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[arg2] = (byte) arg3;
                    return;
            }
        }
    }

    /** _writeQuotedShort(S)V */
    public static void _writeQuotedShort(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 8;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i3;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt(arg1, o0, i2);
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[arg1] = (byte) i1;
                    return;
            }
        }
    }

    /** _writeRawSegment([CII)V */
    public static void _writeRawSegment(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= arg3) { block = 6; continue; }
                case 1:
                    i0 = ((char[]) arg1)[arg2];
                    i1 = 127;
                    if (i0 <= i1) { block = 5; continue; }
                case 2:
                    arg2 = arg2 + 1;
                    i1 = 2048;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    i4 = i0 >> 6;
                    i4 = i4 | 192;
                    i4 = (byte) i4;
                    ((byte[]) o1)[i2] = (byte) i4;
                    i2 = i2 + 2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i0 = i0 & 63;
                    i0 = i0 | 128;
                    i0 = (byte) i0;
                    ((byte[]) o1)[i3] = (byte) i0;
                    block = 0; continue;
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputRawMultiByteChar(i0, arg1, arg2, arg3);
                    block = 0; continue;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i3;
                    i0 = (byte) i0;
                    ((byte[]) o1)[i2] = (byte) i0;
                    arg2 = arg2 + 1;
                    if (arg2 < arg3) { block = 1; continue; }
                case 6:
                    return;
            }
        }
    }

    /** _writeSegmentedRaw([CII)V */
    public static void _writeSegmentedRaw(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg3 = arg3 + arg2;
                case 1:
                    if (arg2 >= arg3) { block = 11; continue; }
                case 2:
                    i2 = ((char[]) arg1)[arg2];
                    i3 = 128;
                    if (i2 < i3) { block = 8; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i2 + 3;
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i2 < i4) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 5:
                    i2 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    i4 = 2048;
                    if (arg2 >= i4) { block = 7; continue; }
                case 6:
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i5 = i4 + 1;
                    i6 = arg2 >> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i4] = (byte) i6;
                    i4 = i4 + 2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i4;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | i3;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i5] = (byte) arg2;
                    arg2 = i2;
                    block = 1; continue;
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputRawMultiByteChar(arg2, arg1, i2, arg3);
                    block = 1; continue;
                case 8:
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    if (i3 < i0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 10:
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i4;
                    i2 = (byte) i2;
                    ((byte[]) o1)[i3] = (byte) i2;
                    arg2 = arg2 + 1;
                    if (arg2 < arg3) { block = 2; continue; }
                case 11:
                    return;
            }
        }
    }

    /** _writeStringSegment(Ljava/lang/String;II)V */
    public static void _writeStringSegment(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 + arg2;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                case 1:
                    if (arg2 >= arg3) { block = 6; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(arg2);
                    i4 = 127;
                    if (i3 > i4) { block = 6; continue; }
                case 3:
                    i4 = ((int[]) o2)[i3];
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i4 = i0 + 1;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i0] = (byte) i3;
                    arg2 = arg2 + 1;
                    i0 = i4;
                    block = 1; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    if (arg2 >= arg3) { block = 12; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeCustomStringSegment2(arg1, arg2, arg3);
                    block = 12; continue;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment2(arg1, arg2, arg3);
                    block = 12; continue;
                case 11:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegmentASCII2(arg1, arg2, arg3);
                case 12:
                    return;
            }
        }
    }

    /** _writeStringSegment([CII)V */
    public static void _writeStringSegment$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 + arg2;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                case 1:
                    if (arg2 >= arg3) { block = 6; continue; }
                case 2:
                    i3 = ((char[]) arg1)[arg2];
                    i4 = 127;
                    if (i3 > i4) { block = 6; continue; }
                case 3:
                    i4 = ((int[]) o2)[i3];
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i4 = i0 + 1;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i0] = (byte) i3;
                    arg2 = arg2 + 1;
                    i0 = i4;
                    block = 1; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    if (arg2 >= arg3) { block = 12; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeCustomStringSegment2$2(arg1, arg2, arg3);
                    block = 12; continue;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment2$2(arg1, arg2, arg3);
                    block = 12; continue;
                case 11:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegmentASCII2$2(arg1, arg2, arg3);
                case 12:
                    return;
            }
        }
    }

    /** _writeStringSegment2(Ljava/lang/String;II)V */
    public static void _writeStringSegment2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = arg3 - arg2;
                    i1 = i1 * 6;
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                case 3:
                    if (arg2 >= arg3) { block = 14; continue; }
                case 4:
                    i3 = arg2 + 1;
                    arg2 = ((api.java.lang.String) arg1).charAt(arg2);
                    i4 = 127;
                    if (arg2 > i4) { block = 11; continue; }
                case 5:
                    i4 = ((int[]) o2)[arg2];
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    i4 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = i3;
                    i0 = i4;
                    block = 3; continue;
                case 7:
                    if (i4 <= 0) { block = 10; continue; }
                case 8:
                    arg2 = i0 + 1;
                    i5 = 92;
                    ((byte[]) o1)[i0] = (byte) i5;
                    i0 = i0 + 2;
                    i4 = (byte) i4;
                    ((byte[]) o1)[arg2] = (byte) i4;
                case 9:
                    arg2 = i3;
                    block = 3; continue;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 9; continue;
                case 11:
                    i4 = 2047;
                    if (arg2 > i4) { block = 13; continue; }
                case 12:
                    i4 = i0 + 1;
                    i5 = arg2 >> 6;
                    i5 = i5 | 192;
                    i5 = (byte) i5;
                    ((byte[]) o1)[i0] = (byte) i5;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | 128;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i4] = (byte) arg2;
                    block = 9; continue;
                case 13:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMultiByteChar(arg2, i0);
                    i0 = arg2;
                    block = 9; continue;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeStringSegment2([CII)V */
    public static void _writeStringSegment2$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = arg3 - arg2;
                    i1 = i1 * 6;
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                case 3:
                    if (arg2 >= arg3) { block = 14; continue; }
                case 4:
                    i3 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    i4 = 127;
                    if (arg2 > i4) { block = 11; continue; }
                case 5:
                    i4 = ((int[]) o2)[arg2];
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    i4 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = i3;
                    i0 = i4;
                    block = 3; continue;
                case 7:
                    if (i4 <= 0) { block = 10; continue; }
                case 8:
                    arg2 = i0 + 1;
                    i5 = 92;
                    ((byte[]) o1)[i0] = (byte) i5;
                    i0 = i0 + 2;
                    i4 = (byte) i4;
                    ((byte[]) o1)[arg2] = (byte) i4;
                case 9:
                    arg2 = i3;
                    block = 3; continue;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 9; continue;
                case 11:
                    i4 = 2047;
                    if (arg2 > i4) { block = 13; continue; }
                case 12:
                    i4 = i0 + 1;
                    i5 = arg2 >> 6;
                    i5 = i5 | 192;
                    i5 = (byte) i5;
                    ((byte[]) o1)[i0] = (byte) i5;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | 128;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i4] = (byte) arg2;
                    block = 9; continue;
                case 13:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMultiByteChar(arg2, i0);
                    i0 = arg2;
                    block = 9; continue;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeStringSegmentASCII2(Ljava/lang/String;II)V */
    public static void _writeStringSegmentASCII2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = arg3 - arg2;
                    i1 = i1 * 6;
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i3 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                case 3:
                    if (arg2 >= arg3) { block = 16; continue; }
                case 4:
                    i4 = arg2 + 1;
                    arg2 = ((api.java.lang.String) arg1).charAt(arg2);
                    i5 = 127;
                    if (arg2 > i5) { block = 11; continue; }
                case 5:
                    i5 = ((int[]) o2)[arg2];
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    i5 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = i4;
                    i0 = i5;
                    block = 3; continue;
                case 7:
                    if (i5 <= 0) { block = 10; continue; }
                case 8:
                    arg2 = i0 + 1;
                    i6 = 92;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i0 = i0 + 2;
                    i5 = (byte) i5;
                    ((byte[]) o1)[arg2] = (byte) i5;
                case 9:
                    arg2 = i4;
                    block = 3; continue;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 9; continue;
                case 11:
                    if (arg2 <= i3) { block = 13; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 9; continue;
                case 13:
                    i5 = 2047;
                    if (arg2 > i5) { block = 15; continue; }
                case 14:
                    i5 = i0 + 1;
                    i6 = arg2 >> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | 128;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i5] = (byte) arg2;
                    block = 9; continue;
                case 15:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMultiByteChar(arg2, i0);
                    i0 = arg2;
                    block = 9; continue;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeStringSegmentASCII2([CII)V */
    public static void _writeStringSegmentASCII2$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = arg3 - arg2;
                    i1 = i1 * 6;
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i3 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                case 3:
                    if (arg2 >= arg3) { block = 16; continue; }
                case 4:
                    i4 = arg2 + 1;
                    arg2 = ((char[]) arg1)[arg2];
                    i5 = 127;
                    if (arg2 > i5) { block = 11; continue; }
                case 5:
                    i5 = ((int[]) o2)[arg2];
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    i5 = i0 + 1;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = i4;
                    i0 = i5;
                    block = 3; continue;
                case 7:
                    if (i5 <= 0) { block = 10; continue; }
                case 8:
                    arg2 = i0 + 1;
                    i6 = 92;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i0 = i0 + 2;
                    i5 = (byte) i5;
                    ((byte[]) o1)[arg2] = (byte) i5;
                case 9:
                    arg2 = i4;
                    block = 3; continue;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 9; continue;
                case 11:
                    if (arg2 <= i3) { block = 13; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    block = 9; continue;
                case 13:
                    i5 = 2047;
                    if (arg2 > i5) { block = 15; continue; }
                case 14:
                    i5 = i0 + 1;
                    i6 = arg2 >> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i0] = (byte) i6;
                    i0 = i0 + 2;
                    arg2 = arg2 & 63;
                    arg2 = arg2 | 128;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i5] = (byte) arg2;
                    block = 9; continue;
                case 15:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMultiByteChar(arg2, i0);
                    i0 = arg2;
                    block = 9; continue;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeStringSegments(Ljava/lang/String;II)V */
    public static void _writeStringSegments(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    i0 = api.java.lang.Math.min(i0, arg3);
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i1 + i0;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment(arg1, arg2, i0);
                    arg2 = arg2 + i0;
                    arg3 = arg3 - i0;
                    if (arg3 > 0) { block = 0; continue; }
                case 3:
                    return;
            }
        }
    }

    /** _writeStringSegments(Ljava/lang/String;Z)V */
    public static void _writeStringSegments$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i2;
                case 4:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i0 <= 0) { block = 9; continue; }
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    i2 = api.java.lang.Math.min(i2, i0);
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i3 + i2;
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i3 <= i4) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment(arg1, i1, i2);
                    i1 = i1 + i2;
                    i0 = i0 - i2;
                    block = 5; continue;
                case 9:
                    if (arg2 == 0) { block = 13; continue; }
                case 10:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[arg2] = (byte) i0;
                case 13:
                    return;
            }
        }
    }

    /** _writeStringSegments([CII)V */
    public static void _writeStringSegments$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    i0 = api.java.lang.Math.min(i0, arg3);
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i1 + i0;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment$2(arg1, arg2, i0);
                    arg2 = arg2 + i0;
                    arg3 = arg3 - i0;
                    if (arg3 > 0) { block = 0; continue; }
                case 3:
                    return;
            }
        }
    }

    /** _writeUTF8Segment([BII)V */
    public static void _writeUTF8Segment(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = arg2 + arg3;
                    i2 = arg2;
                case 1:
                    if (i2 >= i1) { block = 6; continue; }
                case 2:
                    i3 = i2 + 1;
                    i2 = ((byte[]) arg1)[i2];
                    if (i2 < 0) { block = 5; continue; }
                case 3:
                    i2 = ((int[]) o0)[i2];
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeUTF8Segment2(arg1, arg2, arg3);
                    return;
                case 5:
                    i2 = i3;
                    block = 1; continue;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + arg3;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + arg3;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                    return;
            }
        }
    }

    /** _writeUTF8Segment2([BII)V */
    public static void _writeUTF8Segment2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = arg3 * 6;
                    i1 = i1 + i0;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    arg3 = arg3 + arg2;
                case 3:
                    if (arg2 >= arg3) { block = 12; continue; }
                case 4:
                    i3 = arg2 + 1;
                    arg2 = ((byte[]) arg1)[arg2];
                    if (arg2 < 0) { block = 11; continue; }
                case 5:
                    i4 = ((int[]) o2)[arg2];
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    if (i4 <= 0) { block = 9; continue; }
                case 8:
                    arg2 = i0 + 1;
                    i5 = 92;
                    ((byte[]) o1)[i0] = (byte) i5;
                    i0 = i0 + 2;
                    i4 = (byte) i4;
                    ((byte[]) o1)[arg2] = (byte) i4;
                    block = 10; continue;
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeGenericEscape(arg2, i0);
                    i0 = arg2;
                case 10:
                    arg2 = i3;
                    block = 3; continue;
                case 11:
                    i4 = i0 + 1;
                    ((byte[]) o1)[i0] = (byte) arg2;
                    arg2 = i3;
                    i0 = i4;
                    block = 3; continue;
                case 12:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    return;
            }
        }
    }

    /** _writeUTF8Segments([BII)V */
    public static void _writeUTF8Segments(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    i0 = api.java.lang.Math.min(i0, arg3);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeUTF8Segment(arg1, arg2, i0);
                    arg2 = arg2 + i0;
                    arg3 = arg3 - i0;
                    if (arg3 > 0) { block = 0; continue; }
                case 1:
                    return;
            }
        }
    }

    /** _writeUnq(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void _writeUnq(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendQuotedUTF8(o0, i1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedUTF8();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                case 3:
                    return;
            }
        }
    }

    /** _flushBuffer()V */
    public static void _flushBuffer(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    o3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    ((api.java.io.OutputStream) o2).write(o3, i1, i0);
                case 2:
                    return;
            }
        }
    }

    /** _outputSurrogates(II)V */
    public static void _outputSurrogates(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._decodeSurrogate(arg1, arg2);
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg2 = arg2 + 4;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (arg2 <= i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    i2 = arg1 >> 18;
                    i2 = i2 | 240;
                    i2 = (byte) i2;
                    ((byte[]) oA2)[i0] = (byte) i2;
                    i2 = i0 + 2;
                    i3 = arg1 >> 12;
                    i3 = i3 & 63;
                    i3 = i3 | 128;
                    i3 = (byte) i3;
                    ((byte[]) oA2)[i1] = (byte) i3;
                    i1 = i0 + 3;
                    i3 = arg1 >> 6;
                    i3 = i3 & 63;
                    i3 = i3 | 128;
                    i3 = (byte) i3;
                    ((byte[]) oA2)[i2] = (byte) i3;
                    i0 = i0 + 4;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    arg1 = arg1 & 63;
                    arg1 = arg1 | 128;
                    arg1 = (byte) arg1;
                    ((byte[]) oA2)[i1] = (byte) arg1;
                    return;
            }
        }
    }

    /** _releaseBuffers()V */
    public static void _releaseBuffers(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._bufferRecyclable;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer = o1;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o2).releaseWriteEncodingBuffer(o0);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer = o1;
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseConcatBuffer(o0);
                case 5:
                    return;
            }
        }
    }

    /** _verifyValueWrite(Ljava/lang/String;)V */
    public static void _verifyValueWrite(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeValue();
                    o1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._verifyPrettyValueWrite(arg1, i0);
                    return;
                case 2:
                    i1 = 1;
                    if (i0 == i1) { block = 13; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 12; continue; }
                case 4:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i1 = 5;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._reportCantWriteValueExpectName(arg1);
                    return;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._rootValueSeparator;
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asUnquotedUTF8();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1);
                case 11:
                    return;
                case 12:
                    iA1 = 58;
                    block = 14; continue;
                case 13:
                    iA1 = 44;
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    ((byte[]) o0)[i1] = (byte) iA1;
                    return;
            }
        }
    }

    /** _writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/InputStream;[B)I */
    public static int _writeBinary(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o8 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    o8 = arg3;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputEnd;
                    i9 = i0 + -6;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    i10 = 2;
                    i0 = i0 >> i10;
                    i11 = 0;
                    o11 = null;
                    i1 = -3;
                    i12 = i0;
                    i3 = i11;
                    i4 = i3;
                    i13 = i4;
                case 1:
                    i14 = 3;
                    if (i3 <= i1) { block = 12; continue; }
                case 2:
                    i5 = java.lang.reflect.Array.getLength(o8);
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o0)._readMore(o1, o2, i3, i4, i5);
                    if (i4 >= i14) { block = 11; continue; }
                case 3:
                    if (i4 <= 0) { block = 10; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    if (i0 <= i9) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 6:
                    i0 = ((byte[]) o8)[i11];
                    i0 = i0 << 16;
                    i1 = 1;
                    if (i1 >= i4) { block = 8; continue; }
                case 7:
                    i1 = ((byte[]) o8)[i1];
                    i1 = i1 & 255;
                    i1 = i1 << 8;
                    i0 = i0 | i1;
                    block = 9; continue;
                case 8:
                    i10 = i1;
                case 9:
                    i13 = i13 + i10;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) o7).encodeBase64Partial(i0, i10, o1, i2);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail = i0;
                case 10:
                    return i13;
                case 11:
                    i0 = i4 + -3;
                    i1 = i0;
                    i3 = i11;
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    if (i0 <= i9) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 14:
                    i0 = i3 + 1;
                    i2 = ((byte[]) o8)[i3];
                    i2 = i2 << 8;
                    i5 = i3 + 2;
                    i0 = ((byte[]) o8)[i0];
                    i0 = i0 & 255;
                    i0 = i0 | i2;
                    i0 = i0 << 8;
                    i3 = i3 + i14;
                    i2 = ((byte[]) o8)[i5];
                    i2 = i2 & 255;
                    i0 = i0 | i2;
                    i13 = i13 + 3;
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) o7).encodeBase64Chunk(i0, o2, i5);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail = i0;
                    i12 = i12 + -1;
                    if (i12 > 0) { block = 1; continue; }
                case 15:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputBuffer;
                    i5 = i0 + 1;
                    i12 = 92;
                    ((byte[]) o2)[i0] = (byte) i12;
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail = i0;
                    i0 = 110;
                    ((byte[]) o2)[i5] = (byte) i0;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    i0 = i0 >> i10;
                    i12 = i0;
                    block = 1; continue;
            }
        }
    }

    /** _writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/InputStream;[BI)I */
    public static int _writeBinary$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputEnd;
                    i8 = i0 + -6;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    i9 = 2;
                    i0 = i0 >> i9;
                    i10 = 0;
                    o10 = null;
                    i1 = -3;
                    i11 = arg4;
                    i12 = i0;
                    i3 = i10;
                    i4 = i3;
                case 1:
                    if (i11 <= i9) { block = 10; continue; }
                case 2:
                    i13 = 3;
                    if (i3 <= i1) { block = 6; continue; }
                case 3:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    i5 = i11;
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o0)._readMore(o1, o2, i3, i4, i5);
                    if (i4 >= i13) { block = 5; continue; }
                case 4:
                    i3 = i10;
                    block = 10; continue;
                case 5:
                    i0 = i4 + -3;
                    i1 = i0;
                    i3 = i10;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    if (i0 <= i8) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 8:
                    i0 = i3 + 1;
                    i2 = ((byte[]) arg3)[i3];
                    i2 = i2 << 8;
                    i5 = i3 + 2;
                    i0 = ((byte[]) arg3)[i0];
                    i0 = i0 & 255;
                    i0 = i0 | i2;
                    i0 = i0 << 8;
                    i3 = i3 + i13;
                    i2 = ((byte[]) arg3)[i5];
                    i2 = i2 & 255;
                    i0 = i0 | i2;
                    i11 = i11 + -3;
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Chunk(i0, o2, i5);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail = i0;
                    i12 = i12 + -1;
                    if (i12 > 0) { block = 1; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputBuffer;
                    i5 = i0 + 1;
                    i12 = 92;
                    ((byte[]) o2)[i0] = (byte) i12;
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail = i0;
                    i0 = 110;
                    ((byte[]) o2)[i5] = (byte) i0;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    i0 = i0 >> i9;
                    i12 = i0;
                    block = 1; continue;
                case 10:
                    if (i11 <= 0) { block = 18; continue; }
                case 11:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    i5 = i11;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o0)._readMore(o1, o2, i3, i4, i5);
                    if (i0 <= 0) { block = 18; continue; }
                case 12:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    if (i1 <= i8) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 14:
                    i1 = ((byte[]) arg3)[i10];
                    i1 = i1 << 16;
                    i2 = 1;
                    if (i2 >= i0) { block = 16; continue; }
                case 15:
                    i0 = ((byte[]) arg3)[i2];
                    i0 = i0 & 255;
                    i0 = i0 << 8;
                    i1 = i1 | i0;
                    block = 17; continue;
                case 16:
                    i9 = i2;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Partial(i1, i9, o0, i2);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o6)._outputTail = i0;
                    i11 = i11 - i9;
                case 18:
                    return i11;
            }
        }
    }

    /** _writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;[BII)V */
    public static void _writeBinary$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg4 + -3;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    i1 = i1 + -6;
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    i3 = 2;
                case 1:
                    i2 = i2 >> i3;
                case 2:
                    if (arg3 > i0) { block = 7; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    if (i4 <= i1) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 5:
                    i4 = arg3 + 1;
                    i5 = ((byte[]) arg2)[arg3];
                    i5 = i5 << 8;
                    i6 = arg3 + 2;
                    i4 = ((byte[]) arg2)[i4];
                    i4 = i4 & 255;
                    i4 = i4 | i5;
                    i4 = i4 << 8;
                    arg3 = arg3 + 3;
                    i5 = ((byte[]) arg2)[i6];
                    i5 = i5 & 255;
                    i4 = i4 | i5;
                    o5 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i6 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Chunk(i4, o5, i6);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i4;
                    i2 = i2 + -1;
                    if (i2 > 0) { block = 2; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i5 = i4 + 1;
                    i6 = 92;
                    ((byte[]) o2)[i4] = (byte) i6;
                    i4 = i4 + 2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i4;
                    i4 = 110;
                    ((byte[]) o2)[i5] = (byte) i4;
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    block = 1; continue;
                case 7:
                    arg4 = arg4 - arg3;
                    if (arg4 <= 0) { block = 13; continue; }
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    if (i0 <= i1) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 10:
                    i0 = arg3 + 1;
                    arg3 = ((byte[]) arg2)[arg3];
                    arg3 = arg3 << 16;
                    if (arg4 != i3) { block = 12; continue; }
                case 11:
                    iA2 = ((byte[]) arg2)[i0];
                    iA2 = iA2 & 255;
                    iA2 = iA2 << 8;
                    arg3 = arg3 | iA2;
                case 12:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Partial(arg3, arg4, arg2, i0);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                case 13:
                    return;
            }
        }
    }

    /** _writePPFieldName(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void _writePPFieldName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeFieldName(o1);
                    i1 = 4;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o1 = "Can not write a field name, expecting a value";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(o1);
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeObjectEntrySeparator(self);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).beforeObjectEntries(self);
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 < i2) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i3;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o1)[i2] = (byte) i3;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendQuotedUTF8(o1, i2);
                    if (i1 >= 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedUTF8();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1);
                    block = 12; continue;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                case 12:
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i0] = (byte) i1;
                case 16:
                    return;
            }
        }
    }

    /** _writePPFieldName(Ljava/lang/String;)V */
    public static void _writePPFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeFieldName(arg1);
                    i1 = 4;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o1 = "Can not write a field name, expecting a value";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(o1);
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeObjectEntrySeparator(self);
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).beforeObjectEntries(self);
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(arg1, i2);
                    return;
                case 7:
                    i0 = ((api.java.lang.String) arg1).length();
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBufferLength;
                    if (i0 <= i3) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(arg1, i1);
                    return;
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 < i3) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i4;
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o1)[i3] = (byte) i4;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer;
                    ((api.java.lang.String) arg1).getChars(i2, i0, o1, i2);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    if (i0 > iA1) { block = 15; continue; }
                case 12:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 <= i1) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment$2(arg1, i2, i0);
                    block = 16; continue;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(arg1, i2, i0);
                case 16:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 18; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i0] = (byte) i1;
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).$parent$close();
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.AUTO_CLOSE_JSON_CONTENT;
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).getOutputContext();
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeEndArray();
                    block = 2; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeEndObject();
                    block = 2; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    if (o0 == null) { block = 13; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    i0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).isResourceManaged();
                    if (i0 != 0) { block = 12; continue; }
                case 8:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.AUTO_CLOSE_TARGET;
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM;
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    ((api.java.io.OutputStream) o0).flush();
                    block = 13; continue;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    ((api.java.io.OutputStream) o0).close();
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._releaseBuffers();
                    return;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM;
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
                    ((api.java.io.OutputStream) o0).flush();
                case 3:
                    return;
            }
        }
    }

    /** getOutputBuffered()I */
    public static int getOutputBuffered(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
        return i0;
    }

    /** getOutputTarget()Ljava/lang/Object; */
    public static Object getOutputTarget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputStream;
        return o0;
    }

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/InputStream;I)I */
    public static int writeBinary(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a binary value";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i2;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    o0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).allocBase64Buffer();
                    if (arg3 >= 0) { block = 5; continue; }
                case 3:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBinary(arg1, arg2, o0);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBinary(arg1, arg2, o0, arg3);
                        if (iA1 <= 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg2).$init();
                        o1 = "Too few bytes available: missing ";
                        ((api.java.lang.StringBuilder) arg2).append(o1);
                        ((api.java.lang.StringBuilder) arg2).append(iA1);
                        arg1 = " bytes (out of ";
                        ((api.java.lang.StringBuilder) arg2).append(arg1);
                        ((api.java.lang.StringBuilder) arg2).append(arg3);
                        arg1 = ")";
                        ((api.java.lang.StringBuilder) arg2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                        ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) arg1).releaseBase64Buffer(o0);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < iA2) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    iA2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = iA2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[iA2] = (byte) i0;
                    return arg3;
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) arg2).releaseBase64Buffer(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;[BII)V */
    public static void writeBinary$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a binary value";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i2;
                    arg4 = arg4 + arg3;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBinary(arg1, arg2, arg3, arg4);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < iA2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    iA2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg3 = iA2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[iA2] = (byte) arg3;
                    return;
            }
        }
    }

    /** writeBoolean(Z)V */
    public static void writeBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a boolean value";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 5;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.TRUE_BYTES;
                    block = 5; continue;
                case 4:
                    oA1 = api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.FALSE_BYTES;
                case 5:
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(oA1, i3, o1, i2, i0);
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg1 = arg1 + i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg1;
                    return;
            }
        }
    }

    /** writeEndArray()V */
    public static void writeEndArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Current context not Array but ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).typeDesc();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).getEntryCount();
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeEndArray(self, i1);
                    block = 7; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = 93;
                    ((byte[]) o0)[i1] = (byte) i2;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).clearAndGetParent();
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = o0;
                    return;
            }
        }
    }

    /** writeEndObject()V */
    public static void writeEndObject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Current context not Object but ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).typeDesc();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).getEntryCount();
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeEndObject(self, i1);
                    block = 7; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = 125;
                    ((byte[]) o0)[i1] = (byte) i2;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).clearAndGetParent();
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = o0;
                    return;
            }
        }
    }

    /** writeFieldName(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeFieldName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writePPFieldName(arg1);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeFieldName(o1);
                    i1 = 4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o1 = "Can not write a field name, expecting a value";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(o1);
                case 4:
                    i1 = 1;
                    if (i0 != i1) { block = 8; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = 44;
                    ((byte[]) o0)[i1] = (byte) i2;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeUnq(arg1);
                    return;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i3;
                    i0 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendQuotedUTF8(o0, i2);
                    if (i0 >= 0) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedUTF8();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1);
                    block = 15; continue;
                case 14:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i0] = (byte) i1;
                    return;
            }
        }
    }

    /** writeFieldName(Ljava/lang/String;)V */
    public static void writeFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writePPFieldName$2(arg1);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).writeFieldName(arg1);
                    i1 = 4;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o1 = "Can not write a field name, expecting a value";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(o1);
                case 4:
                    i1 = 1;
                    if (i0 != i1) { block = 8; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i2) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i3;
                    i3 = 44;
                    ((byte[]) o0)[i2] = (byte) i3;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(arg1, i2);
                    return;
                case 10:
                    i0 = ((api.java.lang.String) arg1).length();
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBufferLength;
                    if (i0 <= i3) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(arg1, i1);
                    return;
                case 12:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 < i3) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 14:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i4;
                    i5 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o1)[i3] = (byte) i5;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    if (i0 > i1) { block = 18; continue; }
                case 15:
                    i4 = i4 + i0;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i4 <= i1) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 17:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment(arg1, i2, i0);
                    block = 19; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments$2(arg1, i2, i0);
                case 19:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i0] = (byte) i1;
                    return;
            }
        }
    }

    /** writeNull()V */
    public static void writeNull(Object self) throws Throwable {
        Object o0 = null;
        o0 = "write a null";
        ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
        ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeNull();
        return;
    }

    /** writeNumber(D)V */
    public static void writeNumber(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.notFinite(Double.longBitsToDouble(bits1));
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_NON_NUMERIC_NUMBERS;
                    i1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._features;
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).enabledIn(i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    oA1 = api.java.lang.String.valueOf(Double.longBitsToDouble(bits1));
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(oA1);
                    return;
                case 5:
                    oA1 = api.java.lang.String.valueOf(Double.longBitsToDouble(bits1));
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeString(oA1);
                    return;
            }
        }
    }

    /** writeNumber(F)V */
    public static void writeNumber$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.com.fasterxml.jackson.core.io.NumberOutput.notFinite(Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_NON_NUMERIC_NUMBERS;
                    i1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._features;
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).enabledIn(i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    oA1 = api.java.lang.String.valueOf(Float.intBitsToFloat(bits1));
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(oA1);
                    return;
                case 5:
                    oA1 = api.java.lang.String.valueOf(Float.intBitsToFloat(bits1));
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeString(oA1);
                    return;
            }
        }
    }

    /** writeNumber(I)V */
    public static void writeNumber$3(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 11;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeQuotedInt(arg1);
                    return;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt(arg1, o0, i1);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg1;
                    return;
            }
        }
    }

    /** writeNumber(J)V */
    public static void writeNumber$4(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeQuotedLong(arg1);
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 21;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputLong(arg1, o0, i1);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                    return;
            }
        }
    }

    /** writeNumber(Ljava/lang/String;)V */
    public static void writeNumber$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeNull();
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeQuotedRaw(arg1);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(arg1);
                case 5:
                    return;
            }
        }
    }

    /** writeNumber(Ljava/math/BigDecimal;)V */
    public static void writeNumber$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeNull();
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._asString(arg1);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeQuotedRaw(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._asString(arg1);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(arg1);
                case 5:
                    return;
            }
        }
    }

    /** writeNumber(Ljava/math/BigInteger;)V */
    public static void writeNumber$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeNull();
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.math.BigInteger) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeQuotedRaw(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.java.math.BigInteger) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(arg1);
                case 5:
                    return;
            }
        }
    }

    /** writeNumber(S)V */
    public static void writeNumber$8(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 6;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeQuotedShort(arg1);
                    return;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt(arg1, o0, i1);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg1;
                    return;
            }
        }
    }

    /** writeNumber([CII)V */
    public static void writeNumber$9(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeQuotedRaw(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** writeRaw(C)V */
    public static void writeRaw(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = i0 + 3;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = 127;
                    if (arg1 > i1) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    arg1 = (byte) arg1;
                    ((byte[]) o0)[i1] = (byte) arg1;
                    block = 7; continue;
                case 4:
                    i1 = 2048;
                    if (arg1 >= i1) { block = 6; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    i3 = arg1 >> 6;
                    i3 = i3 | 192;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i1] = (byte) i3;
                    i1 = i1 + 2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    arg1 = arg1 & 63;
                    arg1 = arg1 | 128;
                    arg1 = (byte) arg1;
                    ((byte[]) o0)[i2] = (byte) arg1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputRawMultiByteChar(arg1, o0, i1, i1);
                case 7:
                    return;
            }
        }
    }

    /** writeRaw(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeRaw$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendUnquotedUTF8(o0, i1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asUnquotedUTF8();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                case 3:
                    return;
            }
        }
    }

    /** writeRaw(Ljava/lang/String;)V */
    public static void writeRaw$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    if (i0 > i2) { block = 2; continue; }
                case 1:
                    ((api.java.lang.String) arg1).getChars(i3, i0, o1, i3);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(o1, i3, i0);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw$2(arg1, i3, i0);
                case 3:
                    return;
            }
        }
    }

    /** writeRaw(Ljava/lang/String;II)V */
    public static void writeRaw$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    if (arg3 > i1) { block = 2; continue; }
                case 1:
                    i1 = arg2 + arg3;
                    ((api.java.lang.String) arg1).getChars(arg2, i1, o0, i2);
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self).writeRaw(o0, i2, arg3);
                    return;
                case 2:
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    i4 = i3 >> 2;
                    i3 = i3 >> 4;
                    i4 = i4 + i3;
                    i1 = api.java.lang.Math.min(i1, i4);
                    i3 = i1 * 3;
                case 3:
                    if (arg3 <= 0) { block = 11; continue; }
                case 4:
                    i4 = api.java.lang.Math.min(i1, arg3);
                    i5 = arg2 + i4;
                    ((api.java.lang.String) arg1).getChars(arg2, i5, o0, i2);
                    i5 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i5 = i5 + i3;
                    i6 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i5 <= i6) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 6:
                    i5 = 1;
                    if (i4 <= i5) { block = 10; continue; }
                case 7:
                    i5 = i4 + -1;
                    i5 = ((char[]) o0)[i5];
                    i6 = 55296;
                    if (i5 < i6) { block = 10; continue; }
                case 8:
                    i6 = 56319;
                    if (i5 > i6) { block = 10; continue; }
                case 9:
                    i4 = i4 + -1;
                case 10:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeRawSegment(o0, i2, i4);
                    arg2 = arg2 + i4;
                    arg3 = arg3 - i4;
                    block = 3; continue;
                case 11:
                    return;
            }
        }
    }

    /** writeRaw([CII)V */
    public static void writeRaw$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3 + arg3;
                    i0 = i0 + arg3;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i1 + i0;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 <= i2) { block = 4; continue; }
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeSegmentedRaw(arg1, arg2, arg3);
                    return;
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg3 = arg3 + arg2;
                case 5:
                    if (arg2 >= arg3) { block = 11; continue; }
                case 6:
                    i0 = ((char[]) arg1)[arg2];
                    i1 = 127;
                    if (i0 <= i1) { block = 10; continue; }
                case 7:
                    arg2 = arg2 + 1;
                    i1 = 2048;
                    if (i0 >= i1) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    i4 = i0 >> 6;
                    i4 = i4 | 192;
                    i4 = (byte) i4;
                    ((byte[]) o1)[i2] = (byte) i4;
                    i2 = i2 + 2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i0 = i0 & 63;
                    i0 = i0 | 128;
                    i0 = (byte) i0;
                    ((byte[]) o1)[i3] = (byte) i0;
                    block = 5; continue;
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputRawMultiByteChar(i0, arg1, arg2, arg3);
                    block = 5; continue;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i3;
                    i0 = (byte) i0;
                    ((byte[]) o1)[i2] = (byte) i0;
                    arg2 = arg2 + 1;
                    if (arg2 < arg3) { block = 6; continue; }
                case 11:
                    return;
            }
        }
    }

    /** writeRawUTF8String([BII)V */
    public static void writeRawUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i2;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1, arg2, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg3 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[arg2] = (byte) arg3;
                    return;
            }
        }
    }

    /** writeRawValue(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeRawValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a raw (unencoded) value";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendUnquotedUTF8(o0, i1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asUnquotedUTF8();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                case 3:
                    return;
            }
        }
    }

    /** writeStartArray()V */
    public static void writeStartArray(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "start an array";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildArrayContext();
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeStartArray(self);
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = 91;
                    ((byte[]) o0)[i1] = (byte) i2;
                case 5:
                    return;
            }
        }
    }

    /** writeStartArray(Ljava/lang/Object;)V */
    public static void writeStartArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "start an array";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildArrayContext(arg1);
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) arg1).writeStartArray(self);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = 91;
                    ((byte[]) arg1)[i0] = (byte) i1;
                case 5:
                    return;
            }
        }
    }

    /** writeStartArray(Ljava/lang/Object;I)V */
    public static void writeStartArray$3(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = "start an array";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(oA2);
                    oA2 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) oA2).createChildArrayContext(arg1);
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) arg1).writeStartArray(self);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i0;
                    i0 = 91;
                    ((byte[]) arg1)[arg2] = (byte) i0;
                case 5:
                    return;
            }
        }
    }

    /** writeStartObject()V */
    public static void writeStartObject(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "start an object";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildObjectContext();
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeStartObject(self);
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = 123;
                    ((byte[]) o0)[i1] = (byte) i2;
                case 5:
                    return;
            }
        }
    }

    /** writeStartObject(Ljava/lang/Object;)V */
    public static void writeStartObject$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "start an object";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildObjectContext(arg1);
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) arg1).writeStartObject(self);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = 123;
                    ((byte[]) arg1)[i0] = (byte) i1;
                case 5:
                    return;
            }
        }
    }

    /** writeString(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i3;
                    i0 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendQuotedUTF8(o0, i2);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedUTF8();
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeBytes(arg1);
                    block = 5; continue;
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = iA1;
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i0] = (byte) i1;
                    return;
            }
        }
    }

    /** writeString(Ljava/io/Reader;I)V */
    public static void writeString$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = "null reader";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(o0);
                case 2:
                    if (arg2 < 0) { block = 4; continue; }
                case 3:
                    i0 = arg2;
                    block = 5; continue;
                case 4:
                    i0 = 0x7fffffff;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._charBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i2 < i3) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 7:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i4;
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o2)[i3] = (byte) i4;
                case 8:
                    if (i0 <= 0) { block = 14; continue; }
                case 9:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = api.java.lang.Math.min(i0, i2);
                    i3 = 0;
                    o3 = null;
                    i2 = ((api.java.io.Reader) arg1).read(o1, i3, i2);
                    if (i2 > 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    i4 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i4 = i4 + arg2;
                    i5 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i4 < i5) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(o1, i3, i2);
                    i0 = i0 - i2;
                    block = 8; continue;
                case 14:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i1] = (byte) i2;
                    if (i0 <= 0) { block = 19; continue; }
                case 17:
                    if (arg2 < 0) { block = 19; continue; }
                case 18:
                    arg1 = "Didn\'t read enough from reader";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(arg1);
                case 19:
                    return;
            }
        }
    }

    /** writeString(Ljava/lang/String;)V */
    public static void writeString$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeNull();
                    return;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(arg1, i0);
                    return;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i1 + i0;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i1 < i2) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 6:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i3;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o1)[i2] = (byte) i3;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment(arg1, i1, i0);
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[i0] = (byte) i1;
                    return;
            }
        }
    }

    /** writeString([CII)V */
    public static void writeString$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i3;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    if (arg3 > i0) { block = 6; continue; }
                case 3:
                    i2 = i2 + arg3;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i2 <= i0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegment$2(arg1, arg2, arg3);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeStringSegments(arg1, arg2, arg3);
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg3 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[arg2] = (byte) arg3;
                    return;
            }
        }
    }

    /** writeUTF8String([BII)V */
    public static void writeUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) o0)[i1] = (byte) i2;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputMaxContiguous;
                    if (arg3 > i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeUTF8Segment(arg1, arg2, arg3);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._writeUTF8Segments(arg1, arg2, arg3);
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._flushBuffer();
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail;
                    arg3 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) self)._quoteChar;
                    ((byte[]) arg1)[arg2] = (byte) arg3;
                    return;
            }
        }
    }
}
