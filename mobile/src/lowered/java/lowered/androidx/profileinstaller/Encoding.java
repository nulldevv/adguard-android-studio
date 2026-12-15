package lowered.androidx.profileinstaller;

/** Encoding.java (androidx.profileinstaller.Encoding) */
public final class Encoding {
    public static final int SIZEOF_BYTE = 8;
    public static final int UINT_16_SIZE = 2;
    public static final int UINT_32_SIZE = 4;
    public static final int UINT_8_SIZE = 1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** bitsToBytes(I)I */
    public static int bitsToBytes(int arg1) throws Throwable {
        arg1 = arg1 + 7;
        arg1 = arg1 & -8;
        arg1 = arg1 / 8;
        return arg1;
    }

    /** compress([B)[B */
    public static Object compress(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.zip.Deflater.$allocate();
                    i1 = 1;
                    ((api.java.util.zip.Deflater) o0).$init(i1);
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                case 1:
                    try {
                        o2 = api.java.util.zip.DeflaterOutputStream.$allocate();
                        ((api.java.util.zip.DeflaterOutputStream) o2).$init(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.OutputStream) o2).write(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.java.util.zip.DeflaterOutputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.util.zip.Deflater) o0).end();
                    arg1 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    block = 12; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        ((api.java.util.zip.DeflaterOutputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    o1 = caughtError;
                case 10:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    ((api.java.util.zip.Deflater) o0).end();
                    throw (Throwable) arg1;
            }
        }
    }

    /** error(Ljava/lang/String;)Ljava/lang/RuntimeException; */
    public static Object error(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init(arg1);
        return o0;
    }

    /** read(Ljava/io/InputStream;I)[B */
    public static Object read(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new byte[arg2];
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg2) { block = 5; continue; }
                case 2:
                    i2 = arg2 - i1;
                    i2 = ((api.java.io.InputStream) arg1).read(o0, i1, i2);
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + i2;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Not enough bytes to read: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                    throw (Throwable) arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** readCompressed(Ljava/io/InputStream;II)[B */
    public static Object readCompressed(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.zip.Inflater.$allocate();
                    ((api.java.util.zip.Inflater) o0).$init();
                case 1:
                    try {
                        o1 = new byte[arg3];
                        i2 = 2048;
                        o2 = new byte[i2];
                        i3 = 0;
                        o3 = null;
                        i4 = i3;
                        i5 = i4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        i6 = ((api.java.util.zip.Inflater) o0).finished();
                        if (i6 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        i6 = ((api.java.util.zip.Inflater) o0).needsDictionary();
                        if (i6 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        if (i4 >= arg2) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        i6 = ((api.java.io.InputStream) arg1).read(o2);
                        if (i6 < 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        ((api.java.util.zip.Inflater) o0).setInput(o2, i3, i6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    i7 = arg3 - i5;
                case 8:
                    try {
                        i7 = ((api.java.util.zip.Inflater) o0).inflate(o1, i5, i7);
                    } catch (caught.api.java.util.zip.DataFormatException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    i5 = i5 + i7;
                    i4 = i4 + i6;
                    block = 2; continue;
                case 10:
                    arg1 = caughtError;
                    block = 20; continue;
                case 11:
                    arg1 = caughtError;
                case 12:
                    try {
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        oA2 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected ";
                        ((api.java.lang.StringBuilder) arg1).append(oA2);
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        oA1 = " bytes";
                        ((api.java.lang.StringBuilder) arg1).append(oA1);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        if (i4 != arg2) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        iA0 = ((api.java.util.zip.Inflater) o0).finished();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    if (iA0 == 0) { block = 18; continue; }
                case 17:
                    ((api.java.util.zip.Inflater) o0).end();
                    return o1;
                case 18:
                    try {
                        arg1 = "Inflater did not finish";
                        arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        oA2 = "Didn\'t read enough bytes during decompression. expected=";
                        ((api.java.lang.StringBuilder) arg1).append(oA2);
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        oA1 = " actual=";
                        ((api.java.lang.StringBuilder) arg1).append(oA1);
                        ((api.java.lang.StringBuilder) arg1).append(i4);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        arg1 = api.androidx.profileinstaller.Encoding.error(arg1);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    ((api.java.util.zip.Inflater) o0).end();
                    throw (Throwable) arg1;
            }
        }
    }

    /** readString(Ljava/io/InputStream;I)Ljava/lang/String; */
    public static Object readString(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.java.lang.String.$allocate();
        arg1 = api.androidx.profileinstaller.Encoding.read(arg1, arg2);
        oA1 = api.java.nio.charset.StandardCharsets.UTF_8;
        ((api.java.lang.String) o0).$init(arg1, oA1);
        return o0;
    }

    /** readUInt(Ljava/io/InputStream;I)J */
    public static long readUInt(Object arg1, int arg2) throws Throwable {
        Object o2 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.profileinstaller.Encoding.read(arg1, arg2);
                    l0 = 0L;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= arg2) { block = 3; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    i3 = i3 & 255;
                    l3 = (long) i3;
                    i5 = i2 * 8;
                    l3 = l3 << i5;
                    l0 = l0 + l3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return l0;
            }
        }
    }

    /** readUInt16(Ljava/io/InputStream;)I */
    public static int readUInt16(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        i0 = 2;
        l0 = api.androidx.profileinstaller.Encoding.readUInt(arg1, i0);
        iA0 = (int) l0;
        return iA0;
    }

    /** readUInt32(Ljava/io/InputStream;)J */
    public static long readUInt32(Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = 4;
        l0 = api.androidx.profileinstaller.Encoding.readUInt(arg1, i0);
        return l0;
    }

    /** readUInt8(Ljava/io/InputStream;)I */
    public static int readUInt8(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        i0 = 1;
        l0 = api.androidx.profileinstaller.Encoding.readUInt(arg1, i0);
        iA0 = (int) l0;
        return iA0;
    }

    /** utf8Length(Ljava/lang/String;)I */
    public static int utf8Length(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.nio.charset.StandardCharsets.UTF_8;
        arg1 = ((api.java.lang.String) arg1).getBytes(o0);
        iA0 = java.lang.reflect.Array.getLength(arg1);
        return iA0;
    }

    /** writeAll(Ljava/io/InputStream;Ljava/io/OutputStream;)V */
    public static void writeAll(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 512;
                    o0 = new byte[i0];
                case 1:
                    i1 = ((api.java.io.InputStream) arg1).read(o0);
                    if (i1 <= 0) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.java.io.OutputStream) arg2).write(o0, i2, i1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** writeCompressed(Ljava/io/OutputStream;[B)V */
    public static void writeCompressed(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        i0 = java.lang.reflect.Array.getLength(arg2);
        l0 = (long) i0;
        api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l0);
        arg2 = api.androidx.profileinstaller.Encoding.compress(arg2);
        i0 = java.lang.reflect.Array.getLength(arg2);
        l0 = (long) i0;
        api.androidx.profileinstaller.Encoding.writeUInt32(arg1, l0);
        ((api.java.io.OutputStream) arg1).write(arg2);
        return;
    }

    /** writeString(Ljava/io/OutputStream;Ljava/lang/String;)V */
    public static void writeString(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.nio.charset.StandardCharsets.UTF_8;
        arg2 = ((api.java.lang.String) arg2).getBytes(o0);
        ((api.java.io.OutputStream) arg1).write(arg2);
        return;
    }

    /** writeUInt(Ljava/io/OutputStream;JI)V */
    public static void writeUInt(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = new byte[arg3];
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg3) { block = 3; continue; }
                case 2:
                    i2 = i1 * 8;
                    l2 = arg2 >> i2;
                    l4 = 255L;
                    l2 = l2 & l4;
                    i2 = (int) l2;
                    i2 = (byte) i2;
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.java.io.OutputStream) arg1).write(o0);
                    return;
            }
        }
    }

    /** writeUInt16(Ljava/io/OutputStream;I)V */
    public static void writeUInt16(Object arg1, int arg2) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg2;
        arg2 = 2;
        api.androidx.profileinstaller.Encoding.writeUInt(arg1, l0, arg2);
        return;
    }

    /** writeUInt32(Ljava/io/OutputStream;J)V */
    public static void writeUInt32(Object arg1, long arg2) throws Throwable {
        int i0 = 0;
        i0 = 4;
        api.androidx.profileinstaller.Encoding.writeUInt(arg1, arg2, i0);
        return;
    }

    /** writeUInt8(Ljava/io/OutputStream;I)V */
    public static void writeUInt8(Object arg1, int arg2) throws Throwable {
        long l0 = 0L;
        l0 = (long) arg2;
        arg2 = 1;
        api.androidx.profileinstaller.Encoding.writeUInt(arg1, l0, arg2);
        return;
    }
}
