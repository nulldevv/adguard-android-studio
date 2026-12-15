package lowered.androidx.emoji2.text;

/** MetadataListReader.java (androidx.emoji2.text.MetadataListReader) */
public final class MetadataListReader {
    public static final int EMJI_TAG = 1164798569;
    public static final int EMJI_TAG_DEPRECATED = 1701669481;
    public static final int META_TABLE_NAME = 1835365473;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findOffsetInfo(Landroidx/emoji2/text/MetadataListReader$OpenTypeReader;)Landroidx/emoji2/text/MetadataListReader$OffsetInfo; */
    public static Object findOffsetInfo(Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i10 = 0;
        long l0 = 0L, l4 = 0L, l5 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).skip(i0);
                    i1 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).readUnsignedShort();
                    i2 = 100;
                    o3 = "Cannot read metadata.";
                    if (i1 > i2) { block = 16; continue; }
                case 1:
                    i2 = 6;
                    ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).skip(i2);
                    i2 = 0;
                    o2 = null;
                    i4 = i2;
                case 2:
                    l5 = -1L;
                    if (i4 >= i1) { block = 6; continue; }
                case 3:
                    i7 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).readTag();
                    ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).skip(i0);
                    l8 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).readUnsignedInt();
                    ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).skip(i0);
                    i10 = 0x6d657461;
                    if (i10 != i7) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i4 = i4 + 1;
                    block = 2; continue;
                case 6:
                    l8 = l5;
                case 7:
                    i0 = Long.compare(l8, l5);
                    if (i0 == 0) { block = 15; continue; }
                case 8:
                    l0 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).getPosition();
                    l0 = l8 - l0;
                    i0 = (int) l0;
                    ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).skip(i0);
                    i0 = 12;
                    ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).skip(i0);
                    l0 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).readUnsignedInt();
                case 9:
                    l4 = (long) i2;
                    i4 = Long.compare(l4, l0);
                    if (i4 >= 0) { block = 15; continue; }
                case 10:
                    i4 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).readTag();
                    l5 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).readUnsignedInt();
                    l10 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) arg1).readUnsignedInt();
                    i7 = 0x456d6a69;
                    if (i7 == i4) { block = 14; continue; }
                case 11:
                    i7 = 0x656d6a69;
                    if (i7 != i4) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = i2 + 1;
                    block = 9; continue;
                case 14:
                    arg1 = api.androidx.emoji2.text.MetadataListReader$OffsetInfo.$allocate();
                    l5 = l5 + l8;
                    ((api.androidx.emoji2.text.MetadataListReader$OffsetInfo) arg1).$init(l5, l10);
                    return arg1;
                case 15:
                    arg1 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) arg1).$init(o3);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) arg1).$init(o3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** read(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public static Object read(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.res.AssetManager) arg1).open(arg2);
                case 1:
                    try {
                        arg2 = api.androidx.emoji2.text.MetadataListReader.read(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.java.io.InputStream) arg1).close();
                case 4:
                    return arg2;
                case 5:
                    arg2 = caughtError;
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                case 9:
                    throw (Throwable) arg2;
            }
        }
    }

    /** read(Ljava/io/InputStream;)Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public static Object read$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader.$allocate();
                    ((api.androidx.emoji2.text.MetadataListReader$InputStreamOpenTypeReader) o0).$init(arg1);
                    o1 = api.androidx.emoji2.text.MetadataListReader.findOffsetInfo(o0);
                    l2 = ((api.androidx.emoji2.text.MetadataListReader$OffsetInfo) o1).getStartOffset();
                    l4 = ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) o0).getPosition();
                    l2 = l2 - l4;
                    i2 = (int) l2;
                    ((api.androidx.emoji2.text.MetadataListReader$OpenTypeReader) o0).skip(i2);
                    l2 = ((api.androidx.emoji2.text.MetadataListReader$OffsetInfo) o1).getLength();
                    i0 = (int) l2;
                    o0 = api.java.nio.ByteBuffer.allocate(i0);
                    o2 = ((api.java.nio.ByteBuffer) o0).array();
                    iA0 = ((api.java.io.InputStream) arg1).read(o2);
                    l2 = (long) iA0;
                    l4 = ((api.androidx.emoji2.text.MetadataListReader$OffsetInfo) o1).getLength();
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.emoji2.text.flatbuffer.MetadataList.getRootAsMetadataList(o0);
                    return arg1;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Needed ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    l3 = ((api.androidx.emoji2.text.MetadataListReader$OffsetInfo) o1).getLength();
                    ((api.java.lang.StringBuilder) o2).append(l3);
                    o1 = " bytes, got ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.IOException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** read(Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public static Object read$3(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        arg1 = ((api.java.nio.ByteBuffer) arg1).duplicate();
        o0 = api.androidx.emoji2.text.MetadataListReader$ByteBufferReader.$allocate();
        ((api.androidx.emoji2.text.MetadataListReader$ByteBufferReader) o0).$init(arg1);
        o0 = api.androidx.emoji2.text.MetadataListReader.findOffsetInfo(o0);
        l0 = ((api.androidx.emoji2.text.MetadataListReader$OffsetInfo) o0).getStartOffset();
        i0 = (int) l0;
        ((api.java.nio.ByteBuffer) arg1).position(i0);
        arg1 = api.androidx.emoji2.text.flatbuffer.MetadataList.getRootAsMetadataList(arg1);
        return arg1;
    }

    /** toUnsignedInt(I)J */
    public static long toUnsignedInt(int arg1) throws Throwable {
        long l0 = 0L, l2 = 0L;
        l0 = (long) arg1;
        l2 = 4294967295L;
        l0 = l0 & l2;
        return l0;
    }

    /** toUnsignedShort(S)I */
    public static int toUnsignedShort(int arg1) throws Throwable {
        int i0 = 0;
        i0 = 65535;
        arg1 = arg1 & i0;
        return arg1;
    }
}
