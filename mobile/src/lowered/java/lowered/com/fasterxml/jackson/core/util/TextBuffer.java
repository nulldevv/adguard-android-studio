package lowered.com.fasterxml.jackson.core.util;

/** com.fasterxml.jackson.core.util.TextBuffer */
public final class TextBuffer {
    public static final int MAX_SEGMENT_LEN = 65536;
    public static final int MIN_SEGMENT_LEN = 500;
    /** [C */
    public static char[] NO_CHARS;
    /** Lcom/fasterxml/jackson/core/util/BufferRecycler; */
    public Object _allocator;
    /** [C */
    public char[] _currentSegment;
    public int _currentSize;
    public boolean _hasSegments;
    /** [C */
    public char[] _inputBuffer;
    public int _inputLen;
    public int _inputStart;
    /** [C */
    public char[] _resultArray;
    public String _resultString;
    public int _segmentSize;
    /** Ljava/util/ArrayList; */
    public Object _segments;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new char[i0];
        api.com.fasterxml.jackson.core.util.TextBuffer.NO_CHARS = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/util/BufferRecycler;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._allocator = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/util/BufferRecycler;[C)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._allocator = arg1;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = arg2;
        iA1 = java.lang.reflect.Array.getLength(arg2);
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = iA1;
        iA1 = -1;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = iA1;
        return;
    }

    /** buf(I)[C */
    public static Object buf(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._allocator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    oA1 = ((api.com.fasterxml.jackson.core.util.BufferRecycler) o0).allocCharBuffer(i1, arg1);
                    return oA1;
                case 2:
                    i0 = 500;
                    arg1 = api.java.lang.Math.max(arg1, i0);
                    oA1 = new char[arg1];
                    return oA1;
            }
        }
    }

    /** carr(I)[C */
    public static Object carr(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new char[arg1];
        return oA1;
    }

    /** clearSegments()V */
    public static void clearSegments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments = i0;
        o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
        ((api.java.util.ArrayList) o1).clear();
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize = i0;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i0;
        return;
    }

    /** expand(I)V */
    public static void expand(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA1).$init();
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments = oA1;
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments = i0;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    ((api.java.util.ArrayList) o0).add(oA1);
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize;
                    i1 = java.lang.reflect.Array.getLength(oA1);
                    i0 = i0 + i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i0;
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                    i0 = arg1 >> 1;
                    arg1 = arg1 + i0;
                    i0 = 500;
                    if (arg1 >= i0) { block = 4; continue; }
                case 3:
                    arg1 = i0;
                    block = 6; continue;
                case 4:
                    i0 = 0x10000;
                    if (arg1 <= i0) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).carr(arg1);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = oA1;
                    return;
            }
        }
    }

    /** fromInitial([C)Lcom/fasterxml/jackson/core/util/TextBuffer; */
    public static Object fromInitial(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.core.util.TextBuffer.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).$init(o1, arg1);
        return o0;
    }

    /** resultArray()[C */
    public static Object resultArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.String) o0).toCharArray();
                    return o0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    i1 = 1;
                    if (i0 < 0) { block = 8; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.core.util.TextBuffer.NO_CHARS;
                    return o0;
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    o0 = api.java.util.Arrays.copyOf$7(o0, i2);
                    return o0;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    i2 = i2 + i0;
                    o0 = api.java.util.Arrays.copyOfRange$2(o1, i0, i2);
                    return o0;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).size();
                    if (i0 >= i1) { block = 10; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.core.util.TextBuffer.NO_CHARS;
                    return o0;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).carr(i0);
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i3 = i2;
                    i4 = i3;
                case 12:
                    if (i3 >= i1) { block = 15; continue; }
                case 13:
                    o5 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    o5 = ((api.java.util.ArrayList) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, char[].class);
                    i6 = java.lang.reflect.Array.getLength(o5);
                    api.java.lang.System.arraycopy(o5, i2, o0, i4, i6);
                    i4 = i4 + i6;
                    i3 = i3 + 1;
                    block = 12; continue;
                case 14:
                    i4 = i2;
                case 15:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    api.java.lang.System.arraycopy(o1, i2, o0, i4, i3);
                    return o0;
            }
        }
    }

    /** unshare(I)V */
    public static void unshare(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i1;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    i3 = 0;
                    o3 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = o3;
                    i3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    i4 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i4;
                    arg1 = arg1 + i0;
                    o4 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o4 == null) { block = 2; continue; }
                case 1:
                    i4 = java.lang.reflect.Array.getLength(o4);
                    if (arg1 <= i4) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).buf(arg1);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = oA1;
                case 3:
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    api.java.lang.System.arraycopy(o2, i3, oA1, i1, i0);
                case 5:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i0;
                    return;
            }
        }
    }

    /** append(C)V */
    public static void append(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    i0 = 16;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).unshare(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).expand(i0);
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i2;
                    ((char[]) o0)[i1] = (char) arg1;
                    return;
            }
        }
    }

    /** append(Ljava/lang/String;II)V */
    public static void append$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).unshare(arg3);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i1 = i1 - i2;
                    if (i1 < arg3) { block = 4; continue; }
                case 3:
                    i1 = arg2 + arg3;
                    ((api.java.lang.String) arg1).getChars(arg2, i1, o0, i2);
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    iA1 = iA1 + arg3;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = iA1;
                    return;
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    i3 = arg2 + i1;
                    ((api.java.lang.String) arg1).getChars(arg2, i3, o0, i2);
                    arg3 = arg3 - i1;
                    arg2 = i3;
                case 6:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).expand(arg3);
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = api.java.lang.Math.min(i0, arg3);
                    i1 = arg2 + i0;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i3 = 0;
                    o3 = null;
                    ((api.java.lang.String) arg1).getChars(arg2, i1, o2, i3);
                    arg2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    arg2 = arg2 + i0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = arg2;
                    arg3 = arg3 - i0;
                    if (arg3 > 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    arg2 = i1;
                    block = 6; continue;
            }
        }
    }

    /** append([CII)V */
    public static void append$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).unshare(arg3);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i1 = i1 - i2;
                    if (i1 < arg3) { block = 4; continue; }
                case 3:
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i2, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    iA1 = iA1 + arg3;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = iA1;
                    return;
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i2, i1);
                    arg2 = arg2 + i1;
                    arg3 = arg3 - i1;
                case 6:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).expand(arg3);
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = api.java.lang.Math.min(i0, arg3);
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(arg1, arg2, o1, i2, i0);
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i1 = i1 + i0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i1;
                    arg2 = arg2 + i0;
                    arg3 = arg3 - i0;
                    if (arg3 > 0) { block = 6; continue; }
                case 7:
                    return;
            }
        }
    }

    /** contentsAsArray()[C */
    public static Object contentsAsArray(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).resultArray();
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** contentsAsDecimal()Ljava/math/BigDecimal; */
    public static Object contentsAsDecimal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.NumberInput.parseBigDecimal$2(o0);
                    return o0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    o0 = api.com.fasterxml.jackson.core.io.NumberInput.parseBigDecimal(o1, i0, i2);
                    return o0;
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize;
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    o0 = api.com.fasterxml.jackson.core.io.NumberInput.parseBigDecimal(o0, i1, i2);
                    return o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).contentsAsArray();
                    o0 = api.com.fasterxml.jackson.core.io.NumberInput.parseBigDecimal$2(o0);
                    return o0;
            }
        }
    }

    /** contentsAsDouble()D */
    public static double contentsAsDouble(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).contentsAsString();
        l0 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseDouble(o0));
        return Double.longBitsToDouble(l0);
    }

    /** contentsAsInt(Z)I */
    public static int contentsAsInt(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    i1 = 1;
                    if (i0 < 0) { block = 5; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    if (o2 == null) { block = 5; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + i1;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    arg1 = arg1 - i1;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(o2, i0, arg1);
                    arg1 = -arg1;
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(o2, i0, arg1);
                    return arg1;
                case 5:
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i0 = i0 - i1;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(oA1, i1, i0);
                    arg1 = -arg1;
                    return arg1;
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(oA1, i0, i1);
                    return arg1;
            }
        }
    }

    /** contentsAsLong(Z)J */
    public static long contentsAsLong(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    i1 = 1;
                    if (i0 < 0) { block = 5; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    if (o2 == null) { block = 5; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + i1;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    arg1 = arg1 - i1;
                    l0 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(o2, i0, arg1);
                    l0 = -l0;
                    return l0;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    l0 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(o2, i0, arg1);
                    return l0;
                case 5:
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i0 = i0 - i1;
                    l0 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(oA1, i1, i0);
                    l0 = -l0;
                    return l0;
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    l0 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(oA1, i0, i1);
                    return l0;
            }
        }
    }

    /** contentsAsString()Ljava/lang/String; */
    public static Object contentsAsString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    if (o0 != null) { block = 17; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) o1).$init(o0);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o1;
                    block = 17; continue;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    o1 = "";
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    i3 = 1;
                    if (i2 >= i3) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o1;
                    return o1;
                case 6:
                    o1 = api.java.lang.String.$allocate();
                    o3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    ((api.java.lang.String) o1).$init(o3, i0, i2);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o1;
                    block = 17; continue;
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize;
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i3 = 0;
                    o3 = null;
                    if (i0 != 0) { block = 12; continue; }
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = api.java.lang.String.$allocate();
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    ((api.java.lang.String) o1).$init(o0, i3, i2);
                case 11:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o1;
                    block = 17; continue;
                case 12:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i0 = i0 + i2;
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = i3;
                case 14:
                    if (i2 >= i0) { block = 16; continue; }
                case 15:
                    o4 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    o4 = ((api.java.util.ArrayList) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, char[].class);
                    i5 = java.lang.reflect.Array.getLength(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(o4, i3, i5);
                    i2 = i2 + 1;
                    block = 14; continue;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    ((api.java.lang.StringBuilder) o1).append$2(o0, i3, i2);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    return o0;
            }
        }
    }

    /** contentsToWriter(Ljava/io/Writer;)I */
    public static int contentsToWriter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.io.Writer) arg1).write$2(o0);
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.io.Writer) arg1).write(o0);
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    iA1 = ((api.java.lang.String) arg1).length();
                    return iA1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 8; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    ((api.java.io.Writer) arg1).write(o2, i0, i1);
                case 7:
                    return i1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = i1;
                    i3 = i2;
                case 10:
                    if (i2 >= i0) { block = 13; continue; }
                case 11:
                    o4 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    o4 = ((api.java.util.ArrayList) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, char[].class);
                    i5 = java.lang.reflect.Array.getLength(o4);
                    ((api.java.io.Writer) arg1).write(o4, i1, i5);
                    i3 = i3 + i5;
                    i2 = i2 + 1;
                    block = 10; continue;
                case 12:
                    i3 = i1;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    if (i0 <= 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    ((api.java.io.Writer) arg1).write(o2, i1, i0);
                    i3 = i3 + i0;
                case 15:
                    return i3;
            }
        }
    }

    /** emptyAndGetCurrentSegment()[C */
    public static Object emptyAndGetCurrentSegment(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = o1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o1;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).buf(i0);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o1;
                case 4:
                    return o1;
            }
        }
    }

    /** ensureNotShared()V */
    public static void ensureNotShared(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    i0 = 16;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).unshare(i0);
                case 2:
                    return;
            }
        }
    }

    /** expandCurrentSegment()[C */
    public static Object expandCurrentSegment(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = i1 >> 1;
                    i2 = i2 + i1;
                    i3 = 0x10000;
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    i2 = i1 >> 2;
                    i2 = i2 + i1;
                case 2:
                    o0 = api.java.util.Arrays.copyOf$7(o0, i2);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o0;
                    return o0;
            }
        }
    }

    /** expandCurrentSegment(I)[C */
    public static Object expandCurrentSegment$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 < arg1) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    oA1 = api.java.util.Arrays.copyOf$7(o0, arg1);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = oA1;
                    return oA1;
            }
        }
    }

    /** finishCurrentSegment()[C */
    public static Object finishCurrentSegment(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments = o0;
                case 2:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments = i0;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segments;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    ((api.java.util.ArrayList) o0).add(o1);
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize;
                    i1 = i1 + i0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize = i1;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i1;
                    i1 = i0 >> 1;
                    i0 = i0 + i1;
                    i1 = 500;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    i0 = i1;
                    block = 6; continue;
                case 4:
                    i1 = 0x10000;
                    if (i0 <= i1) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).carr(i0);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o0;
                    return o0;
            }
        }
    }

    /** getBufferWithoutReset()[C */
    public static Object getBufferWithoutReset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
        return o0;
    }

    /** getCurrentSegment()[C */
    public static Object getCurrentSegment(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    i1 = 1;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).unshare(i1);
                    block = 6; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).buf(i0);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o0;
                    block = 6; continue;
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i2 < i0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).expand(i1);
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    return o0;
            }
        }
    }

    /** getCurrentSegmentSize()I */
    public static int getCurrentSegmentSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
        return i0;
    }

    /** getTextBuffer()[C */
    public static Object getTextBuffer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer;
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.lang.String) o0).toCharArray();
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    return o0;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.com.fasterxml.jackson.core.util.TextBuffer.NO_CHARS;
                case 9:
                    return o0;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).contentsAsArray();
                    return o0;
            }
        }
    }

    /** getTextOffset()I */
    public static int getTextOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasTextAsCharacters()Z */
    public static int hasTextAsCharacters(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    i1 = 1;
                    if (i0 >= 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 5:
                    return i1;
            }
        }
    }

    /** releaseBuffers()V */
    public static void releaseBuffers(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._allocator;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o0;
                    i0 = 2;
                    ((api.com.fasterxml.jackson.core.util.BufferRecycler) o1).releaseCharBuffer(i0, o2);
                case 5:
                    return;
            }
        }
    }

    /** resetWith(C)V */
    public static void resetWith(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o1;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                    block = 4; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).buf(i2);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o1;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    ((char[]) o1)[i0] = (char) arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize = i2;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i2;
                    return;
            }
        }
    }

    /** resetWithCopy(Ljava/lang/String;II)V */
    public static void resetWithCopy(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = o0;
                    i1 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i1;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                    block = 4; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).buf(arg3);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o0;
                case 4:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).append(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** resetWithCopy([CII)V */
    public static void resetWithCopy$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = o0;
                    i1 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i1;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                    block = 4; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).buf(arg3);
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment = o0;
                case 4:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).append$2(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** resetWithEmpty()V */
    public static void resetWithEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                case 2:
                    return;
            }
        }
    }

    /** resetWithShared([CII)V */
    public static void resetWithShared(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = arg2;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = arg3;
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                case 2:
                    return;
            }
        }
    }

    /** resetWithString(Ljava/lang/String;)V */
    public static void resetWithString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputBuffer = o0;
                    i1 = -1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart = i1;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen = i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray = o0;
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._hasSegments;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self).clearSegments();
                case 2:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = i1;
                    return;
            }
        }
    }

    /** setCurrentAndReturn(I)Ljava/lang/String; */
    public static Object setCurrentAndReturn(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = arg1;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).contentsAsString();
                    return oA1;
                case 2:
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = "";
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.String.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSegment;
                    i2 = 0;
                    o2 = null;
                    ((api.java.lang.String) o0).$init(o1, i2, arg1);
                    oA1 = o0;
                case 5:
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString = oA1;
                    return oA1;
            }
        }
    }

    /** setCurrentLength(I)V */
    public static void setCurrentLength(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize = arg1;
        return;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputStart;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._inputLen;
                    return i0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultArray;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    return i0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._resultString;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.java.lang.String) o0).length();
                    return i0;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._segmentSize;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self)._currentSize;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) self).contentsAsString();
        return o0;
    }
}
