package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferBackedInputStream */
public final class FlatBufferBuilder$ByteBufferBackedInputStream {
    /** Ljava/nio/ByteBuffer; */
    public Object buf;

    /** <init>(Ljava/nio/ByteBuffer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.io.InputStream) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferBackedInputStream) self).buf = arg1;
        return;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder$ByteBufferBackedInputStream) self).buf;
                        i0 = ((api.java.nio.ByteBuffer) o0).get();
                    } catch (caught.api.java.nio.BufferUnderflowException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    i0 = i0 & 255;
                    return i0;
                case 2:
                    i0 = -1;
                    return i0;
            }
        }
    }
}
