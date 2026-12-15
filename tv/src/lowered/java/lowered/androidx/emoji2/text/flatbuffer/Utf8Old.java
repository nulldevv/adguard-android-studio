package lowered.androidx.emoji2.text.flatbuffer;

/** Utf8Old.java (androidx.emoji2.text.flatbuffer.Utf8Old) */
public final class Utf8Old {
    /** Ljava/lang/ThreadLocal; */
    public static Object CACHE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.a.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.a) o0).$init();
        o0 = api.java.lang.ThreadLocal.withInitial(o0);
        api.androidx.emoji2.text.flatbuffer.Utf8Old.CACHE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.Utf8) self).$init();
        return;
    }

    /** a()Landroidx/emoji2/text/flatbuffer/Utf8Old$Cache; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.Utf8Old.lambda$static$0();
        return o0;
    }

    /** lambda$static$0()Landroidx/emoji2/text/flatbuffer/Utf8Old$Cache; */
    public static Object lambda$static$0() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).$init();
        return o0;
    }

    /** decodeUtf8(Ljava/nio/ByteBuffer;II)Ljava/lang/String; */
    public static Object decodeUtf8(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.flatbuffer.Utf8Old.CACHE;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache.class);
                    o0 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).decoder;
                    ((api.java.nio.charset.CharsetDecoder) o0).reset();
                    arg1 = ((api.java.nio.ByteBuffer) arg1).duplicate();
                    ((api.java.nio.ByteBuffer) arg1).position(arg2);
                    arg2 = arg2 + arg3;
                    ((api.java.nio.ByteBuffer) arg1).limit(arg2);
                case 1:
                    try {
                        arg1 = ((api.java.nio.charset.CharsetDecoder) o0).decode(arg1);
                        arg1 = ((api.java.nio.CharBuffer) arg1).$toString();
                    } catch (caught.api.java.nio.charset.CharacterCodingException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = "Bad encoding";
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA3, arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** encodeUtf8(Ljava/lang/CharSequence;Ljava/nio/ByteBuffer;)V */
    public static void encodeUtf8(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.flatbuffer.Utf8Old.CACHE;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache.class);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastInput;
                    if (o1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.emoji2.text.flatbuffer.Utf8Old) self).encodedLength(arg1);
                case 2:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastOutput;
                    ((api.java.nio.ByteBuffer) arg2).put$2(arg1);
                    return;
            }
        }
    }

    /** encodedLength(Ljava/lang/CharSequence;)I */
    public static int encodedLength(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.flatbuffer.Utf8Old.CACHE;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache.class);
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).encoder;
                    i2 = Float.floatToRawIntBits(((api.java.nio.charset.CharsetEncoder) o2).maxBytesPerChar());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    o2 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastOutput;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.java.nio.Buffer) o2).capacity();
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i2 = 128;
                    i1 = api.java.lang.Math.max(i2, i1);
                    o1 = api.java.nio.ByteBuffer.allocate(i1);
                    ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastOutput = o1;
                case 3:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastOutput;
                    ((api.java.nio.ByteBuffer) o1).clear();
                    ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastInput = arg1;
                    i1 = (arg1 instanceof api.java.nio.CharBuffer ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.nio.CharBuffer.class);
                    block = 6; continue;
                case 5:
                    arg1 = api.java.nio.CharBuffer.wrap(arg1);
                case 6:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).encoder;
                    o2 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastOutput;
                    i3 = 1;
                    arg1 = ((api.java.nio.charset.CharsetEncoder) o1).encode(arg1, o2, i3);
                    i1 = ((api.java.nio.charset.CoderResult) arg1).isError();
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    try {
                        ((api.java.nio.charset.CoderResult) arg1).throwException();
                    } catch (caught.api.java.nio.charset.CharacterCodingException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "bad character encoding";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
                case 10:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastOutput;
                    ((api.java.nio.ByteBuffer) arg1).flip();
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.Utf8Old$Cache) o0).lastOutput;
                    iA1 = ((api.java.nio.Buffer) arg1).remaining();
                    return iA1;
            }
        }
    }
}
