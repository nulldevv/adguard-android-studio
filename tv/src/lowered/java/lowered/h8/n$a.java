package lowered.h8;

/** h8.n$a */
public final class n$a {
    /** Lh8/n; */
    public Object e;

    /** <init>(Lh8/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.h8.n$a) self).e = arg1;
        ((api.java.io.InputStream) self).$init();
        return;
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h8.n$a) self).e;
                    i1 = ((api.h8.n) o0).j;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.n) o0).i;
                    l0 = ((api.h8.b) o0).Q0();
                    i2 = 0x7fffffff;
                    l2 = (long) i2;
                    l0 = api.java.lang.Math.min(l0, l2);
                    i0 = (int) l0;
                    return i0;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "closed";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.n$a) self).e;
        ((api.h8.n) o0).close();
        return;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h8.n$a) self).e;
                    i1 = ((api.h8.n) o0).j;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.h8.n) o0).i;
                    l0 = ((api.h8.b) o0).Q0();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.h8.n$a) self).e;
                    o1 = ((api.h8.n) o0).e;
                    o0 = ((api.h8.n) o0).i;
                    l2 = 8192L;
                    l0 = ((api.h8.s) o1).J0(o0, l2);
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = -1;
                    return i0;
                case 4:
                    o0 = ((api.h8.n$a) self).e;
                    o0 = ((api.h8.n) o0).i;
                    i0 = ((api.h8.b) o0).readByte();
                    i0 = i0 & 255;
                    return i0;
                case 5:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = "closed";
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** read([BII)I */
    public static int read$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "data";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.h8.n$a) self).e;
                    i0 = ((api.h8.n) o0).j;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    l1 = (long) i0;
                    l3 = (long) arg2;
                    l5 = (long) arg3;
                    api.h8.a.b(l1, l3, l5);
                    o0 = ((api.h8.n$a) self).e;
                    o0 = ((api.h8.n) o0).i;
                    l0 = ((api.h8.b) o0).Q0();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.h8.n$a) self).e;
                    o1 = ((api.h8.n) o0).e;
                    o0 = ((api.h8.n) o0).i;
                    l2 = 8192L;
                    l0 = ((api.h8.s) o1).J0(o0, l2);
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    o0 = ((api.h8.n$a) self).e;
                    o0 = ((api.h8.n) o0).i;
                    iA1 = ((api.h8.b) o0).read(arg1, arg2, arg3);
                    return iA1;
                case 5:
                    arg1 = api.java.io.IOException.$allocate();
                    oA2 = "closed";
                    ((api.java.io.IOException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.h8.n$a) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ".inputStream()";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
