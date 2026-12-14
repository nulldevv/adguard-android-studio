package lowered.androidx.versionedparcelable;

/** androidx.versionedparcelable.VersionedParcelStream$1 */
public final class VersionedParcelStream$1 {
    /** Landroidx/versionedparcelable/VersionedParcelStream; */
    public Object this$0;

    /** <init>(Landroidx/versionedparcelable/VersionedParcelStream;Ljava/io/InputStream;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.versionedparcelable.VersionedParcelStream$1) self).this$0 = arg1;
        ((api.java.io.FilterInputStream) self).$init(arg2);
        return;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$1) self).this$0;
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mFieldSize;
                    i2 = -1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mCount;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    i0 = ((api.java.io.FilterInputStream) self).$parent$read();
                    o1 = ((api.androidx.versionedparcelable.VersionedParcelStream$1) self).this$0;
                    i2 = ((api.androidx.versionedparcelable.VersionedParcelStream) o1).mCount;
                    i2 = i2 + 1;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) o1).mCount = i2;
                    return i0;
            }
        }
    }

    /** read([BII)I */
    public static int read$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$1) self).this$0;
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mFieldSize;
                    i2 = -1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mCount;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA1 = ((api.java.io.FilterInputStream) self).$parent$read(arg1, arg2, arg3);
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.versionedparcelable.VersionedParcelStream$1) self).this$0;
                    arg3 = ((api.androidx.versionedparcelable.VersionedParcelStream) oA2).mCount;
                    arg3 = arg3 + iA1;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) oA2).mCount = arg3;
                case 6:
                    return iA1;
            }
        }
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$1) self).this$0;
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mFieldSize;
                    i2 = -1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mCount;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) oA1).$init();
                    throw (Throwable) oA1;
                case 4:
                    arg1 = ((api.java.io.FilterInputStream) self).$parent$skip(arg1);
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.versionedparcelable.VersionedParcelStream$1) self).this$0;
                    i1 = ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mCount;
                    i2 = (int) arg1;
                    i1 = i1 + i2;
                    ((api.androidx.versionedparcelable.VersionedParcelStream) o0).mCount = i1;
                case 6:
                    return arg1;
            }
        }
    }
}
