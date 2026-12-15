package lowered.com.fasterxml.jackson.core.json;

/** ByteSourceJsonBootstrapper.java (com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) */
public final class ByteSourceJsonBootstrapper {
    public static final byte UTF8_BOM_1 = -17;
    public static final byte UTF8_BOM_2 = -69;
    public static final byte UTF8_BOM_3 = -65;
    public boolean _bigEndian;
    public boolean _bufferRecyclable;
    public int _bytesPerChar;
    /** Lcom/fasterxml/jackson/core/io/IOContext; */
    public Object _context;
    /** Ljava/io/InputStream; */
    public Object _in;
    /** [B */
    public byte[] _inputBuffer;
    public int _inputEnd;
    public int _inputPtr;

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i0;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._context = arg1;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._in = arg2;
        arg1 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).allocReadIOBuffer();
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr = iA1;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd = iA1;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bufferRecyclable = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;[BII)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i0;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._context = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._in = arg1;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer = arg2;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr = arg3;
        arg3 = arg3 + arg4;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bufferRecyclable = iA1;
        return;
    }

    /** checkUTF16(I)Z */
    public static int checkUTF16(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 65280;
                    i0 = i0 & arg1;
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i1;
                    block = 4; continue;
                case 2:
                    arg1 = arg1 & 255;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 5; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i0;
                case 4:
                    arg1 = 2;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar = arg1;
                    return i1;
                case 5:
                    return i0;
            }
        }
    }

    /** checkUTF32(I)Z */
    public static int checkUTF32(Object self, int arg1) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 >> 8;
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i1;
                    block = 8; continue;
                case 2:
                    i0 = 0xffffff;
                    i0 = i0 & arg1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i2;
                    block = 8; continue;
                case 4:
                    i0 = -16711681;
                    i0 = i0 & arg1;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    oA1 = "3412";
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).reportWeirdUCS4(oA1);
                    block = 8; continue;
                case 6:
                    i0 = -65281;
                    arg1 = arg1 & i0;
                    if (arg1 != 0) { block = 9; continue; }
                case 7:
                    oA1 = "2143";
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).reportWeirdUCS4(oA1);
                case 8:
                    arg1 = 4;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar = arg1;
                    return i1;
                case 9:
                    return i2;
            }
        }
    }

    /** handleBOM(I)Z */
    public static int handleBOM(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -16842752;
                    i1 = 65534;
                    i2 = 65279;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    i0 = -131072;
                    i5 = 4;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    if (arg1 == i2) { block = 6; continue; }
                case 3:
                    if (arg1 == i1) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o0 = "2143";
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).reportWeirdUCS4(o0);
                    block = 9; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i4;
                    arg1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    arg1 = arg1 + i5;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr = arg1;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar = i5;
                    return i4;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    arg1 = arg1 + i5;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr = arg1;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar = i5;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i3;
                    return i4;
                case 8:
                    o0 = "3412";
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).reportWeirdUCS4(o0);
                case 9:
                    i0 = arg1 >>> 16;
                    i5 = 2;
                    if (i0 != i2) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    arg1 = arg1 + i5;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr = arg1;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar = i5;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i4;
                    return i4;
                case 11:
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    arg1 = arg1 + i5;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr = arg1;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar = i5;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i3;
                    return i4;
                case 13:
                    arg1 = arg1 >>> 8;
                    i0 = 0xefbbbf;
                    if (arg1 != i0) { block = 15; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    arg1 = arg1 + 3;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr = arg1;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar = i4;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian = i4;
                    return i4;
                case 15:
                    return i3;
            }
        }
    }

    /** hasJSONFormat(Lcom/fasterxml/jackson/core/format/InputAccessor;)Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object hasJSONFormat(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).hasMoreBytes();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).nextByte();
                    i1 = -17;
                    if (i0 != i1) { block = 14; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).hasMoreBytes();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).nextByte();
                    i1 = -69;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.NO_MATCH;
                    return arg1;
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).hasMoreBytes();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).nextByte();
                    i1 = -65;
                    if (i0 == i1) { block = 11; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.NO_MATCH;
                    return arg1;
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).hasMoreBytes();
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).nextByte();
                case 14:
                    i0 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.skipSpace(arg1, i0);
                    if (i0 >= 0) { block = 16; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 16:
                    i1 = 123;
                    i2 = 34;
                    if (i0 != i1) { block = 24; continue; }
                case 17:
                    iA0 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.skipSpace(arg1);
                    if (iA0 >= 0) { block = 19; continue; }
                case 18:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 19:
                    if (iA0 == i2) { block = 23; continue; }
                case 20:
                    i0 = 125;
                    if (iA0 != i0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.NO_MATCH;
                    return arg1;
                case 23:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.SOLID_MATCH;
                    return arg1;
                case 24:
                    i1 = 91;
                    if (i0 != i1) { block = 32; continue; }
                case 25:
                    iA0 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.skipSpace(arg1);
                    if (iA0 >= 0) { block = 27; continue; }
                case 26:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 27:
                    i0 = 93;
                    if (iA0 == i0) { block = 31; continue; }
                case 28:
                    if (iA0 != i1) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.SOLID_MATCH;
                    return arg1;
                case 31:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.SOLID_MATCH;
                    return arg1;
                case 32:
                    o1 = api.com.fasterxml.jackson.core.format.MatchStrength.WEAK_MATCH;
                    if (i0 != i2) { block = 34; continue; }
                case 33:
                    return o1;
                case 34:
                    i2 = 48;
                    i3 = 57;
                    if (i0 > i3) { block = 37; continue; }
                case 35:
                    if (i0 < i2) { block = 37; continue; }
                case 36:
                    return o1;
                case 37:
                    i4 = 45;
                    if (i0 != i4) { block = 45; continue; }
                case 38:
                    iA0 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.skipSpace(arg1);
                    if (iA0 >= 0) { block = 40; continue; }
                case 39:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 40:
                    if (iA0 > i3) { block = 43; continue; }
                case 41:
                    if (iA0 < i2) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    o1 = api.com.fasterxml.jackson.core.format.MatchStrength.NO_MATCH;
                case 44:
                    return o1;
                case 45:
                    i2 = 110;
                    if (i0 != i2) { block = 47; continue; }
                case 46:
                    o0 = "ull";
                    arg1 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.tryMatch(arg1, o0, o1);
                    return arg1;
                case 47:
                    i2 = 116;
                    if (i0 != i2) { block = 49; continue; }
                case 48:
                    o0 = "rue";
                    arg1 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.tryMatch(arg1, o0, o1);
                    return arg1;
                case 49:
                    i2 = 102;
                    if (i0 != i2) { block = 51; continue; }
                case 50:
                    o0 = "alse";
                    arg1 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.tryMatch(arg1, o0, o1);
                    return arg1;
                case 51:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.NO_MATCH;
                    return arg1;
            }
        }
    }

    /** reportWeirdUCS4(Ljava/lang/String;)V */
    public static void reportWeirdUCS4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.io.CharConversionException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Unsupported UCS-4 endianness (";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ") detected";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.io.CharConversionException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** skipSpace(Lcom/fasterxml/jackson/core/format/InputAccessor;)I */
    public static int skipSpace(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).hasMoreBytes();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = -1;
                    return iA0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).nextByte();
                    iA0 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.skipSpace(arg1, i0);
                    return iA0;
            }
        }
    }

    /** skipSpace(Lcom/fasterxml/jackson/core/format/InputAccessor;B)I */
    public static int skipSpace$2(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 255;
                    i0 = 32;
                    if (arg2 == i0) { block = 5; continue; }
                case 1:
                    i0 = 13;
                    if (arg2 == i0) { block = 5; continue; }
                case 2:
                    i0 = 10;
                    if (arg2 == i0) { block = 5; continue; }
                case 3:
                    i0 = 9;
                    if (arg2 == i0) { block = 5; continue; }
                case 4:
                    return arg2;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).hasMoreBytes();
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    iA0 = -1;
                    return iA0;
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).nextByte();
                    block = 0; continue;
            }
        }
    }

    /** skipUTF8BOM(Ljava/io/DataInput;)I */
    public static int skipUTF8BOM(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.DataInput) arg1).readUnsignedByte();
                    i1 = 239;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.java.io.DataInput) arg1).readUnsignedByte();
                    i1 = 187;
                    o2 = "Unexpected byte 0x";
                    if (i0 != i1) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.io.DataInput) arg1).readUnsignedByte();
                    i1 = 191;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    iA0 = ((api.java.io.DataInput) arg1).readUnsignedByte();
                    return iA0;
                case 5:
                    arg1 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " following 0xEF 0xBB; should get 0xBF as part of UTF-8 BOM";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " following 0xEF; should get 0xBB as part of UTF-8 BOM";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** tryMatch(Lcom/fasterxml/jackson/core/format/InputAccessor;Ljava/lang/String;Lcom/fasterxml/jackson/core/format/MatchStrength;)Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object tryMatch(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    i2 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).hasMoreBytes();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.INCONCLUSIVE;
                    return arg1;
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.format.InputAccessor) arg1).nextByte();
                    i3 = ((api.java.lang.String) arg2).charAt(i1);
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.core.format.MatchStrength.NO_MATCH;
                    return arg1;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return arg3;
            }
        }
    }

    /** constructParser(ILcom/fasterxml/jackson/core/ObjectCodec;Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer;Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer;I)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object constructParser(Object self, int arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o16 = null, o17 = null, o19 = null, o20 = null, o21 = null;
        int i1 = 0, i2 = 0, i4 = 0, i7 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg5;
                    i2 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._inputPtr;
                    o3 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).detectEncoding();
                    i4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._inputPtr;
                    i14 = i4 - i2;
                    o2 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                    if (o3 != o2) { block = 3; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.core.JsonFactory$Feature.CANONICALIZE_FIELD_NAMES;
                    i2 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o2).enabledIn(i1);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = arg3;
                    o10 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o2).makeChild(i1);
                    o1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.$allocate();
                    o6 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._context;
                    o8 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._in;
                    o11 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._inputBuffer;
                    i12 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._inputPtr;
                    i13 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._inputEnd;
                    i15 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._bufferRecyclable;
                    o5 = o1;
                    i7 = arg1;
                    o9 = arg2;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o5).$init(o6, i7, o8, o9, o10, o11, i12, i13, i14, i15);
                    return o1;
                case 3:
                    o2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.$allocate();
                    o3 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0)._context;
                    o19 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).constructReader();
                    o21 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) arg4).makeChild(arg5);
                    o16 = o2;
                    o17 = o3;
                    i18 = arg1;
                    o20 = arg2;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o16).$init(o17, i18, o19, o20, o21);
                    return o2;
            }
        }
    }

    /** constructReader()Ljava/io/Reader; */
    public static Object constructReader(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._context;
                    o0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).getEncoding();
                    i1 = ((api.com.fasterxml.jackson.core.JsonEncoding) o0).bits();
                    i2 = 8;
                    if (i1 == i2) { block = 5; continue; }
                case 1:
                    i2 = 16;
                    if (i1 == i2) { block = 5; continue; }
                case 2:
                    i0 = 32;
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.io.UTF32Reader.$allocate();
                    o3 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._context;
                    o4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._in;
                    o5 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer;
                    i6 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    i7 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd;
                    o1 = ((api.com.fasterxml.jackson.core.io.IOContext) o3).getEncoding();
                    i8 = ((api.com.fasterxml.jackson.core.JsonEncoding) o1).isBigEndian();
                    o2 = o0;
                    ((api.com.fasterxml.jackson.core.io.UTF32Reader) o2).$init(o3, o4, o5, i6, i7, i8);
                    return o0;
                case 4:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Internal error";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._in;
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    o4 = api.java.io.ByteArrayInputStream.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd;
                    ((api.java.io.ByteArrayInputStream) o4).$init(o1, i2, i3);
                    block = 9; continue;
                case 7:
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd;
                    if (i1 >= i2) { block = 9; continue; }
                case 8:
                    o1 = api.com.fasterxml.jackson.core.io.MergedStream.$allocate();
                    o3 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._context;
                    o5 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer;
                    i6 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    i7 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd;
                    o2 = o1;
                    ((api.com.fasterxml.jackson.core.io.MergedStream) o2).$init(o3, o4, o5, i6, i7);
                    o4 = o1;
                case 9:
                    o1 = api.java.io.InputStreamReader.$allocate();
                    o0 = ((api.com.fasterxml.jackson.core.JsonEncoding) o0).getJavaName();
                    ((api.java.io.InputStreamReader) o1).$init$2(o4, o0);
                    return o1;
            }
        }
    }

    /** detectEncoding()Lcom/fasterxml/jackson/core/JsonEncoding; */
    public static Object detectEncoding(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).ensureLoaded(i0);
                    i2 = 2;
                    i3 = 1;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    i5 = ((byte[]) o1)[i4];
                    i5 = i5 << 24;
                    i6 = i4 + 1;
                    i6 = ((byte[]) o1)[i6];
                    i6 = i6 & 255;
                    i6 = i6 << 16;
                    i5 = i5 | i6;
                    i6 = i4 + 2;
                    i6 = ((byte[]) o1)[i6];
                    i6 = i6 & 255;
                    i6 = i6 << 8;
                    i5 = i5 | i6;
                    i4 = i4 + 3;
                    i1 = ((byte[]) o1)[i4];
                    i1 = i1 & 255;
                    i1 = i1 | i5;
                    i4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).handleBOM(i1);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).checkUTF32(i1);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    i1 = i1 >>> 16;
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).checkUTF16(i1);
                    if (i1 == 0) { block = 20; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).ensureLoaded(i2);
                    if (i1 == 0) { block = 20; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    i5 = ((byte[]) o1)[i4];
                    i5 = i5 & 255;
                    i5 = i5 << 8;
                    i4 = i4 + i3;
                    i1 = ((byte[]) o1)[i4];
                    i1 = i1 & 255;
                    i1 = i1 | i5;
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self).checkUTF16(i1);
                    if (i1 == 0) { block = 20; continue; }
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bytesPerChar;
                    if (i1 == i3) { block = 19; continue; }
                case 10:
                    if (i1 == i2) { block = 16; continue; }
                case 11:
                    if (i1 != i0) { block = 15; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF32_BE;
                    block = 21; continue;
                case 14:
                    o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF32_LE;
                    block = 21; continue;
                case 15:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Internal error";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 16:
                    i0 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._bigEndian;
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF16_BE;
                    block = 21; continue;
                case 18:
                    o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF16_LE;
                    block = 21; continue;
                case 19:
                    o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                    block = 21; continue;
                case 20:
                    o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                case 21:
                    o1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._context;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).setEncoding(o0);
                    return o0;
            }
        }
    }

    /** ensureLoaded(I)Z */
    public static int ensureLoaded(Object self, int arg1) throws Throwable {
        Object o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputPtr;
                    i0 = i0 - i1;
                case 1:
                    i1 = 1;
                    if (i0 >= arg1) { block = 8; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._in;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    i2 = -1;
                    block = 5; continue;
                case 4:
                    o3 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd;
                    i5 = java.lang.reflect.Array.getLength(o3);
                    i5 = i5 - i4;
                    i2 = ((api.java.io.InputStream) o2).read(o3, i4, i5);
                case 5:
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 7:
                    i1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd;
                    i1 = i1 + i2;
                    ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) self)._inputEnd = i1;
                    i0 = i0 + i2;
                    block = 1; continue;
                case 8:
                    return i1;
            }
        }
    }
}
