package lowered.androidx.emoji2.text.flatbuffer;

/** Utf8Safe.java (androidx.emoji2.text.flatbuffer.Utf8Safe) */
public final class Utf8Safe {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.Utf8) self).$init();
        return;
    }

    /** computeEncodedLength(Ljava/lang/CharSequence;)I */
    public static int computeEncodedLength(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 4; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i3 = 128;
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    i2 = i0;
                case 5:
                    if (i1 >= i0) { block = 9; continue; }
                case 6:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i4 = 2048;
                    if (i3 >= i4) { block = 8; continue; }
                case 7:
                    i3 = 127 - i3;
                    i3 = i3 >>> 31;
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 8:
                    iA0 = api.androidx.emoji2.text.flatbuffer.Utf8Safe.encodedLengthGeneral(arg1, i1);
                    i2 = i2 + iA0;
                case 9:
                    if (i2 < i0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "UTF-8 length does not fit in int: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    l1 = (long) i2;
                    l3 = 4294967296L;
                    l1 = l1 + l3;
                    ((api.java.lang.StringBuilder) o0).append(l1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** decodeUtf8Array([BII)Ljava/lang/String; */
    public static Object decodeUtf8Array(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 | arg3;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 - arg2;
                    i1 = i1 - arg3;
                    i0 = i0 | i1;
                    if (i0 < 0) { block = 27; continue; }
                case 1:
                    i0 = arg2 + arg3;
                    oA2 = new char[arg3];
                    i7 = 0;
                    o7 = null;
                    i1 = i7;
                case 2:
                    if (arg2 >= i0) { block = 6; continue; }
                case 3:
                    i2 = ((byte[]) arg1)[arg2];
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isOneByte(i2);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = arg2 + 1;
                    i3 = i1 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleOneByte(i2, oA2, i1);
                    i1 = i3;
                    block = 2; continue;
                case 6:
                    i8 = i1;
                case 7:
                    if (arg2 >= i0) { block = 26; continue; }
                case 8:
                    i1 = arg2 + 1;
                    i2 = ((byte[]) arg1)[arg2];
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isOneByte(i2);
                    if (i3 == 0) { block = 15; continue; }
                case 9:
                    arg2 = i8 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleOneByte(i2, oA2, i8);
                case 10:
                    if (i1 >= i0) { block = 14; continue; }
                case 11:
                    i2 = ((byte[]) arg1)[i1];
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isOneByte(i2);
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i1 + 1;
                    i3 = arg2 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleOneByte(i2, oA2, arg2);
                    arg2 = i3;
                    block = 10; continue;
                case 14:
                    i8 = arg2;
                    arg2 = i1;
                    block = 7; continue;
                case 15:
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isTwoBytes(i2);
                    o4 = "Invalid UTF-8";
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    if (i1 >= i0) { block = 18; continue; }
                case 17:
                    arg2 = arg2 + 2;
                    i1 = ((byte[]) arg1)[i1];
                    i3 = i8 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleTwoBytes(i2, i1, oA2, i8);
                    i8 = i3;
                    block = 7; continue;
                case 18:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o4);
                    throw (Throwable) arg1;
                case 19:
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isThreeBytes(i2);
                    if (i3 == 0) { block = 23; continue; }
                case 20:
                    i3 = i0 + -1;
                    if (i1 >= i3) { block = 22; continue; }
                case 21:
                    i3 = arg2 + 2;
                    i1 = ((byte[]) arg1)[i1];
                    arg2 = arg2 + 3;
                    i3 = ((byte[]) arg1)[i3];
                    i4 = i8 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleThreeBytes(i2, i1, i3, oA2, i8);
                    i8 = i4;
                    block = 7; continue;
                case 22:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o4);
                    throw (Throwable) arg1;
                case 23:
                    i3 = i0 + -2;
                    if (i1 >= i3) { block = 25; continue; }
                case 24:
                    i3 = arg2 + 2;
                    i4 = ((byte[]) arg1)[i1];
                    i1 = arg2 + 3;
                    i3 = ((byte[]) arg1)[i3];
                    arg2 = arg2 + 4;
                    i5 = ((byte[]) arg1)[i1];
                    i1 = i2;
                    i2 = i4;
                    i4 = i5;
                    o5 = oA2;
                    i6 = i8;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleFourBytes(i1, i2, i3, i4, o5, i6);
                    i8 = i8 + 2;
                    block = 7; continue;
                case 25:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o4);
                    throw (Throwable) arg1;
                case 26:
                    arg1 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) arg1).$init(oA2, i7, i8);
                    return arg1;
                case 27:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    oA1 = api.java.lang.Integer.valueOf(arg2);
                    oA2 = api.java.lang.Integer.valueOf(arg3);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA1, (api.java.lang.Object) oA2};
                    oA1 = "buffer length=%d, index=%d, size=%d";
                    arg1 = api.java.lang.String.format(oA1, arg1);
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** decodeUtf8Buffer(Ljava/nio/ByteBuffer;II)Ljava/lang/String; */
    public static Object decodeUtf8Buffer(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 | arg3;
                    i1 = ((api.java.nio.Buffer) arg1).limit();
                    i1 = i1 - arg2;
                    i1 = i1 - arg3;
                    i0 = i0 | i1;
                    if (i0 < 0) { block = 27; continue; }
                case 1:
                    i0 = arg2 + arg3;
                    oA2 = new char[arg3];
                    i7 = 0;
                    o7 = null;
                    i1 = i7;
                case 2:
                    if (arg2 >= i0) { block = 6; continue; }
                case 3:
                    i2 = ((api.java.nio.ByteBuffer) arg1).get(arg2);
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isOneByte(i2);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = arg2 + 1;
                    i3 = i1 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleOneByte(i2, oA2, i1);
                    i1 = i3;
                    block = 2; continue;
                case 6:
                    i8 = i1;
                case 7:
                    if (arg2 >= i0) { block = 26; continue; }
                case 8:
                    i1 = arg2 + 1;
                    i2 = ((api.java.nio.ByteBuffer) arg1).get(arg2);
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isOneByte(i2);
                    if (i3 == 0) { block = 15; continue; }
                case 9:
                    arg2 = i8 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleOneByte(i2, oA2, i8);
                case 10:
                    if (i1 >= i0) { block = 14; continue; }
                case 11:
                    i2 = ((api.java.nio.ByteBuffer) arg1).get(i1);
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isOneByte(i2);
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i1 + 1;
                    i3 = arg2 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleOneByte(i2, oA2, arg2);
                    arg2 = i3;
                    block = 10; continue;
                case 14:
                    i8 = arg2;
                    arg2 = i1;
                    block = 7; continue;
                case 15:
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isTwoBytes(i2);
                    o4 = "Invalid UTF-8";
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    if (i1 >= i0) { block = 18; continue; }
                case 17:
                    arg2 = arg2 + 2;
                    i1 = ((api.java.nio.ByteBuffer) arg1).get(i1);
                    i3 = i8 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleTwoBytes(i2, i1, oA2, i8);
                    i8 = i3;
                    block = 7; continue;
                case 18:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o4);
                    throw (Throwable) arg1;
                case 19:
                    i3 = api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.isThreeBytes(i2);
                    if (i3 == 0) { block = 23; continue; }
                case 20:
                    i3 = i0 + -1;
                    if (i1 >= i3) { block = 22; continue; }
                case 21:
                    i3 = arg2 + 2;
                    i1 = ((api.java.nio.ByteBuffer) arg1).get(i1);
                    arg2 = arg2 + 3;
                    i3 = ((api.java.nio.ByteBuffer) arg1).get(i3);
                    i4 = i8 + 1;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleThreeBytes(i2, i1, i3, oA2, i8);
                    i8 = i4;
                    block = 7; continue;
                case 22:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o4);
                    throw (Throwable) arg1;
                case 23:
                    i3 = i0 + -2;
                    if (i1 >= i3) { block = 25; continue; }
                case 24:
                    i3 = arg2 + 2;
                    i4 = ((api.java.nio.ByteBuffer) arg1).get(i1);
                    i1 = arg2 + 3;
                    i3 = ((api.java.nio.ByteBuffer) arg1).get(i3);
                    arg2 = arg2 + 4;
                    i5 = ((api.java.nio.ByteBuffer) arg1).get(i1);
                    i1 = i2;
                    i2 = i4;
                    i4 = i5;
                    o5 = oA2;
                    i6 = i8;
                    api.androidx.emoji2.text.flatbuffer.Utf8$DecodeUtil.handleFourBytes(i1, i2, i3, i4, o5, i6);
                    i8 = i8 + 2;
                    block = 7; continue;
                case 25:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o4);
                    throw (Throwable) arg1;
                case 26:
                    arg1 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) arg1).$init(oA2, i7, i8);
                    return arg1;
                case 27:
                    o0 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    iA0 = ((api.java.nio.Buffer) arg1).limit();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    oA1 = api.java.lang.Integer.valueOf(arg2);
                    oA2 = api.java.lang.Integer.valueOf(arg3);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA1, (api.java.lang.Object) oA2};
                    oA1 = "buffer limit=%d, index=%d, limit=%d";
                    arg1 = api.java.lang.String.format(oA1, arg1);
                    ((api.java.lang.ArrayIndexOutOfBoundsException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** encodeUtf8Array(Ljava/lang/CharSequence;[BII)I */
    public static int encodeUtf8Array(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg4 = arg4 + arg3;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 128;
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i3 = i1 + arg3;
                    if (i3 >= arg4) { block = 5; continue; }
                case 3:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    if (i4 >= i2) { block = 5; continue; }
                case 4:
                    i2 = (byte) i4;
                    ((byte[]) arg2)[i3] = (byte) i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    if (i1 != i0) { block = 7; continue; }
                case 6:
                    arg3 = arg3 + i0;
                    return arg3;
                case 7:
                    arg3 = arg3 + i1;
                case 8:
                    if (i1 >= i0) { block = 32; continue; }
                case 9:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    if (i3 >= i2) { block = 12; continue; }
                case 10:
                    if (arg3 >= arg4) { block = 12; continue; }
                case 11:
                    i4 = arg3 + 1;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[arg3] = (byte) i3;
                    arg3 = i4;
                    block = 23; continue;
                case 12:
                    i4 = 2048;
                    if (i3 >= i4) { block = 15; continue; }
                case 13:
                    i4 = arg4 + -2;
                    if (arg3 > i4) { block = 15; continue; }
                case 14:
                    i4 = arg3 + 1;
                    i5 = i3 >>> 6;
                    i5 = i5 | 960;
                    i5 = (byte) i5;
                    ((byte[]) arg2)[arg3] = (byte) i5;
                    arg3 = arg3 + 2;
                    i3 = i3 & 63;
                    i3 = i3 | i2;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[i4] = (byte) i3;
                    block = 23; continue;
                case 15:
                    i4 = 57343;
                    i5 = 55296;
                    if (i3 < i5) { block = 17; continue; }
                case 16:
                    if (i4 >= i3) { block = 19; continue; }
                case 17:
                    i6 = arg4 + -3;
                    if (arg3 > i6) { block = 19; continue; }
                case 18:
                    i4 = arg3 + 1;
                    i5 = i3 >>> 12;
                    i5 = i5 | 480;
                    i5 = (byte) i5;
                    ((byte[]) arg2)[arg3] = (byte) i5;
                    i5 = arg3 + 2;
                    i6 = i3 >>> 6;
                    i6 = i6 & 63;
                    i6 = i6 | i2;
                    i6 = (byte) i6;
                    ((byte[]) arg2)[i4] = (byte) i6;
                    arg3 = arg3 + 3;
                    i3 = i3 & 63;
                    i3 = i3 | i2;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[i5] = (byte) i3;
                    block = 23; continue;
                case 19:
                    i6 = arg4 + -4;
                    if (arg3 > i6) { block = 26; continue; }
                case 20:
                    i4 = i1 + 1;
                    i5 = ((api.java.lang.CharSequence) arg1).length();
                    if (i4 == i5) { block = 25; continue; }
                case 21:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(i4);
                    i5 = api.java.lang.Character.isSurrogatePair(i3, i1);
                    if (i5 == 0) { block = 24; continue; }
                case 22:
                    i1 = api.java.lang.Character.toCodePoint(i3, i1);
                    i3 = arg3 + 1;
                    i5 = i1 >>> 18;
                    i5 = i5 | 240;
                    i5 = (byte) i5;
                    ((byte[]) arg2)[arg3] = (byte) i5;
                    i5 = arg3 + 2;
                    i6 = i1 >>> 12;
                    i6 = i6 & 63;
                    i6 = i6 | i2;
                    i6 = (byte) i6;
                    ((byte[]) arg2)[i3] = (byte) i6;
                    i3 = arg3 + 3;
                    i6 = i1 >>> 6;
                    i6 = i6 & 63;
                    i6 = i6 | i2;
                    i6 = (byte) i6;
                    ((byte[]) arg2)[i5] = (byte) i6;
                    arg3 = arg3 + 4;
                    i1 = i1 & 63;
                    i1 = i1 | i2;
                    i1 = (byte) i1;
                    ((byte[]) arg2)[i3] = (byte) i1;
                    i1 = i4;
                case 23:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 24:
                    i1 = i4;
                case 25:
                    arg1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException.$allocate();
                    i1 = i1 + -1;
                    ((api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException) arg1).$init(i1, i0);
                    throw (Throwable) arg1;
                case 26:
                    if (i5 > i3) { block = 31; continue; }
                case 27:
                    if (i3 > i4) { block = 31; continue; }
                case 28:
                    iA1 = i1 + 1;
                    arg4 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA1 == arg4) { block = 30; continue; }
                case 29:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(iA1);
                    iA0 = api.java.lang.Character.isSurrogatePair(i3, iA0);
                    if (iA0 != 0) { block = 31; continue; }
                case 30:
                    arg1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException.$allocate();
                    ((api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException) arg1).$init(i1, i0);
                    throw (Throwable) arg1;
                case 31:
                    arg1 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA3 = "Failed writing ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append$2(i3);
                    oA3 = " at index ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 32:
                    return arg3;
            }
        }
    }

    /** encodeUtf8Buffer(Ljava/lang/CharSequence;Ljava/nio/ByteBuffer;)V */
    public static void encodeUtf8Buffer(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = ((api.java.nio.Buffer) arg2).position();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 128;
                    if (i2 >= i0) { block = 4; continue; }
                case 2:
                    try {
                        i4 = ((api.java.lang.CharSequence) arg1).charAt(i2);
                        if (i4 >= i3) { block = 4; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 3:
                    try {
                        i3 = i1 + i2;
                        i4 = (byte) i4;
                        ((api.java.nio.ByteBuffer) arg2).put(i3, i4);
                        i2 = i2 + 1;
                        block = 1; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 4:
                    try {
                        if (i2 != i0) { block = 6; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 5:
                    try {
                        i0 = i1 + i2;
                        ((api.java.nio.ByteBuffer) arg2).position(i0);
                        return;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 6:
                    try {
                        i1 = i1 + i2;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 7:
                    try {
                        if (i2 >= i0) { block = 39; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.java.lang.CharSequence) arg1).charAt(i2);
                        if (i4 >= i3) { block = 11; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 9:
                    try {
                        i4 = (byte) i4;
                        ((api.java.nio.ByteBuffer) arg2).put(i1, i4);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 10:
                    block = 38; continue;
                case 11:
                    i5 = 2048;
                    if (i4 >= i5) { block = 16; continue; }
                case 12:
                    i5 = i1 + 1;
                    i6 = i4 >>> 6;
                    i6 = i6 | 192;
                    i6 = (byte) i6;
                case 13:
                    try {
                        ((api.java.nio.ByteBuffer) arg2).put(i1, i6);
                        i1 = i4 & 63;
                        i1 = i1 | i3;
                        i1 = (byte) i1;
                        ((api.java.nio.ByteBuffer) arg2).put(i5, i1);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    i1 = i5;
                    block = 38; continue;
                case 15:
                    i1 = i5;
                    block = 41; continue;
                case 16:
                    i5 = 55296;
                    if (i4 < i5) { block = 34; continue; }
                case 17:
                    i5 = 57343;
                    if (i5 >= i4) { block = 19; continue; }
                case 18:
                    block = 34; continue;
                case 19:
                    i5 = i2 + 1;
                    if (i5 == i0) { block = 33; continue; }
                case 20:
                    try {
                        i2 = ((api.java.lang.CharSequence) arg1).charAt(i5);
                        i6 = api.java.lang.Character.isSurrogatePair(i4, i2);
                        if (i6 == 0) { block = 32; continue; }
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 21:
                    try {
                        i2 = api.java.lang.Character.toCodePoint(i4, i2);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 22:
                    i4 = i1 + 1;
                    i6 = i2 >>> 18;
                    i6 = i6 | 240;
                    i6 = (byte) i6;
                case 23:
                    try {
                        ((api.java.nio.ByteBuffer) arg2).put(i1, i6);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 24:
                    i6 = i1 + 2;
                    i7 = i2 >>> 12;
                    i7 = i7 & 63;
                    i7 = i7 | i3;
                    i7 = (byte) i7;
                case 25:
                    try {
                        ((api.java.nio.ByteBuffer) arg2).put(i4, i7);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 26:
                    i1 = i1 + 3;
                    i4 = i2 >>> 6;
                    i4 = i4 & 63;
                    i4 = i4 | i3;
                    i4 = (byte) i4;
                case 27:
                    try {
                        ((api.java.nio.ByteBuffer) arg2).put(i6, i4);
                        i2 = i2 & 63;
                        i2 = i2 | i3;
                        i2 = (byte) i2;
                        ((api.java.nio.ByteBuffer) arg2).put(i1, i2);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 29; continue;
                    }
                case 28:
                    i2 = i5;
                    block = 38; continue;
                case 29:
                    i2 = i5;
                    block = 41; continue;
                case 30:
                    i2 = i5;
                    i1 = i6;
                    block = 41; continue;
                case 31:
                    i1 = i4;
                    block = 29; continue;
                case 32:
                    i2 = i5;
                case 33:
                    try {
                        o3 = api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException.$allocate();
                        ((api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException) o3).$init(i2, i0);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 34:
                    i5 = i1 + 1;
                    i6 = i4 >>> 12;
                    i6 = i6 | 224;
                    i6 = (byte) i6;
                case 35:
                    try {
                        ((api.java.nio.ByteBuffer) arg2).put(i1, i6);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 36:
                    i1 = i1 + 2;
                    i6 = i4 >>> 6;
                    i6 = i6 & 63;
                    i6 = i6 | i3;
                    i6 = (byte) i6;
                case 37:
                    try {
                        ((api.java.nio.ByteBuffer) arg2).put(i5, i6);
                        i4 = i4 & 63;
                        i4 = i4 | i3;
                        i4 = (byte) i4;
                        ((api.java.nio.ByteBuffer) arg2).put(i1, i4);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 38:
                    try {
                        i2 = i2 + 1;
                        i1 = i1 + 1;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 39:
                    try {
                        ((api.java.nio.ByteBuffer) arg2).position(i1);
                    } catch (caught.api.java.lang.IndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 41; continue;
                    }
                case 40:
                    return;
                case 41:
                    i0 = ((api.java.nio.Buffer) arg2).position();
                    iA1 = ((api.java.nio.Buffer) arg2).position();
                    i1 = i1 - iA1;
                    i1 = i1 + 1;
                    iA1 = api.java.lang.Math.max(i2, i1);
                    i0 = i0 + iA1;
                    arg2 = api.java.lang.ArrayIndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Failed writing ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(i2);
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = " at index ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.ArrayIndexOutOfBoundsException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** encodedLengthGeneral(Ljava/lang/CharSequence;I)I */
    public static int encodedLengthGeneral(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (arg2 >= i0) { block = 10; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i3 = 2048;
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    i2 = 127 - i2;
                    i2 = i2 >>> 31;
                    i1 = i1 + i2;
                    block = 9; continue;
                case 4:
                    i1 = i1 + 2;
                    i3 = 55296;
                    if (i3 > i2) { block = 9; continue; }
                case 5:
                    i3 = 57343;
                    if (i2 > i3) { block = 9; continue; }
                case 6:
                    i2 = api.java.lang.Character.codePointAt(arg1, arg2);
                    i3 = 0x10000;
                    if (i2 < i3) { block = 8; continue; }
                case 7:
                    arg2 = arg2 + 1;
                    block = 9; continue;
                case 8:
                    arg1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException.$allocate();
                    ((api.androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException) arg1).$init(arg2, i0);
                    throw (Throwable) arg1;
                case 9:
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 10:
                    return i1;
            }
        }
    }

    /** decodeUtf8(Ljava/nio/ByteBuffer;II)Ljava/lang/String; */
    public static Object decodeUtf8(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.ByteBuffer) arg1).hasArray();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.nio.ByteBuffer) arg1).array();
                    iA1 = ((api.java.nio.ByteBuffer) arg1).arrayOffset();
                    iA1 = iA1 + arg2;
                    arg1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe.decodeUtf8Array(o0, iA1, arg3);
                    return arg1;
                case 2:
                    arg1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe.decodeUtf8Buffer(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** encodeUtf8(Ljava/lang/CharSequence;Ljava/nio/ByteBuffer;)V */
    public static void encodeUtf8(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.ByteBuffer) arg2).hasArray();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.nio.ByteBuffer) arg2).arrayOffset();
                    o1 = ((api.java.nio.ByteBuffer) arg2).array();
                    i2 = ((api.java.nio.Buffer) arg2).position();
                    i2 = i2 + i0;
                    i3 = ((api.java.nio.Buffer) arg2).remaining();
                    iA1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe.encodeUtf8Array(arg1, o1, i2, i3);
                    iA1 = iA1 - i0;
                    ((api.java.nio.ByteBuffer) arg2).position(iA1);
                    block = 3; continue;
                case 2:
                    api.androidx.emoji2.text.flatbuffer.Utf8Safe.encodeUtf8Buffer(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** encodedLength(Ljava/lang/CharSequence;)I */
    public static int encodedLength(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.androidx.emoji2.text.flatbuffer.Utf8Safe.computeEncodedLength(arg1);
        return iA1;
    }
}
