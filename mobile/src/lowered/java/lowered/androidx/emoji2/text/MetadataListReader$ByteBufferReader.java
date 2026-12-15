package lowered.androidx.emoji2.text;

/** MetadataListReader.java (androidx.emoji2.text.MetadataListReader$ByteBufferReader) */
public final class MetadataListReader$ByteBufferReader {
    /** Ljava/nio/ByteBuffer; */
    public Object mByteBuffer;

    /** <init>(Ljava/nio/ByteBuffer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.MetadataListReader$ByteBufferReader) self).mByteBuffer = arg1;
        o0 = api.java.nio.ByteOrder.BIG_ENDIAN;
        ((api.java.nio.ByteBuffer) arg1).order(o0);
        return;
    }

    /** getPosition()J */
    public static long getPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$ByteBufferReader) self).mByteBuffer;
        i0 = ((api.java.nio.Buffer) o0).position();
        l0 = (long) i0;
        return l0;
    }

    /** readTag()I */
    public static int readTag(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$ByteBufferReader) self).mByteBuffer;
        i0 = ((api.java.nio.ByteBuffer) o0).getInt();
        return i0;
    }

    /** readUnsignedInt()J */
    public static long readUnsignedInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$ByteBufferReader) self).mByteBuffer;
        i0 = ((api.java.nio.ByteBuffer) o0).getInt();
        l0 = api.androidx.emoji2.text.MetadataListReader.toUnsignedInt(i0);
        return l0;
    }

    /** readUnsignedShort()I */
    public static int readUnsignedShort(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$ByteBufferReader) self).mByteBuffer;
        i0 = ((api.java.nio.ByteBuffer) o0).getShort();
        i0 = api.androidx.emoji2.text.MetadataListReader.toUnsignedShort(i0);
        return i0;
    }

    /** skip(I)V */
    public static void skip(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$ByteBufferReader) self).mByteBuffer;
        i1 = ((api.java.nio.Buffer) o0).position();
        i1 = i1 + arg1;
        ((api.java.nio.ByteBuffer) o0).position(i1);
        return;
    }
}
