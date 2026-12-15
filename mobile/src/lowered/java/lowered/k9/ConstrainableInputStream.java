package lowered.k9;

/** ConstrainableInputStream.java (k9.a) */
public final class ConstrainableInputStream {
    public boolean e;
    public int i;
    public long j;
    public long k;
    public int l;
    public boolean m;

    /** <init>(Ljava/io/InputStream;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.BufferedInputStream) self).$init(arg1, arg2);
                    lA1 = 0L;
                    ((api.k9.ConstrainableInputStream) self).k = lA1;
                    iA1 = 0;
                    arg1 = null;
                    arg2 = 1;
                    if (arg3 < 0) { block = 2; continue; }
                case 1:
                    i0 = arg2;
                    block = 3; continue;
                case 2:
                    i0 = iA1;
                case 3:
                    api.j9.Validate.d(i0);
                    ((api.k9.ConstrainableInputStream) self).i = arg3;
                    ((api.k9.ConstrainableInputStream) self).l = arg3;
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    iA1 = arg2;
                case 5:
                    ((api.k9.ConstrainableInputStream) self).e = iA1;
                    lA1 = api.java.lang.System.nanoTime();
                    ((api.k9.ConstrainableInputStream) self).j = lA1;
                    return;
            }
        }
    }

    /** p(Ljava/io/InputStream;II)Lk9/a; */
    public static Object p(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.k9.ConstrainableInputStream ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.k9.ConstrainableInputStream.class);
                    block = 3; continue;
                case 2:
                    o0 = api.k9.ConstrainableInputStream.$allocate();
                    ((api.k9.ConstrainableInputStream) o0).$init(arg1, arg2, arg3);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.k9.ConstrainableInputStream) self).k;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    l2 = api.java.lang.System.nanoTime();
                    l4 = ((api.k9.ConstrainableInputStream) self).j;
                    l2 = l2 - l4;
                    l4 = ((api.k9.ConstrainableInputStream) self).k;
                    i0 = Long.compare(l2, l4);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** i(I)Ljava/nio/ByteBuffer; */
    public static Object i(Object self, int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    o3 = "maxSize must be 0 (unlimited) or larger";
                    api.j9.Validate.e(i2, o3);
                    if (arg1 <= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i2 = 32768;
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    if (arg1 >= i2) { block = 9; continue; }
                case 8:
                    i2 = arg1;
                case 9:
                    o3 = new byte[i2];
                    o4 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o4).$init(i2);
                case 10:
                    i2 = ((api.java.io.InputStream) self).read(o3);
                    i5 = -1;
                    if (i2 != i5) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    if (i2 < arg1) { block = 16; continue; }
                case 14:
                    ((api.java.io.ByteArrayOutputStream) o4).write(o3, i1, arg1);
                case 15:
                    oA1 = ((api.java.io.ByteArrayOutputStream) o4).toByteArray();
                    oA1 = api.java.nio.ByteBuffer.wrap(oA1);
                    return oA1;
                case 16:
                    arg1 = arg1 - i2;
                case 17:
                    ((api.java.io.ByteArrayOutputStream) o4).write(o3, i1, i2);
                    block = 10; continue;
            }
        }
    }

    /** n(JJ)Lk9/a; */
    public static Object n(Object self, long arg1, long arg2) throws Throwable {
        ((api.k9.ConstrainableInputStream) self).j = arg1;
        arg1 = 1000000L;
        arg2 = arg2 * arg1;
        ((api.k9.ConstrainableInputStream) self).k = arg2;
        return self;
    }

    /** read([BII)I */
    public static int read(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k9.ConstrainableInputStream) self).m;
                    i1 = -1;
                    if (i0 != 0) { block = 14; continue; }
                case 1:
                    i0 = ((api.k9.ConstrainableInputStream) self).e;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.k9.ConstrainableInputStream) self).l;
                    if (i0 > 0) { block = 4; continue; }
                case 3:
                    block = 14; continue;
                case 4:
                    i0 = api.java.lang.Thread.interrupted();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    ((api.k9.ConstrainableInputStream) self).m = iA1;
                    return i1;
                case 6:
                    i0 = ((api.k9.ConstrainableInputStream) self).f();
                    if (i0 != 0) { block = 13; continue; }
                case 7:
                    i0 = ((api.k9.ConstrainableInputStream) self).e;
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    i0 = ((api.k9.ConstrainableInputStream) self).l;
                    if (arg3 <= i0) { block = 10; continue; }
                case 9:
                    arg3 = i0;
                case 10:
                    try {
                        iA1 = ((api.java.io.BufferedInputStream) self).$parent$read(arg1, arg2, arg3);
                        arg2 = ((api.k9.ConstrainableInputStream) self).l;
                        arg2 = arg2 - iA1;
                        ((api.k9.ConstrainableInputStream) self).l = arg2;
                    } catch (caught.api.java.net.SocketTimeoutException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    return iA1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 13:
                    arg1 = api.java.net.SocketTimeoutException.$allocate();
                    oA2 = "Read timeout";
                    ((api.java.net.SocketTimeoutException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 14:
                    return i1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        ((api.java.io.BufferedInputStream) self).$parent$reset();
        i0 = ((api.k9.ConstrainableInputStream) self).i;
        i1 = ((api.java.io.BufferedInputStream) self).markpos;
        i0 = i0 - i1;
        ((api.k9.ConstrainableInputStream) self).l = i0;
        return;
    }
}
