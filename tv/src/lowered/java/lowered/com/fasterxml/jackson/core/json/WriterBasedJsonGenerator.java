package lowered.com.fasterxml.jackson.core.json;

/** WriterBasedJsonGenerator.java (com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) */
public final class WriterBasedJsonGenerator {
    /** [C */
    public static char[] HEX_CHARS;
    public static final int SHORT_WRITE = 32;
    /** [C */
    public char[] _copyBuffer;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public Object _currentEscape;
    /** [C */
    public char[] _entityBuffer;
    /** [C */
    public char[] _outputBuffer;
    public int _outputEnd;
    public int _outputHead;
    public int _outputTail;
    public char _quoteChar;
    /** Ljava/io/Writer; */
    public Object _writer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.copyHexChars();
        api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/ObjectCodec;Ljava/io/Writer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0;
        i5 = 34;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o0).$init(o1, i2, o3, o4, i5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/ObjectCodec;Ljava/io/Writer;C)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self).$init(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer = arg4;
                    arg1 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).allocConcatBuffer();
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer = arg1;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd = iA1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar = arg5;
                    iA1 = 34;
                    if (arg5 == iA1) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes(arg5);
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes = arg1;
                case 2:
                    return;
            }
        }
    }

    /** _allocateCopyBuffer()[C */
    public static Object _allocateCopyBuffer(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._copyBuffer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    i1 = 2000;
                    o0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).allocNameCopyBuffer(i1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._copyBuffer = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._copyBuffer;
                    return o0;
            }
        }
    }

    /** _allocateEntityBuffer()[C */
    public static Object _allocateEntityBuffer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = 14;
        o0 = new char[i0];
        i1 = 0;
        o1 = null;
        i2 = 92;
        ((char[]) o0)[i1] = (char) i2;
        i1 = 2;
        ((char[]) o0)[i1] = (char) i2;
        i1 = 3;
        i3 = 117;
        ((char[]) o0)[i1] = (char) i3;
        i1 = 4;
        i4 = 48;
        ((char[]) o0)[i1] = (char) i4;
        i1 = 5;
        ((char[]) o0)[i1] = (char) i4;
        i1 = 8;
        ((char[]) o0)[i1] = (char) i2;
        i1 = 9;
        ((char[]) o0)[i1] = (char) i3;
        ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._entityBuffer = o0;
        return o0;
    }

    /** _appendCharacterEscape(CI)V */
    public static void _appendCharacterEscape(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 92;
                    if (arg2 < 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg1 = arg1 + 2;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((char[]) oA1)[i1] = (char) i0;
                    i1 = i1 + 2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    arg2 = (char) arg2;
                    ((char[]) oA1)[i2] = (char) arg2;
                    return;
                case 4:
                    i1 = -2;
                    if (arg2 == i1) { block = 11; continue; }
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = arg2 + 5;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (arg2 < i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i2 = arg2 + 1;
                    ((char[]) o1)[arg2] = (char) i0;
                    i0 = arg2 + 2;
                    i3 = 117;
                    ((char[]) o1)[i2] = (char) i3;
                    i2 = 255;
                    if (arg1 <= i2) { block = 9; continue; }
                case 8:
                    i2 = arg1 >> 8;
                    i3 = i2 & 255;
                    i4 = arg2 + 3;
                    o5 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i3 = i3 >> 4;
                    i3 = ((char[]) o5)[i3];
                    ((char[]) o1)[i0] = (char) i3;
                    arg2 = arg2 + 4;
                    i0 = i2 & 15;
                    i0 = ((char[]) o5)[i0];
                    ((char[]) o1)[i4] = (char) i0;
                    arg1 = arg1 & 255;
                    arg1 = (char) arg1;
                    block = 10; continue;
                case 9:
                    i2 = arg2 + 3;
                    i3 = 48;
                    ((char[]) o1)[i0] = (char) i3;
                    arg2 = arg2 + 4;
                    ((char[]) o1)[i2] = (char) i3;
                case 10:
                    i0 = arg2 + 1;
                    o2 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i3 = arg1 >> 4;
                    i3 = ((char[]) o2)[i3];
                    ((char[]) o1)[arg2] = (char) i3;
                    arg2 = arg2 + 2;
                    arg1 = arg1 & 15;
                    arg1 = ((char[]) o2)[arg1];
                    ((char[]) o1)[i0] = (char) arg1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg2;
                    return;
                case 11:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape;
                    if (oA2 != null) { block = 13; continue; }
                case 12:
                    oA2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    oA1 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) oA2).getEscapeSequence(arg1);
                    oA1 = ((api.com.fasterxml.jackson.core.SerializableString) oA1).getValue();
                    block = 14; continue;
                case 13:
                    oA1 = ((api.com.fasterxml.jackson.core.SerializableString) oA2).getValue();
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape = oA2;
                case 14:
                    arg2 = ((api.java.lang.String) oA1).length();
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + arg2;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 17; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (arg2 <= i0) { block = 17; continue; }
                case 16:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) oA2).write(oA1);
                    return;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = 0;
                    o2 = null;
                    ((api.java.lang.String) oA1).getChars(i2, arg2, o0, i1);
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg1 = arg1 + arg2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg1;
                    return;
            }
        }
    }

    /** _prependOrWriteCharacterEscape([CIICI)I */
    public static int _prependOrWriteCharacterEscape(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, oA3 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 92;
                    if (arg5 < 0) { block = 8; continue; }
                case 1:
                    arg4 = 1;
                    if (arg2 <= arg4) { block = 4; continue; }
                case 2:
                    if (arg2 >= arg3) { block = 4; continue; }
                case 3:
                    arg3 = arg2 + -2;
                    ((char[]) arg1)[arg3] = (char) i2;
                    arg2 = arg2 + -1;
                    arg4 = (char) arg5;
                    ((char[]) arg1)[arg2] = (char) arg4;
                    arg2 = arg3;
                    block = 7; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._entityBuffer;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._allocateEntityBuffer();
                case 6:
                    arg3 = (char) arg5;
                    ((char[]) arg1)[arg4] = (char) arg3;
                    oA3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) oA3).write(arg1, i1, i0);
                case 7:
                    return arg2;
                case 8:
                    i3 = -2;
                    if (arg5 == i3) { block = 21; continue; }
                case 9:
                    arg5 = 5;
                    i1 = 255;
                    if (arg2 <= arg5) { block = 15; continue; }
                case 10:
                    if (arg2 >= arg3) { block = 15; continue; }
                case 11:
                    arg3 = arg2 + -6;
                    arg5 = arg2 + -5;
                    ((char[]) arg1)[arg3] = (char) i2;
                    arg3 = arg2 + -4;
                    i0 = 117;
                    ((char[]) arg1)[arg5] = (char) i0;
                    if (arg4 <= i1) { block = 13; continue; }
                case 12:
                    arg5 = arg4 >> 8;
                    i0 = arg5 & 255;
                    i1 = arg2 + -3;
                    o2 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i0 = i0 >> 4;
                    i0 = ((char[]) o2)[i0];
                    ((char[]) arg1)[arg3] = (char) i0;
                    arg2 = arg2 + -2;
                    arg3 = arg5 & 15;
                    arg3 = ((char[]) o2)[arg3];
                    ((char[]) arg1)[i1] = (char) arg3;
                    arg3 = arg4 & 255;
                    arg4 = (char) arg3;
                    block = 14; continue;
                case 13:
                    arg5 = arg2 + -3;
                    i0 = 48;
                    ((char[]) arg1)[arg3] = (char) i0;
                    arg2 = arg2 + -2;
                    ((char[]) arg1)[arg5] = (char) i0;
                case 14:
                    arg3 = arg2 + 1;
                    oA5 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i0 = arg4 >> 4;
                    i0 = ((char[]) oA5)[i0];
                    ((char[]) arg1)[arg2] = (char) i0;
                    arg4 = arg4 & 15;
                    arg4 = ((char[]) oA5)[arg4];
                    ((char[]) arg1)[arg3] = (char) arg4;
                    arg2 = arg2 + -4;
                    block = 20; continue;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._entityBuffer;
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._allocateEntityBuffer();
                case 17:
                    arg3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = arg3;
                    arg3 = 6;
                    if (arg4 <= i1) { block = 19; continue; }
                case 18:
                    arg5 = arg4 >> 8;
                    i0 = arg5 & 255;
                    i1 = arg4 & 255;
                    o2 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i0 = i0 >> 4;
                    i0 = ((char[]) o2)[i0];
                    i3 = 10;
                    ((char[]) arg1)[i3] = (char) i0;
                    arg5 = arg5 & 15;
                    arg5 = ((char[]) o2)[arg5];
                    i0 = 11;
                    ((char[]) arg1)[i0] = (char) arg5;
                    arg5 = i1 >> 4;
                    arg5 = ((char[]) o2)[arg5];
                    i0 = 12;
                    ((char[]) arg1)[i0] = (char) arg5;
                    arg4 = arg4 & 15;
                    arg4 = ((char[]) o2)[arg4];
                    arg5 = 13;
                    ((char[]) arg1)[arg5] = (char) arg4;
                    oA4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    arg5 = 8;
                    ((api.java.io.Writer) oA4).write(arg1, arg5, arg3);
                    block = 20; continue;
                case 19:
                    oA5 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i1 = arg4 >> 4;
                    i1 = ((char[]) oA5)[i1];
                    ((char[]) arg1)[arg3] = (char) i1;
                    arg4 = arg4 & 15;
                    arg4 = ((char[]) oA5)[arg4];
                    arg5 = 7;
                    ((char[]) arg1)[arg5] = (char) arg4;
                    oA4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) oA4).write(arg1, i0, arg3);
                case 20:
                    return arg2;
                case 21:
                    oA5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape;
                    if (oA5 != null) { block = 23; continue; }
                case 22:
                    oA5 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    oA4 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) oA5).getEscapeSequence(arg4);
                    oA4 = ((api.com.fasterxml.jackson.core.SerializableString) oA4).getValue();
                    block = 24; continue;
                case 23:
                    oA4 = ((api.com.fasterxml.jackson.core.SerializableString) oA5).getValue();
                    arg5 = 0;
                    oA5 = null;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape = oA5;
                case 24:
                    arg5 = ((api.java.lang.String) oA4).length();
                    if (arg2 < arg5) { block = 27; continue; }
                case 25:
                    if (arg2 >= arg3) { block = 27; continue; }
                case 26:
                    arg2 = arg2 - arg5;
                    ((api.java.lang.String) oA4).getChars(i1, arg5, arg1, arg2);
                    block = 28; continue;
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) arg1).write(oA4);
                case 28:
                    return arg2;
            }
        }
    }

    /** _prependOrWriteCharacterEscape(CI)V */
    public static void _prependOrWriteCharacterEscape$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 92;
                    i2 = 2;
                    if (arg2 < 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i3 = 1;
                    if (arg1 < i2) { block = 3; continue; }
                case 2:
                    i0 = arg1 + -2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i0;
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg1 = arg1 - i3;
                    ((char[]) o2)[i0] = (char) i1;
                    arg2 = (char) arg2;
                    ((char[]) o2)[arg1] = (char) arg2;
                    return;
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._entityBuffer;
                    if (oA1 != null) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._allocateEntityBuffer();
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i1;
                    arg2 = (char) arg2;
                    ((char[]) oA1)[i3] = (char) arg2;
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) oA2).write(oA1, i0, i2);
                    return;
                case 6:
                    i3 = -2;
                    if (arg2 == i3) { block = 18; continue; }
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = 6;
                    i3 = 255;
                    if (arg2 < i0) { block = 12; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i4 = arg2 + -6;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i4;
                    ((char[]) o0)[i4] = (char) i1;
                    i1 = arg2 + -5;
                    i4 = 117;
                    ((char[]) o0)[i1] = (char) i4;
                    if (arg1 <= i3) { block = 10; continue; }
                case 9:
                    i1 = arg1 >> 8;
                    i3 = i1 & 255;
                    i4 = arg2 + -4;
                    o5 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i3 = i3 >> 4;
                    i3 = ((char[]) o5)[i3];
                    ((char[]) o0)[i4] = (char) i3;
                    arg2 = arg2 + -3;
                    i1 = i1 & 15;
                    i1 = ((char[]) o5)[i1];
                    ((char[]) o0)[arg2] = (char) i1;
                    arg1 = arg1 & 255;
                    arg1 = (char) arg1;
                    block = 11; continue;
                case 10:
                    i1 = arg2 + -4;
                    i3 = 48;
                    ((char[]) o0)[i1] = (char) i3;
                    arg2 = arg2 + -3;
                    ((char[]) o0)[arg2] = (char) i3;
                case 11:
                    i1 = arg2 + 1;
                    o3 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i4 = arg1 >> 4;
                    i4 = ((char[]) o3)[i4];
                    ((char[]) o0)[i1] = (char) i4;
                    arg2 = arg2 + i2;
                    arg1 = arg1 & 15;
                    arg1 = ((char[]) o3)[arg1];
                    ((char[]) o0)[arg2] = (char) arg1;
                    return;
                case 12:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._entityBuffer;
                    if (oA2 != null) { block = 14; continue; }
                case 13:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._allocateEntityBuffer();
                case 14:
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i1;
                    if (arg1 <= i3) { block = 16; continue; }
                case 15:
                    i1 = arg1 >> 8;
                    i2 = i1 & 255;
                    i3 = arg1 & 255;
                    o4 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i2 = i2 >> 4;
                    i2 = ((char[]) o4)[i2];
                    i5 = 10;
                    ((char[]) oA2)[i5] = (char) i2;
                    i1 = i1 & 15;
                    i1 = ((char[]) o4)[i1];
                    i2 = 11;
                    ((char[]) oA2)[i2] = (char) i1;
                    i1 = i3 >> 4;
                    i1 = ((char[]) o4)[i1];
                    i2 = 12;
                    ((char[]) oA2)[i2] = (char) i1;
                    arg1 = arg1 & 15;
                    arg1 = ((char[]) o4)[arg1];
                    i1 = 13;
                    ((char[]) oA2)[i1] = (char) arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    i1 = 8;
                    ((api.java.io.Writer) oA1).write(oA2, i1, i0);
                    block = 17; continue;
                case 16:
                    o1 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.HEX_CHARS;
                    i3 = arg1 >> 4;
                    i3 = ((char[]) o1)[i3];
                    ((char[]) oA2)[i0] = (char) i3;
                    arg1 = arg1 & 15;
                    arg1 = ((char[]) o1)[arg1];
                    i1 = 7;
                    ((char[]) oA2)[i1] = (char) arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) oA1).write(oA2, i2, i0);
                case 17:
                    return;
                case 18:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape;
                    if (oA2 != null) { block = 20; continue; }
                case 19:
                    oA2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    oA1 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) oA2).getEscapeSequence(arg1);
                    oA1 = ((api.com.fasterxml.jackson.core.SerializableString) oA1).getValue();
                    block = 21; continue;
                case 20:
                    oA1 = ((api.com.fasterxml.jackson.core.SerializableString) oA2).getValue();
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape = oA2;
                case 21:
                    arg2 = ((api.java.lang.String) oA1).length();
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    if (i1 < arg2) { block = 23; continue; }
                case 22:
                    i1 = i1 - arg2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i1;
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    ((api.java.lang.String) oA1).getChars(i0, arg2, o2, i1);
                    return;
                case 23:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i1;
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) oA2).write(oA1);
                    return;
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

    /** _writeFieldNameTail(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void _writeFieldNameTail(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedChars();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1, i1, i0);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[i0] = (char) i1;
                    return;
            }
        }
    }

    /** _writeLongString(Ljava/lang/String;)V */
    public static void _writeLongString(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i4 = i2 + i3;
                    if (i4 <= i0) { block = 3; continue; }
                case 2:
                    i3 = i0 - i2;
                case 3:
                    i4 = i2 + i3;
                    o5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    ((api.java.lang.String) arg1).getChars(i2, i4, o5, i1);
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeSegmentCustom(i3);
                    block = 8; continue;
                case 5:
                    i2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeSegmentASCII(i3, i2);
                    block = 8; continue;
                case 7:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeSegment(i3);
                case 8:
                    if (i4 < i0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    i2 = i4;
                    block = 1; continue;
            }
        }
    }

    /** _writeNull()V */
    public static void _writeNull(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 4;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i2 = 110;
                    ((char[]) o1)[i0] = (char) i2;
                    i2 = i0 + 1;
                    i3 = 117;
                    ((char[]) o1)[i2] = (char) i3;
                    i2 = i0 + 2;
                    i3 = 108;
                    ((char[]) o1)[i2] = (char) i3;
                    i2 = i0 + 3;
                    ((char[]) o1)[i2] = (char) i3;
                    i0 = i0 + 4;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 13;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i3;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt$2(arg1, o0, i2);
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[arg1] = (char) i1;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 23;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i3;
                    iA1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputLong$2(arg1, o0, i2);
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = iA1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) oA2)[iA1] = (char) i0;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[i0] = (char) i1;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1, arg2, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg3 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[arg2] = (char) arg3;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 8;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i3;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt$2(arg1, o0, i2);
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[arg1] = (char) i1;
                    return;
            }
        }
    }

    /** _writeSegment(I)V */
    public static void _writeSegment(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= arg1) { block = 10; continue; }
                case 2:
                    o4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i9 = ((char[]) o4)[i2];
                    if (i9 >= i1) { block = 5; continue; }
                case 3:
                    i5 = ((int[]) o0)[i9];
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    if (i2 < arg1) { block = 2; continue; }
                case 6:
                    i5 = i2 - i3;
                    if (i5 <= 0) { block = 9; continue; }
                case 7:
                    o6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o6).write(o4, i3, i5);
                    if (i2 < arg1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i2 = i2 + 1;
                    o6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i10 = ((int[]) o0)[i9];
                    o5 = self;
                    i7 = i2;
                    i8 = arg1;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o5)._prependOrWriteCharacterEscape(o6, i7, i8, i9, i10);
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** _writeSegmentASCII(II)V */
    public static void _writeSegmentASCII(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = arg2 + 1;
                    i1 = api.java.lang.Math.min(i1, i2);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    if (i2 >= arg1) { block = 12; continue; }
                case 2:
                    o5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i10 = ((char[]) o5)[i2];
                    if (i10 >= i1) { block = 5; continue; }
                case 3:
                    i4 = ((int[]) o0)[i10];
                    if (i4 == 0) { block = 7; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    if (i10 <= arg2) { block = 7; continue; }
                case 6:
                    i4 = -1;
                    block = 8; continue;
                case 7:
                    i2 = i2 + 1;
                    if (i2 < arg1) { block = 2; continue; }
                case 8:
                    i6 = i2 - i3;
                    if (i6 <= 0) { block = 11; continue; }
                case 9:
                    o7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o7).write(o5, i3, i6);
                    if (i2 < arg1) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i2 = i2 + 1;
                    o7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    o6 = self;
                    i8 = i2;
                    i9 = arg1;
                    i11 = i4;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._prependOrWriteCharacterEscape(o7, i8, i9, i10, i11);
                    block = 1; continue;
                case 12:
                    return;
            }
        }
    }

    /** _writeSegmentCustom(I)V */
    public static void _writeSegmentCustom(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    i2 = 1;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i1 = 65535;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = i1 + 1;
                    i2 = api.java.lang.Math.min(i2, i3);
                    o3 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                    i6 = i5;
                case 3:
                    if (i4 >= arg1) { block = 16; continue; }
                case 4:
                    o7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i12 = ((char[]) o7)[i4];
                    if (i12 >= i2) { block = 7; continue; }
                case 5:
                    i6 = ((int[]) o0)[i12];
                    if (i6 == 0) { block = 11; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    if (i12 <= i1) { block = 9; continue; }
                case 8:
                    i6 = -1;
                    block = 12; continue;
                case 9:
                    o7 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) o3).getEscapeSequence(i12);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape = o7;
                    if (o7 == null) { block = 11; continue; }
                case 10:
                    i6 = -2;
                    block = 12; continue;
                case 11:
                    i4 = i4 + 1;
                    if (i4 < arg1) { block = 4; continue; }
                case 12:
                    i7 = i4 - i5;
                    if (i7 <= 0) { block = 15; continue; }
                case 13:
                    o8 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    o9 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    ((api.java.io.Writer) o8).write(o9, i5, i7);
                    if (i4 < arg1) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i4 = i4 + 1;
                    o9 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    o8 = self;
                    i10 = i4;
                    i11 = arg1;
                    i13 = i6;
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o8)._prependOrWriteCharacterEscape(o9, i10, i11, i12, i13);
                    block = 3; continue;
                case 16:
                    return;
            }
        }
    }

    /** _writeString(Ljava/lang/String;)V */
    public static void _writeString(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeLongString(arg1);
                    return;
                case 2:
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i2 + i0;
                    if (i2 <= i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i3 = 0;
                    o3 = null;
                    ((api.java.lang.String) arg1).getChars(i3, i0, o1, i2);
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeStringCustom(i0);
                    block = 9; continue;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeStringASCII(i0, iA1);
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString2(i0);
                case 9:
                    return;
            }
        }
    }

    /** _writeString([CII)V */
    public static void _writeString$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeStringCustom(arg1, arg2, arg3);
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeStringASCII(arg1, arg2, arg3, i0);
                    return;
                case 4:
                    arg3 = arg3 + arg2;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 5:
                    if (arg2 >= arg3) { block = 20; continue; }
                case 6:
                    i2 = arg2;
                case 7:
                    i3 = ((char[]) arg1)[i2];
                    if (i3 >= i1) { block = 10; continue; }
                case 8:
                    i3 = ((int[]) o0)[i3];
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i2 = i2 + 1;
                    if (i2 < arg3) { block = 7; continue; }
                case 11:
                    i3 = i2 - arg2;
                    i4 = 32;
                    if (i3 >= i4) { block = 16; continue; }
                case 12:
                    i4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i4 = i4 + i3;
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i4 <= i5) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 14:
                    if (i3 <= 0) { block = 17; continue; }
                case 15:
                    o4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, arg2, o4, i5, i3);
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = arg2 + i3;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg2;
                    block = 17; continue;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    o4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o4).write(arg1, arg2, i3);
                case 17:
                    if (i2 < arg3) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    arg2 = i2 + 1;
                    i2 = ((char[]) arg1)[i2];
                    i3 = ((int[]) o0)[i2];
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._appendCharacterEscape(i2, i3);
                    block = 5; continue;
                case 20:
                    return;
            }
        }
    }

    /** _writeString2(I)V */
    public static void _writeString2(Object self, int arg1) throws Throwable {
        Object o2 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = java.lang.reflect.Array.getLength(oA1);
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i4 = ((char[]) o2)[i3];
                    if (i4 >= i1) { block = 7; continue; }
                case 3:
                    i4 = ((int[]) oA1)[i4];
                    if (i4 == 0) { block = 7; continue; }
                case 4:
                    i4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead;
                    i3 = i3 - i4;
                    if (i3 <= 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o5).write(o2, i4, i3);
                case 6:
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i4;
                    i2 = ((char[]) o2)[i3];
                    i3 = ((int[]) oA1)[i2];
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._prependOrWriteCharacterEscape(i2, i3);
                    block = 1; continue;
                case 7:
                    i3 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i3;
                    if (i3 < i0) { block = 2; continue; }
                case 8:
                    return;
            }
        }
    }

    /** _writeString2(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void _writeString2$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedChars();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 32;
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i1 - i3;
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, i2, o1, i3, i0);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o1).write(arg1, i2, i0);
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[i0] = (char) i1;
                    return;
            }
        }
    }

    /** _writeStringASCII(II)V */
    public static void _writeStringASCII(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = java.lang.reflect.Array.getLength(oA1);
                    i2 = arg2 + 1;
                    i1 = api.java.lang.Math.min(i1, i2);
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    if (i2 >= i0) { block = 11; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i4 = ((char[]) o2)[i3];
                    if (i4 >= i1) { block = 5; continue; }
                case 3:
                    i5 = ((int[]) oA1)[i4];
                    if (i5 == 0) { block = 10; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    if (i4 <= arg2) { block = 10; continue; }
                case 6:
                    i5 = -1;
                case 7:
                    i6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead;
                    i3 = i3 - i6;
                    if (i3 <= 0) { block = 9; continue; }
                case 8:
                    o7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o7).write(o2, i6, i3);
                case 9:
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._prependOrWriteCharacterEscape(i4, i5);
                    block = 1; continue;
                case 10:
                    i3 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i3;
                    if (i3 < i0) { block = 2; continue; }
                case 11:
                    return;
            }
        }
    }

    /** _writeStringASCII([CIII)V */
    public static void _writeStringASCII$2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 + arg2;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = arg4 + 1;
                    i1 = api.java.lang.Math.min(i1, i2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (arg2 >= arg3) { block = 18; continue; }
                case 2:
                    i3 = arg2;
                case 3:
                    i4 = ((char[]) arg1)[i3];
                    if (i4 >= i1) { block = 6; continue; }
                case 4:
                    i2 = ((int[]) o0)[i4];
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    if (i4 <= arg4) { block = 8; continue; }
                case 7:
                    i2 = -1;
                    block = 9; continue;
                case 8:
                    i3 = i3 + 1;
                    if (i3 < arg3) { block = 3; continue; }
                case 9:
                    i5 = i3 - arg2;
                    i6 = 32;
                    if (i5 >= i6) { block = 14; continue; }
                case 10:
                    i6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i6 = i6 + i5;
                    i7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i6 <= i7) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 12:
                    if (i5 <= 0) { block = 15; continue; }
                case 13:
                    o6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, arg2, o6, i7, i5);
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = arg2 + i5;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg2;
                    block = 15; continue;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    o6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o6).write(arg1, arg2, i5);
                case 15:
                    if (i3 < arg3) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    arg2 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._appendCharacterEscape(i4, i2);
                    block = 1; continue;
                case 18:
                    return;
            }
        }
    }

    /** _writeStringCustom(I)V */
    public static void _writeStringCustom(Object self, int arg1) throws Throwable {
        Object o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    i2 = 1;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i1 = 65535;
                case 2:
                    i3 = java.lang.reflect.Array.getLength(oA1);
                    i4 = i1 + 1;
                    i3 = api.java.lang.Math.min(i3, i4);
                    o4 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                case 3:
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    if (i5 >= i0) { block = 15; continue; }
                case 4:
                    o5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i5 = ((char[]) o5)[i6];
                    if (i5 >= i3) { block = 7; continue; }
                case 5:
                    i6 = ((int[]) oA1)[i5];
                    if (i6 == 0) { block = 14; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    if (i5 <= i1) { block = 9; continue; }
                case 8:
                    i6 = -1;
                    block = 11; continue;
                case 9:
                    o6 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) o4).getEscapeSequence(i5);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape = o6;
                    if (o6 == null) { block = 14; continue; }
                case 10:
                    i6 = -2;
                case 11:
                    i7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i8 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead;
                    i7 = i7 - i8;
                    if (i7 <= 0) { block = 13; continue; }
                case 12:
                    o9 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    o10 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    ((api.java.io.Writer) o9).write(o10, i8, i7);
                case 13:
                    i7 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i7 = i7 + i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i7;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._prependOrWriteCharacterEscape(i5, i6);
                    block = 3; continue;
                case 14:
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i5 = i5 + i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i5;
                    if (i5 < i0) { block = 4; continue; }
                case 15:
                    return;
            }
        }
    }

    /** _writeStringCustom([CII)V */
    public static void _writeStringCustom$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 + arg2;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._outputEscapes;
                    i1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._maximumNonEscapedChar;
                    i2 = 1;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i1 = 65535;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = i1 + 1;
                    i2 = api.java.lang.Math.min(i2, i3);
                    o3 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._characterEscapes;
                    i4 = 0;
                    o4 = null;
                case 3:
                    if (arg2 >= arg3) { block = 22; continue; }
                case 4:
                    i5 = arg2;
                case 5:
                    i6 = ((char[]) arg1)[i5];
                    if (i6 >= i2) { block = 8; continue; }
                case 6:
                    i4 = ((int[]) o0)[i6];
                    if (i4 == 0) { block = 12; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    if (i6 <= i1) { block = 10; continue; }
                case 9:
                    i4 = -1;
                    block = 13; continue;
                case 10:
                    o7 = ((api.com.fasterxml.jackson.core.io.CharacterEscapes) o3).getEscapeSequence(i6);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._currentEscape = o7;
                    if (o7 == null) { block = 12; continue; }
                case 11:
                    i4 = -2;
                    block = 13; continue;
                case 12:
                    i5 = i5 + 1;
                    if (i5 < arg3) { block = 5; continue; }
                case 13:
                    i7 = i5 - arg2;
                    i8 = 32;
                    if (i7 >= i8) { block = 18; continue; }
                case 14:
                    i8 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i8 = i8 + i7;
                    i9 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i8 <= i9) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 16:
                    if (i7 <= 0) { block = 19; continue; }
                case 17:
                    o8 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i9 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, arg2, o8, i9, i7);
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = arg2 + i7;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg2;
                    block = 19; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    o8 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o8).write(arg1, arg2, i7);
                case 19:
                    if (i5 < arg3) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    arg2 = i5 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._appendCharacterEscape(i6, i4);
                    block = 3; continue;
                case 22:
                    return;
            }
        }
    }

    /** writeRawLong(Ljava/lang/String;)V */
    public static void writeRawLong(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 - i1;
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i3 = 0;
                    o3 = null;
                    ((api.java.lang.String) arg1).getChars(i3, i0, o2, i1);
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i1 + i0;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 - i0;
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i1 <= i2) { block = 3; continue; }
                case 2:
                    i4 = i0 + i2;
                    o5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    ((api.java.lang.String) arg1).getChars(i0, i4, o5, i3);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i3;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    i1 = i1 - i2;
                    i0 = i4;
                    block = 1; continue;
                case 3:
                    i2 = i0 + i1;
                    o4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    ((api.java.lang.String) arg1).getChars(i0, i2, o4, i3);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i3;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    return;
            }
        }
    }

    /** _flushBuffer()V */
    public static void _flushBuffer(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead;
                    i0 = i0 - i1;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    o3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    ((api.java.io.Writer) o2).write(o3, i1, i0);
                case 2:
                    return;
            }
        }
    }

    /** _releaseBuffers()V */
    public static void _releaseBuffers(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer = o1;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o2).releaseConcatBuffer(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._copyBuffer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._copyBuffer = o1;
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseNameCopyBuffer(o0);
                case 4:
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
                    if (i0 == i1) { block = 12; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 11; continue; }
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
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1);
                case 10:
                    return;
                case 11:
                    iA1 = 58;
                    block = 13; continue;
                case 12:
                    iA1 = 44;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 15:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    ((char[]) o0)[i1] = (char) iA1;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputEnd;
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
                    i4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o0)._readMore(o1, o2, i3, i4, i5);
                    if (i4 >= i14) { block = 11; continue; }
                case 3:
                    if (i4 <= 0) { block = 10; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    if (i0 <= i9) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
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
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) o7).encodeBase64Partial$2(i0, i10, o1, i2);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail = i0;
                case 10:
                    return i13;
                case 11:
                    i0 = i4 + -3;
                    i1 = i0;
                    i3 = i11;
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    if (i0 <= i9) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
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
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) o7).encodeBase64Chunk$2(i0, o2, i5);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail = i0;
                    i12 = i12 + -1;
                    if (i12 > 0) { block = 1; continue; }
                case 15:
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputBuffer;
                    i5 = i0 + 1;
                    i12 = 92;
                    ((char[]) o2)[i0] = (char) i12;
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail = i0;
                    i0 = 110;
                    ((char[]) o2)[i5] = (char) i0;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputEnd;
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
                    i4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o0)._readMore(o1, o2, i3, i4, i5);
                    if (i4 >= i13) { block = 5; continue; }
                case 4:
                    i3 = i10;
                    block = 10; continue;
                case 5:
                    i0 = i4 + -3;
                    i1 = i0;
                    i3 = i10;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    if (i0 <= i8) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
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
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Chunk$2(i0, o2, i5);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail = i0;
                    i12 = i12 + -1;
                    if (i12 > 0) { block = 1; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputBuffer;
                    i5 = i0 + 1;
                    i12 = 92;
                    ((char[]) o2)[i0] = (char) i12;
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail = i0;
                    i0 = 110;
                    ((char[]) o2)[i5] = (char) i0;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o0)._readMore(o1, o2, i3, i4, i5);
                    if (i0 <= 0) { block = 18; continue; }
                case 12:
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    if (i1 <= i8) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Partial$2(i1, i9, o0, i2);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o6)._outputTail = i0;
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
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i1 = i1 + -6;
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    i3 = 2;
                case 1:
                    i2 = i2 >> i3;
                case 2:
                    if (arg3 > i0) { block = 7; continue; }
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    if (i4 <= i1) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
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
                    o5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i6 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Chunk$2(i4, o5, i6);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i4;
                    i2 = i2 + -1;
                    if (i2 > 0) { block = 2; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i5 = i4 + 1;
                    i6 = 92;
                    ((char[]) o2)[i4] = (char) i6;
                    i4 = i4 + 2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i4;
                    i4 = 110;
                    ((char[]) o2)[i5] = (char) i4;
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getMaxLineLength();
                    block = 1; continue;
                case 7:
                    arg4 = arg4 - arg3;
                    if (arg4 <= 0) { block = 13; continue; }
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    if (i0 <= i1) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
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
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).encodeBase64Partial$2(arg3, arg4, arg2, i0);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                case 13:
                    return;
            }
        }
    }

    /** _writeFieldName(Lcom/fasterxml/jackson/core/SerializableString;Z)V */
    public static void _writeFieldName(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writePPFieldName(arg1, arg2);
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = 44;
                    ((char[]) oA2)[i0] = (char) i1;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedChars();
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1, i0, arg2);
                    return;
                case 8:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) oA2)[i0] = (char) i2;
                    arg2 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendQuoted(oA2, i1);
                    if (arg2 >= 0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeFieldNameTail(arg1);
                    return;
                case 10:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + arg2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[arg2] = (char) i0;
                    return;
            }
        }
    }

    /** _writeFieldName(Ljava/lang/String;Z)V */
    public static void _writeFieldName$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writePPFieldName$2(arg1, arg2);
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = 44;
                    ((char[]) oA2)[i0] = (char) i1;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString(arg1);
                    return;
                case 8:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) oA2)[i0] = (char) i1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString(arg1);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[arg2] = (char) i0;
                    return;
            }
        }
    }

    /** _writePPFieldName(Lcom/fasterxml/jackson/core/SerializableString;Z)V */
    public static void _writePPFieldName(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) oA2).writeObjectEntrySeparator(self);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) oA2).beforeObjectEntries(self);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedChars();
                    arg2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1, i0, arg2);
                    block = 10; continue;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (arg2 < i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 7:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) oA2)[i1] = (char) i2;
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1, i0, arg2);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[arg2] = (char) i0;
                case 10:
                    return;
            }
        }
    }

    /** _writePPFieldName(Ljava/lang/String;Z)V */
    public static void _writePPFieldName$2(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) oA2).writeObjectEntrySeparator(self);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) oA2).beforeObjectEntries(self);
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._cfgUnqNames;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString(arg1);
                    block = 10; continue;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (arg2 < i0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 7:
                    oA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) oA2)[i0] = (char) i1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString(arg1);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[arg2] = (char) i0;
                case 10:
                    return;
            }
        }
    }

    /** canWriteFormattedNumbers()Z */
    public static int canWriteFormattedNumbers(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeEndArray();
                    block = 2; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeEndObject();
                    block = 2; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead = i0;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o0).flush();
                    block = 13; continue;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o0).close();
                case 13:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._releaseBuffers();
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.FLUSH_PASSED_TO_STREAM;
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o0).flush();
                case 3:
                    return;
            }
        }
    }

    /** getOutputBuffered()I */
    public static int getOutputBuffered(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
        i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputHead;
        i0 = i0 - i1;
        i1 = 0;
        o1 = null;
        i0 = api.java.lang.Math.max(i1, i0);
        return i0;
    }

    /** getOutputTarget()Ljava/lang/Object; */
    public static Object getOutputTarget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i2;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) self)._ioContext;
                    o0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).allocBase64Buffer();
                    if (arg3 >= 0) { block = 5; continue; }
                case 3:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeBinary(arg1, arg2, o0);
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
                        iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeBinary(arg1, arg2, o0, arg3);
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
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < iA2) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    iA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = iA2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[iA2] = (char) i0;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i2;
                    arg4 = arg4 + arg3;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeBinary(arg1, arg2, arg3, arg4);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < iA2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    iA2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg3 = iA2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[iA2] = (char) arg3;
                    return;
            }
        }
    }

    /** writeBoolean(Z)V */
    public static void writeBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a boolean value";
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 5;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i2 = 101;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = 116;
                    ((char[]) o1)[i0] = (char) arg1;
                    arg1 = i0 + 1;
                    i3 = 114;
                    ((char[]) o1)[arg1] = (char) i3;
                    arg1 = i0 + 2;
                    i3 = 117;
                    ((char[]) o1)[arg1] = (char) i3;
                    i0 = i0 + 3;
                    ((char[]) o1)[i0] = (char) i2;
                    block = 5; continue;
                case 4:
                    arg1 = 102;
                    ((char[]) o1)[i0] = (char) arg1;
                    arg1 = i0 + 1;
                    i3 = 97;
                    ((char[]) o1)[arg1] = (char) i3;
                    arg1 = i0 + 2;
                    i3 = 108;
                    ((char[]) o1)[arg1] = (char) i3;
                    arg1 = i0 + 3;
                    i3 = 115;
                    ((char[]) o1)[arg1] = (char) i3;
                    i0 = i0 + 4;
                    ((char[]) o1)[i0] = (char) i2;
                case 5:
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = 93;
                    ((char[]) o0)[i1] = (char) i2;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = 125;
                    ((char[]) o0)[i1] = (char) i2;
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
        int i0 = 0, i1 = 0;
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
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeFieldName(arg1, i1);
                    return;
            }
        }
    }

    /** writeFieldName(Ljava/lang/String;)V */
    public static void writeFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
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
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeFieldName$2(arg1, i1);
                    return;
            }
        }
    }

    /** writeNull()V */
    public static void writeNull(Object self) throws Throwable {
        Object o0 = null;
        o0 = "write a null";
        ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
        ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeNull();
        return;
    }

    /** writeNumber(D)V */
    public static void writeNumber(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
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
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    oA1 = api.java.lang.String.valueOf(Double.longBitsToDouble(bits1));
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(oA1);
                    return;
                case 5:
                    oA1 = api.java.lang.String.valueOf(Double.longBitsToDouble(bits1));
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeString(oA1);
                    return;
            }
        }
    }

    /** writeNumber(F)V */
    public static void writeNumber$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        int i0 = 0;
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
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self).isEnabled(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = "write a number";
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    oA1 = api.java.lang.String.valueOf(Float.intBitsToFloat(bits1));
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(oA1);
                    return;
                case 5:
                    oA1 = api.java.lang.String.valueOf(Float.intBitsToFloat(bits1));
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeString(oA1);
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeQuotedInt(arg1);
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 11;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt$2(arg1, o0, i1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg1;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeQuotedLong(arg1);
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 21;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputLong$2(arg1, o0, i1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeNull();
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeQuotedRaw(arg1);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1);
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeNull();
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._asString(arg1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeQuotedRaw(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._asString(arg1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1);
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeNull();
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.math.BigInteger) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeQuotedRaw(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.java.math.BigInteger) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1);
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeQuotedShort(arg1);
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 + 6;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg1 = api.com.fasterxml.jackson.core.io.NumberOutput.outputInt$2(arg1, o0, i1);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg1;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._cfgNumbersAsStrings;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeQuotedRaw(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** writeRaw(C)V */
    public static void writeRaw(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    ((char[]) o0)[i1] = (char) arg1;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendUnquoted(o0, i1);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRaw(arg1);
                    return;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                    return;
            }
        }
    }

    /** writeRaw(Ljava/lang/String;)V */
    public static void writeRaw$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i1 - i2;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i1 - i2;
                case 2:
                    if (i1 < i0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i3 = 0;
                    o3 = null;
                    ((api.java.lang.String) arg1).getChars(i3, i0, o1, i2);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRawLong(arg1);
                case 5:
                    return;
            }
        }
    }

    /** writeRaw(Ljava/lang/String;II)V */
    public static void writeRaw$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 - i1;
                    if (i0 >= arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 - i1;
                case 2:
                    if (i0 < arg3) { block = 4; continue; }
                case 3:
                    i0 = arg2 + arg3;
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    ((api.java.lang.String) arg1).getChars(arg2, i0, o1, i2);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + arg3;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                    block = 5; continue;
                case 4:
                    arg3 = arg3 + arg2;
                    arg1 = ((api.java.lang.String) arg1).substring(arg2, arg3);
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self).writeRawLong(arg1);
                case 5:
                    return;
            }
        }
    }

    /** writeRaw([CII)V */
    public static void writeRaw$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg3 >= i0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = i0 - i1;
                    if (arg3 <= i0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    api.java.lang.System.arraycopy(arg1, arg2, o0, i1, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + arg3;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                    return;
                case 4:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writer;
                    ((api.java.io.Writer) o0).write(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** writeRawUTF8String([BII)V */
    public static void writeRawUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportUnsupportedOperation();
        return;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildArrayContext();
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeStartArray(self);
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = 91;
                    ((char[]) o0)[i1] = (char) i2;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildArrayContext(arg1);
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) arg1).writeStartArray(self);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = 91;
                    ((char[]) arg1)[i0] = (char) i1;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(oA2);
                    oA2 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) oA2).createChildArrayContext(arg1);
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) arg1).writeStartArray(self);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i0;
                    i0 = 91;
                    ((char[]) arg1)[arg2] = (char) i0;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildObjectContext();
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) o0).writeStartObject(self);
                    block = 5; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = 123;
                    ((char[]) o0)[i1] = (char) i2;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).createChildObjectContext(arg1);
                    ((api.com.fasterxml.jackson.core.base.GeneratorBase) self)._writeContext = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.PrettyPrinter) arg1).writeStartObject(self);
                    block = 5; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = 123;
                    ((char[]) arg1)[i0] = (char) i1;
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
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i3;
                    i0 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).appendQuoted(o0, i2);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString2(arg1);
                    return;
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + i0;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = iA1;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[i0] = (char) i1;
                    return;
            }
        }
    }

    /** writeString(Ljava/io/Reader;I)V */
    public static void writeString$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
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
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i1 + arg2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i1 < i2) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i3;
                    i3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o1)[i2] = (char) i3;
                    o1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._allocateCopyBuffer();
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
                    i4 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i4 = i4 + arg2;
                    i5 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i4 < i5) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 13:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString(o1, i3, i2);
                    i0 = i0 - i2;
                    block = 8; continue;
                case 14:
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    iA1 = iA1 + arg2;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[i1] = (char) i2;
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
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeNull();
                    return;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString(arg1);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < i0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i1;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[i0] = (char) i1;
                    return;
            }
        }
    }

    /** writeString([CII)V */
    public static void writeString$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "write a string";
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._verifyValueWrite(o0);
                    i0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = i2;
                    i2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) o0)[i1] = (char) i2;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._writeString(arg1, arg2, arg3);
                    iA1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputEnd;
                    if (iA1 < arg2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._flushBuffer();
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail;
                    arg3 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._outputTail = arg3;
                    arg3 = ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) self)._quoteChar;
                    ((char[]) arg1)[arg2] = (char) arg3;
                    return;
            }
        }
    }

    /** writeUTF8String([BII)V */
    public static void writeUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportUnsupportedOperation();
        return;
    }
}
