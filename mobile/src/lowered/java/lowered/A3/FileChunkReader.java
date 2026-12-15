package lowered.A3;

/** FileChunkReader.android.kt (A3.a) */
public final class FileChunkReader {
    /** Lz3/c; */
    public Object file;
    /** LC3/n; */
    public Object LOG;
    /** Ljava/io/RandomAccessFile; */
    public Object randomAccessFile;

    /** <init>(Lz3/c;)V */
    public static void initialize(Object self, Object file) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "file";
        api.kotlin.jvm.internal.Intrinsics.g(file, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A3.FileChunkReader) self).file = file;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.A3.FileChunkReader.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        ((api.A3.FileChunkReader) self).LOG = o0;
        o0 = api.java.io.RandomAccessFile.$allocate();
        file = ((api.z3.File) file).getPath();
        o1 = "r";
        ((api.java.io.RandomAccessFile) o0).$init(file, o1);
        ((api.A3.FileChunkReader) self).randomAccessFile = o0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.A3.FileChunkReader) self).randomAccessFile;
                        ((api.java.io.RandomAccessFile) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.A3.FileChunkReader) self).LOG;
                    o2 = "On close file error occurred";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }

    /** b()Lz3/c; */
    public static Object getFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A3.FileChunkReader) self).file;
        return o0;
    }

    /** c(JJ)[B */
    public static Object c(Object self, long offset, long byteLength) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A3.FileChunkReader) self).file;
                    l0 = ((api.z3.File) o0).getFileSize();
                    i0 = (int) l0;
                    iA1 = (int) offset;
                    iA2 = (int) byteLength;
                    oA1 = ((api.A3.FileChunkReader) self).d(i0, iA1, iA2);
                    oA2 = ((api.A3.FileChunkReader) self).randomAccessFile;
                    oA3 = ((api.e7.Tuples$n) oA1).c();
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Number.class);
                    iA3 = ((api.java.lang.Number) oA3).intValue();
                    byteLength = (long) iA3;
                    ((api.java.io.RandomAccessFile) oA2).seek(byteLength);
                    oA2 = ((api.e7.Tuples$n) oA1).d();
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.Number.class);
                    iA2 = ((api.java.lang.Number) oA2).intValue();
                    oA3 = new byte[iA2];
                    oA4 = ((api.A3.FileChunkReader) self).randomAccessFile;
                    oA1 = ((api.e7.Tuples$n) oA1).d();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) oA1).intValue();
                    i0 = 0;
                    o0 = null;
                    iA1 = ((api.java.io.RandomAccessFile) oA4).read(oA3, i0, iA1);
                    if (iA2 == iA1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    oA1 = api.x3.ByteArrayExtensions.c(oA3);
                    return oA1;
            }
        }
    }

    /** d(III)Le7/n; */
    public static Object d(Object self, int fileSize, int offset, int byteLength) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    offset = api.java.lang.Math.min(fileSize, offset);
                    i0 = 0;
                    o0 = null;
                    offset = api.java.lang.Math.max(offset, i0);
                    if (byteLength <= fileSize) { block = 2; continue; }
                case 1:
                    i1 = fileSize - offset;
                    block = 3; continue;
                case 2:
                    i1 = byteLength;
                case 3:
                    if (byteLength >= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    byteLength = offset + i0;
                    if (byteLength <= fileSize) { block = 8; continue; }
                case 7:
                    i0 = fileSize - offset;
                case 8:
                    oA1 = api.e7.Tuples$n.$allocate();
                    oA2 = api.java.lang.Integer.valueOf(offset);
                    oA3 = api.java.lang.Integer.valueOf(i0);
                    ((api.e7.Tuples$n) oA1).$init(oA2, oA3);
                    return oA1;
            }
        }
    }
}
