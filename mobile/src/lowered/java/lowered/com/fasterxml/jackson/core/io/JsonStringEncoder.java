package lowered.com.fasterxml.jackson.core.io;

/** com.fasterxml.jackson.core.io.JsonStringEncoder */
public final class JsonStringEncoder {
    /** [B */
    public static byte[] HB;
    /** [C */
    public static char[] HC;
    public static final int INITIAL_BYTE_BUFFER_SIZE = 200;
    public static final int INITIAL_CHAR_BUFFER_SIZE = 120;
    public static final int SURR1_FIRST = 55296;
    public static final int SURR1_LAST = 56319;
    public static final int SURR2_FIRST = 56320;
    public static final int SURR2_LAST = 57343;
    /** Lcom/fasterxml/jackson/core/io/JsonStringEncoder; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.copyHexChars();
        api.com.fasterxml.jackson.core.io.JsonStringEncoder.HC = o0;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.copyHexBytes();
        api.com.fasterxml.jackson.core.io.JsonStringEncoder.HB = o0;
        o0 = api.com.fasterxml.jackson.core.io.JsonStringEncoder.$allocate();
        ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).$init();
        api.com.fasterxml.jackson.core.io.JsonStringEncoder.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _appendByte(IILcom/fasterxml/jackson/core/util/ByteArrayBuilder;I)I */
    public static int _appendByte(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object oA2 = null, oA4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).setCurrentSegmentLength(arg4);
                    arg4 = 92;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg4);
                    if (arg2 >= 0) { block = 5; continue; }
                case 1:
                    arg2 = 117;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg2);
                    arg2 = 255;
                    if (arg1 <= arg2) { block = 3; continue; }
                case 2:
                    arg2 = arg1 >> 8;
                    oA4 = api.com.fasterxml.jackson.core.io.JsonStringEncoder.HB;
                    i0 = arg1 >> 12;
                    i0 = ((byte[]) oA4)[i0];
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(i0);
                    arg2 = arg2 & 15;
                    arg2 = ((byte[]) oA4)[arg2];
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg2);
                    arg1 = arg1 & 255;
                    block = 4; continue;
                case 3:
                    arg2 = 48;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg2);
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg2);
                case 4:
                    oA2 = api.com.fasterxml.jackson.core.io.JsonStringEncoder.HB;
                    arg4 = arg1 >> 4;
                    arg4 = ((byte[]) oA2)[arg4];
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg4);
                    arg1 = arg1 & 15;
                    arg1 = ((byte[]) oA2)[arg1];
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg1);
                    block = 6; continue;
                case 5:
                    arg1 = (byte) arg2;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).append(arg1);
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg3).getCurrentSegmentLength();
                    return arg1;
            }
        }
    }

    /** _appendNamed(I[C)I */
    public static int _appendNamed(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = (char) arg1;
        ((char[]) arg2)[i0] = (char) arg1;
        arg1 = 2;
        return arg1;
    }

    /** _appendNumeric(I[C)I */
    public static int _appendNumeric(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 117;
        ((char[]) arg2)[i0] = (char) i1;
        o0 = api.com.fasterxml.jackson.core.io.JsonStringEncoder.HC;
        i1 = arg1 >> 4;
        i1 = ((char[]) o0)[i1];
        i2 = 4;
        ((char[]) arg2)[i2] = (char) i1;
        arg1 = arg1 & 15;
        arg1 = ((char[]) o0)[arg1];
        i0 = 5;
        ((char[]) arg2)[i0] = (char) arg1;
        arg1 = 6;
        return arg1;
    }

    /** _convert(II)I */
    public static int _convert(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 56320;
                    if (arg2 < i0) { block = 3; continue; }
                case 1:
                    i1 = 57343;
                    if (arg2 > i1) { block = 3; continue; }
                case 2:
                    i1 = 55296;
                    arg1 = arg1 - i1;
                    arg1 = arg1 << 10;
                    i1 = 0x10000;
                    arg1 = arg1 + i1;
                    arg2 = arg2 - i0;
                    arg1 = arg1 + arg2;
                    return arg1;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Broken surrogate pair: first char 0x";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    oA0 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ", second 0x";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = "; illegal combination";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** _illegal(I)V */
    public static void _illegal(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        oA0 = api.com.fasterxml.jackson.core.io.UTF8Writer.illegalSurrogateDesc(arg1);
        ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** _qbuf()[C */
    public static Object _qbuf(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 6;
        o0 = new char[i0];
        i1 = 0;
        o1 = null;
        i2 = 92;
        ((char[]) o0)[i1] = (char) i2;
        i1 = 2;
        i2 = 48;
        ((char[]) o0)[i1] = (char) i2;
        i1 = 3;
        ((char[]) o0)[i1] = (char) i2;
        return o0;
    }

    /** getInstance()Lcom/fasterxml/jackson/core/io/JsonStringEncoder; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.JsonStringEncoder.instance;
        return o0;
    }

    /** encodeAsUTF8(Ljava/lang/CharSequence;)[B */
    public static Object encodeAsUTF8(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 200;
                    o2 = new byte[i1];
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = i3;
                    i6 = i5;
                case 1:
                    if (i5 >= i0) { block = 38; continue; }
                case 2:
                    i7 = i5 + 1;
                    i5 = ((api.java.lang.CharSequence) arg1).charAt(i5);
                case 3:
                    i8 = 127;
                    if (i5 > i8) { block = 11; continue; }
                case 4:
                    if (i6 < i1) { block = 8; continue; }
                case 5:
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    o4 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.fromInitial(o2, i6);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i6 = i3;
                    i10 = i2;
                    o2 = o1;
                    i1 = i10;
                case 8:
                    i8 = i6 + 1;
                    i5 = (byte) i5;
                    ((byte[]) o2)[i6] = (byte) i5;
                    if (i7 < i0) { block = 10; continue; }
                case 9:
                    i6 = i8;
                    block = 38; continue;
                case 10:
                    i5 = i7 + 1;
                    i6 = ((api.java.lang.CharSequence) arg1).charAt(i7);
                    i7 = i5;
                    i5 = i6;
                    i6 = i8;
                    block = 3; continue;
                case 11:
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    o4 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.fromInitial(o2, i6);
                case 13:
                    if (i6 < i1) { block = 15; continue; }
                case 14:
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i1 = java.lang.reflect.Array.getLength(o2);
                    i6 = i3;
                case 15:
                    i8 = 2048;
                    if (i5 >= i8) { block = 18; continue; }
                case 16:
                    i8 = i6 + 1;
                    i9 = i5 >> 6;
                    i9 = i9 | 192;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                case 17:
                    i6 = i5;
                    i5 = i7;
                    block = 35; continue;
                case 18:
                    i8 = 55296;
                    if (i5 < i8) { block = 32; continue; }
                case 19:
                    i8 = 57343;
                    if (i5 <= i8) { block = 21; continue; }
                case 20:
                    block = 32; continue;
                case 21:
                    i8 = 56319;
                    if (i5 <= i8) { block = 23; continue; }
                case 22:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i5);
                case 23:
                    if (i7 < i0) { block = 25; continue; }
                case 24:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i5);
                case 25:
                    i8 = i7 + 1;
                    i7 = ((api.java.lang.CharSequence) arg1).charAt(i7);
                    i5 = api.com.fasterxml.jackson.core.io.JsonStringEncoder._convert(i5, i7);
                    i7 = 0x10ffff;
                    if (i5 <= i7) { block = 27; continue; }
                case 26:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i5);
                case 27:
                    i7 = i6 + 1;
                    i9 = i5 >> 18;
                    i9 = i9 | 240;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                    if (i7 < i1) { block = 29; continue; }
                case 28:
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i1 = java.lang.reflect.Array.getLength(o2);
                    i7 = i3;
                case 29:
                    i6 = i7 + 1;
                    i9 = i5 >> 12;
                    i9 = i9 & 63;
                    i9 = i9 | 128;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i7] = (byte) i9;
                    if (i6 < i1) { block = 31; continue; }
                case 30:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i6 = i3;
                    i10 = i2;
                    o2 = o1;
                    i1 = i10;
                case 31:
                    i7 = i6 + 1;
                    i9 = i5 >> 6;
                    i9 = i9 & 63;
                    i9 = i9 | 128;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                    i6 = i5;
                    i5 = i8;
                    i8 = i7;
                    block = 35; continue;
                case 32:
                    i8 = i6 + 1;
                    i9 = i5 >> 12;
                    i9 = i9 | 224;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                    if (i8 < i1) { block = 34; continue; }
                case 33:
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i1 = java.lang.reflect.Array.getLength(o2);
                    i8 = i3;
                case 34:
                    i6 = i8 + 1;
                    i9 = i5 >> 6;
                    i9 = i9 & 63;
                    i9 = i9 | 128;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i8] = (byte) i9;
                    i8 = i6;
                    block = 17; continue;
                case 35:
                    if (i8 < i1) { block = 37; continue; }
                case 36:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i8 = i3;
                    i10 = i2;
                    o2 = o1;
                    i1 = i10;
                case 37:
                    i7 = i8 + 1;
                    i6 = i6 & 63;
                    i6 = i6 | 128;
                    i6 = (byte) i6;
                    ((byte[]) o2)[i8] = (byte) i6;
                    i6 = i7;
                    block = 1; continue;
                case 38:
                    if (o4 != null) { block = 40; continue; }
                case 39:
                    arg1 = api.java.util.Arrays.copyOfRange(o2, i3, i6);
                    return arg1;
                case 40:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).completeAndCoalesce(i6);
                    return arg1;
            }
        }
    }

    /** encodeAsUTF8(Ljava/lang/String;)[B */
    public static Object encodeAsUTF8$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 200;
                    o2 = new byte[i1];
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = i3;
                    i6 = i5;
                case 1:
                    if (i5 >= i0) { block = 38; continue; }
                case 2:
                    i7 = i5 + 1;
                    i5 = ((api.java.lang.String) arg1).charAt(i5);
                case 3:
                    i8 = 127;
                    if (i5 > i8) { block = 11; continue; }
                case 4:
                    if (i6 < i1) { block = 8; continue; }
                case 5:
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    o4 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.fromInitial(o2, i6);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i6 = i3;
                    i10 = i2;
                    o2 = o1;
                    i1 = i10;
                case 8:
                    i8 = i6 + 1;
                    i5 = (byte) i5;
                    ((byte[]) o2)[i6] = (byte) i5;
                    if (i7 < i0) { block = 10; continue; }
                case 9:
                    i6 = i8;
                    block = 38; continue;
                case 10:
                    i5 = i7 + 1;
                    i6 = ((api.java.lang.String) arg1).charAt(i7);
                    i7 = i5;
                    i5 = i6;
                    i6 = i8;
                    block = 3; continue;
                case 11:
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    o4 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.fromInitial(o2, i6);
                case 13:
                    if (i6 < i1) { block = 15; continue; }
                case 14:
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i1 = java.lang.reflect.Array.getLength(o2);
                    i6 = i3;
                case 15:
                    i8 = 2048;
                    if (i5 >= i8) { block = 18; continue; }
                case 16:
                    i8 = i6 + 1;
                    i9 = i5 >> 6;
                    i9 = i9 | 192;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                case 17:
                    i6 = i5;
                    i5 = i7;
                    block = 35; continue;
                case 18:
                    i8 = 55296;
                    if (i5 < i8) { block = 32; continue; }
                case 19:
                    i8 = 57343;
                    if (i5 <= i8) { block = 21; continue; }
                case 20:
                    block = 32; continue;
                case 21:
                    i8 = 56319;
                    if (i5 <= i8) { block = 23; continue; }
                case 22:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i5);
                case 23:
                    if (i7 < i0) { block = 25; continue; }
                case 24:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i5);
                case 25:
                    i8 = i7 + 1;
                    i7 = ((api.java.lang.String) arg1).charAt(i7);
                    i5 = api.com.fasterxml.jackson.core.io.JsonStringEncoder._convert(i5, i7);
                    i7 = 0x10ffff;
                    if (i5 <= i7) { block = 27; continue; }
                case 26:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i5);
                case 27:
                    i7 = i6 + 1;
                    i9 = i5 >> 18;
                    i9 = i9 | 240;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                    if (i7 < i1) { block = 29; continue; }
                case 28:
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i1 = java.lang.reflect.Array.getLength(o2);
                    i7 = i3;
                case 29:
                    i6 = i7 + 1;
                    i9 = i5 >> 12;
                    i9 = i9 & 63;
                    i9 = i9 | 128;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i7] = (byte) i9;
                    if (i6 < i1) { block = 31; continue; }
                case 30:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i6 = i3;
                    i10 = i2;
                    o2 = o1;
                    i1 = i10;
                case 31:
                    i7 = i6 + 1;
                    i9 = i5 >> 6;
                    i9 = i9 & 63;
                    i9 = i9 | 128;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                    i6 = i5;
                    i5 = i8;
                    i8 = i7;
                    block = 35; continue;
                case 32:
                    i8 = i6 + 1;
                    i9 = i5 >> 12;
                    i9 = i9 | 224;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i6] = (byte) i9;
                    if (i8 < i1) { block = 34; continue; }
                case 33:
                    o2 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i1 = java.lang.reflect.Array.getLength(o2);
                    i8 = i3;
                case 34:
                    i6 = i8 + 1;
                    i9 = i5 >> 6;
                    i9 = i9 & 63;
                    i9 = i9 | 128;
                    i9 = (byte) i9;
                    ((byte[]) o2)[i8] = (byte) i9;
                    i8 = i6;
                    block = 17; continue;
                case 35:
                    if (i8 < i1) { block = 37; continue; }
                case 36:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).finishCurrentSegment();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i8 = i3;
                    i10 = i2;
                    o2 = o1;
                    i1 = i10;
                case 37:
                    i7 = i8 + 1;
                    i6 = i6 & 63;
                    i6 = i6 | 128;
                    i6 = (byte) i6;
                    ((byte[]) o2)[i8] = (byte) i6;
                    i6 = i7;
                    block = 1; continue;
                case 38:
                    if (o4 != null) { block = 40; continue; }
                case 39:
                    arg1 = api.java.util.Arrays.copyOfRange(o2, i3, i6);
                    return arg1;
                case 40:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o4).completeAndCoalesce(i6);
                    return arg1;
            }
        }
    }

    /** quoteAsString(Ljava/lang/CharSequence;Ljava/lang/StringBuilder;)V */
    public static void quoteAsString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = i3;
                case 1:
                    if (i5 >= i2) { block = 11; continue; }
                case 2:
                    i6 = ((api.java.lang.CharSequence) arg1).charAt(i5);
                    if (i6 >= i1) { block = 10; continue; }
                case 3:
                    i7 = ((int[]) o0)[i6];
                    if (i7 == 0) { block = 10; continue; }
                case 4:
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    o4 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._qbuf();
                case 6:
                    i6 = i5 + 1;
                    i5 = ((api.java.lang.CharSequence) arg1).charAt(i5);
                    i7 = ((int[]) o0)[i5];
                    if (i7 >= 0) { block = 8; continue; }
                case 7:
                    i5 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._appendNumeric(i5, o4);
                    block = 9; continue;
                case 8:
                    i5 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._appendNamed(i7, o4);
                case 9:
                    ((api.java.lang.StringBuilder) arg2).append$2(o4, i3, i5);
                    i5 = i6;
                    block = 1; continue;
                case 10:
                    ((api.java.lang.StringBuilder) arg2).append$3(i6);
                    i5 = i5 + 1;
                    if (i5 < i2) { block = 2; continue; }
                case 11:
                    return;
            }
        }
    }

    /** quoteAsString(Ljava/lang/CharSequence;)[C */
    public static Object quoteAsString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self).quoteAsString(arg1);
                    return arg1;
                case 2:
                    i0 = 120;
                    o0 = new char[i0];
                    o1 = api.com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = ((api.java.lang.CharSequence) arg1).length();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = o4;
                    i7 = i5;
                    i8 = i7;
                case 3:
                    if (i7 >= i3) { block = 26; continue; }
                case 4:
                    i9 = ((api.java.lang.CharSequence) arg1).charAt(i7);
                    if (i9 >= i2) { block = 19; continue; }
                case 5:
                    i10 = ((int[]) o1)[i9];
                    if (i10 == 0) { block = 19; continue; }
                case 6:
                    if (o6 != null) { block = 8; continue; }
                case 7:
                    o6 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._qbuf();
                case 8:
                    i9 = i7 + 1;
                    i7 = ((api.java.lang.CharSequence) arg1).charAt(i7);
                    i10 = ((int[]) o1)[i7];
                    if (i10 >= 0) { block = 10; continue; }
                case 9:
                    i7 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._appendNumeric(i7, o6);
                    block = 11; continue;
                case 10:
                    i7 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._appendNamed(i10, o6);
                case 11:
                    i10 = i8 + i7;
                    i11 = java.lang.reflect.Array.getLength(o0);
                    if (i10 <= i11) { block = 17; continue; }
                case 12:
                    i10 = java.lang.reflect.Array.getLength(o0);
                    i10 = i10 - i8;
                    if (i10 <= 0) { block = 14; continue; }
                case 13:
                    api.java.lang.System.arraycopy(o6, i5, o0, i8, i10);
                case 14:
                    if (o4 != null) { block = 16; continue; }
                case 15:
                    o4 = api.com.fasterxml.jackson.core.util.TextBuffer.fromInitial(o0);
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o4).finishCurrentSegment();
                    i7 = i7 - i10;
                    api.java.lang.System.arraycopy(o6, i10, o0, i5, i7);
                    i8 = i7;
                    block = 18; continue;
                case 17:
                    api.java.lang.System.arraycopy(o6, i5, o0, i8, i7);
                    i8 = i10;
                case 18:
                    i7 = i9;
                    block = 3; continue;
                case 19:
                    i10 = java.lang.reflect.Array.getLength(o0);
                    if (i8 < i10) { block = 23; continue; }
                case 20:
                    if (o4 != null) { block = 22; continue; }
                case 21:
                    o4 = api.com.fasterxml.jackson.core.util.TextBuffer.fromInitial(o0);
                case 22:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o4).finishCurrentSegment();
                    i8 = i5;
                case 23:
                    i10 = i8 + 1;
                    ((char[]) o0)[i8] = (char) i9;
                    i7 = i7 + 1;
                    if (i7 < i3) { block = 25; continue; }
                case 24:
                    i8 = i10;
                    block = 26; continue;
                case 25:
                    i8 = i10;
                    block = 4; continue;
                case 26:
                    if (o4 != null) { block = 28; continue; }
                case 27:
                    arg1 = api.java.util.Arrays.copyOfRange$2(o0, i5, i8);
                    return arg1;
                case 28:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o4).setCurrentLength(i8);
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o4).contentsAsArray();
                    return arg1;
            }
        }
    }

    /** quoteAsString(Ljava/lang/String;)[C */
    public static Object quoteAsString$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 120;
                    o0 = new char[i0];
                    o1 = api.com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = ((api.java.lang.String) arg1).length();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = i4;
                    i8 = i7;
                    o6 = o5;
                case 1:
                    if (i7 >= i3) { block = 24; continue; }
                case 2:
                    i9 = ((api.java.lang.String) arg1).charAt(i7);
                    if (i9 >= i2) { block = 17; continue; }
                case 3:
                    i10 = ((int[]) o1)[i9];
                    if (i10 == 0) { block = 17; continue; }
                case 4:
                    if (o6 != null) { block = 6; continue; }
                case 5:
                    o6 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._qbuf();
                case 6:
                    i9 = i7 + 1;
                    i7 = ((api.java.lang.String) arg1).charAt(i7);
                    i10 = ((int[]) o1)[i7];
                    if (i10 >= 0) { block = 8; continue; }
                case 7:
                    i7 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._appendNumeric(i7, o6);
                    block = 9; continue;
                case 8:
                    i7 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._appendNamed(i10, o6);
                case 9:
                    i10 = i8 + i7;
                    i11 = java.lang.reflect.Array.getLength(o0);
                    if (i10 <= i11) { block = 15; continue; }
                case 10:
                    i10 = java.lang.reflect.Array.getLength(o0);
                    i10 = i10 - i8;
                    if (i10 <= 0) { block = 12; continue; }
                case 11:
                    api.java.lang.System.arraycopy(o6, i4, o0, i8, i10);
                case 12:
                    if (o5 != null) { block = 14; continue; }
                case 13:
                    o5 = api.com.fasterxml.jackson.core.util.TextBuffer.fromInitial(o0);
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o5).finishCurrentSegment();
                    i7 = i7 - i10;
                    api.java.lang.System.arraycopy(o6, i10, o0, i4, i7);
                    i8 = i7;
                    block = 16; continue;
                case 15:
                    api.java.lang.System.arraycopy(o6, i4, o0, i8, i7);
                    i8 = i10;
                case 16:
                    i7 = i9;
                    block = 1; continue;
                case 17:
                    i10 = java.lang.reflect.Array.getLength(o0);
                    if (i8 < i10) { block = 21; continue; }
                case 18:
                    if (o5 != null) { block = 20; continue; }
                case 19:
                    o5 = api.com.fasterxml.jackson.core.util.TextBuffer.fromInitial(o0);
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o5).finishCurrentSegment();
                    i8 = i4;
                case 21:
                    i10 = i8 + 1;
                    ((char[]) o0)[i8] = (char) i9;
                    i7 = i7 + 1;
                    if (i7 < i3) { block = 23; continue; }
                case 22:
                    i8 = i10;
                    block = 24; continue;
                case 23:
                    i8 = i10;
                    block = 2; continue;
                case 24:
                    if (o5 != null) { block = 26; continue; }
                case 25:
                    arg1 = api.java.util.Arrays.copyOfRange$2(o0, i4, i8);
                    return arg1;
                case 26:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o5).setCurrentLength(i8);
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o5).contentsAsArray();
                    return arg1;
            }
        }
    }

    /** quoteAsUTF8(Ljava/lang/String;)[B */
    public static Object quoteAsUTF8(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 200;
                    o1 = new byte[i1];
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = i2;
                    i5 = i4;
                case 1:
                    if (i4 >= i0) { block = 43; continue; }
                case 2:
                    o6 = api.com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes();
                case 3:
                    i7 = ((api.java.lang.String) arg1).charAt(i4);
                    i8 = 127;
                    if (i7 > i8) { block = 13; continue; }
                case 4:
                    i9 = ((int[]) o6)[i7];
                    if (i9 == 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    i8 = java.lang.reflect.Array.getLength(o1);
                    if (i5 < i8) { block = 10; continue; }
                case 7:
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o3 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.fromInitial(o1, i5);
                case 9:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).finishCurrentSegment();
                    i5 = i2;
                case 10:
                    i8 = i5 + 1;
                    i7 = (byte) i7;
                    ((byte[]) o1)[i5] = (byte) i7;
                    i4 = i4 + 1;
                    if (i4 < i0) { block = 12; continue; }
                case 11:
                    i5 = i8;
                    block = 43; continue;
                case 12:
                    i5 = i8;
                    block = 3; continue;
                case 13:
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    o3 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.fromInitial(o1, i5);
                case 15:
                    i7 = java.lang.reflect.Array.getLength(o1);
                    if (i5 < i7) { block = 17; continue; }
                case 16:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).finishCurrentSegment();
                    i5 = i2;
                case 17:
                    i7 = i4 + 1;
                    i9 = ((api.java.lang.String) arg1).charAt(i4);
                    if (i9 > i8) { block = 20; continue; }
                case 18:
                    i1 = ((int[]) o6)[i9];
                    i5 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) self)._appendByte(i9, i1, o3, i5);
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).getCurrentSegment();
                case 19:
                    i4 = i7;
                    block = 1; continue;
                case 20:
                    i6 = 2047;
                    if (i9 > i6) { block = 22; continue; }
                case 21:
                    i4 = i5 + 1;
                    i6 = i9 >> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i5] = (byte) i6;
                    i5 = i9 & 63;
                    i5 = i5 | 128;
                    block = 40; continue;
                case 22:
                    i6 = 55296;
                    if (i9 < i6) { block = 37; continue; }
                case 23:
                    i6 = 57343;
                    if (i9 <= i6) { block = 25; continue; }
                case 24:
                    block = 37; continue;
                case 25:
                    i6 = 56319;
                    if (i9 <= i6) { block = 27; continue; }
                case 26:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i9);
                case 27:
                    if (i7 < i0) { block = 29; continue; }
                case 28:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i9);
                case 29:
                    i4 = i4 + 2;
                    i6 = ((api.java.lang.String) arg1).charAt(i7);
                    i6 = api.com.fasterxml.jackson.core.io.JsonStringEncoder._convert(i9, i6);
                    i7 = 0x10ffff;
                    if (i6 <= i7) { block = 31; continue; }
                case 30:
                    api.com.fasterxml.jackson.core.io.JsonStringEncoder._illegal(i6);
                case 31:
                    i7 = i5 + 1;
                    i8 = i6 >> 18;
                    i8 = i8 | 240;
                    i8 = (byte) i8;
                    ((byte[]) o1)[i5] = (byte) i8;
                    i5 = java.lang.reflect.Array.getLength(o1);
                    if (i7 < i5) { block = 33; continue; }
                case 32:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).finishCurrentSegment();
                    i7 = i2;
                case 33:
                    i5 = i7 + 1;
                    i8 = i6 >> 12;
                    i8 = i8 & 63;
                    i8 = i8 | 128;
                    i8 = (byte) i8;
                    ((byte[]) o1)[i7] = (byte) i8;
                    i7 = java.lang.reflect.Array.getLength(o1);
                    if (i5 < i7) { block = 35; continue; }
                case 34:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).finishCurrentSegment();
                    i5 = i2;
                case 35:
                    i7 = i5 + 1;
                    i8 = i6 >> 6;
                    i8 = i8 & 63;
                    i8 = i8 | 128;
                    i8 = (byte) i8;
                    ((byte[]) o1)[i5] = (byte) i8;
                    i5 = i6 & 63;
                    i5 = i5 | 128;
                    i10 = i7;
                    i7 = i4;
                case 36:
                    i4 = i10;
                    block = 40; continue;
                case 37:
                    i4 = i5 + 1;
                    i6 = i9 >> 12;
                    i6 = i6 | 224;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i5] = (byte) i6;
                    i5 = java.lang.reflect.Array.getLength(o1);
                    if (i4 < i5) { block = 39; continue; }
                case 38:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).finishCurrentSegment();
                    i4 = i2;
                case 39:
                    i5 = i4 + 1;
                    i6 = i9 >> 6;
                    i6 = i6 & 63;
                    i6 = i6 | 128;
                    i6 = (byte) i6;
                    ((byte[]) o1)[i4] = (byte) i6;
                    i4 = i9 & 63;
                    i4 = i4 | 128;
                    i10 = i5;
                    i5 = i4;
                    block = 36; continue;
                case 40:
                    i6 = java.lang.reflect.Array.getLength(o1);
                    if (i4 < i6) { block = 42; continue; }
                case 41:
                    o1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).finishCurrentSegment();
                    i4 = i2;
                case 42:
                    i6 = i4 + 1;
                    i5 = (byte) i5;
                    ((byte[]) o1)[i4] = (byte) i5;
                    i5 = i6;
                    block = 19; continue;
                case 43:
                    if (o3 != null) { block = 45; continue; }
                case 44:
                    arg1 = api.java.util.Arrays.copyOfRange(o1, i2, i5);
                    return arg1;
                case 45:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o3).completeAndCoalesce(i5);
                    return arg1;
            }
        }
    }
}
