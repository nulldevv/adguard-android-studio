package lowered.androidx.emoji2.text;

/** MetadataListReader.java (androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) */
public final class MetadataListReader$InputStreamOpenTypeReader {
    /** [B */
    public byte[] mByteArray;
    /** Ljava/nio/ByteBuffer; */
    public Object mByteBuffer;
    /** Ljava/io/InputStream; */
    public Object mInputStream;
    public long mPosition;

    /** <init>(Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 0L;
        ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mPosition = l0;
        ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mInputStream = arg1;
        iA1 = 4;
        arg1 = new byte[iA1];
        ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteArray = arg1;
        arg1 = api.java.nio.ByteBuffer.wrap(arg1);
        ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteBuffer = arg1;
        o0 = api.java.nio.ByteOrder.BIG_ENDIAN;
        ((api.java.nio.ByteBuffer) arg1).order(o0);
        return;
    }

    /** read(I)V */
    public static void read(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mInputStream;
                    o1 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteArray;
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.java.io.InputStream) o0).read(o1, i2, arg1);
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    l0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mPosition;
                    l2 = (long) arg1;
                    l0 = l0 + l2;
                    ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mPosition = l0;
                    return;
                case 2:
                    oA1 = api.java.io.IOException.$allocate();
                    o0 = "read failed";
                    ((api.java.io.IOException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** getPosition()J */
    public static long getPosition(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mPosition;
        return l0;
    }

    /** readTag()I */
    public static int readTag(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteBuffer;
        i1 = 0;
        o1 = null;
        ((api.java.nio.ByteBuffer) o0).position(i1);
        i0 = 4;
        ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).read(i0);
        o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteBuffer;
        i0 = ((api.java.nio.ByteBuffer) o0).getInt();
        return i0;
    }

    /** readUnsignedInt()J */
    public static long readUnsignedInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteBuffer;
        i1 = 0;
        o1 = null;
        ((api.java.nio.ByteBuffer) o0).position(i1);
        i0 = 4;
        ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).read(i0);
        o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteBuffer;
        i0 = ((api.java.nio.ByteBuffer) o0).getInt();
        l0 = api.androidx.emoji2.text.MetadataListReader.toUnsignedInt(i0);
        return l0;
    }

    /** readUnsignedShort()I */
    public static int readUnsignedShort(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteBuffer;
        i1 = 0;
        o1 = null;
        ((api.java.nio.ByteBuffer) o0).position(i1);
        i0 = 2;
        ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).read(i0);
        o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mByteBuffer;
        i0 = ((api.java.nio.ByteBuffer) o0).getShort();
        i0 = api.androidx.emoji2.text.MetadataListReader.toUnsignedShort(i0);
        return i0;
    }

    /** skip(I)V */
    public static void skip(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mInputStream;
                    l1 = (long) arg1;
                    l0 = ((api.java.io.InputStream) o0).skip(l1);
                    i0 = (int) l0;
                    i1 = 1;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    arg1 = arg1 - i0;
                    l1 = ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mPosition;
                    l3 = (long) i0;
                    l1 = l1 + l3;
                    ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) self).mPosition = l1;
                    block = 0; continue;
                case 3:
                    oA1 = api.java.io.IOException.$allocate();
                    o0 = "Skip didn\'t move at least 1 byte forward";
                    ((api.java.io.IOException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    return;
            }
        }
    }
}
