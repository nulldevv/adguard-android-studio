package lowered.Z8;

/** Z8.b$b */
public final class b$b {
    /** LZ8/b; */
    public Object e;

    /** <init>(LZ8/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.Z8.b$b) self).e = arg1;
        ((api.java.io.InputStream) self).$init();
        return;
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = ((api.Z8.b$b) self).e;
        l0 = ((api.Z8.b) o0).V0();
        i2 = 0x7fffffff;
        l2 = (long) i2;
        l0 = api.java.lang.Math.min(l0, l2);
        i0 = (int) l0;
        return i0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z8.b$b) self).e;
                    l0 = ((api.Z8.b) o0).V0();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.b$b) self).e;
                    i0 = ((api.Z8.b) o0).readByte();
                    i0 = i0 & 255;
                    block = 3; continue;
                case 2:
                    i0 = -1;
                case 3:
                    return i0;
            }
        }
    }

    /** read([BII)I */
    public static int read$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "sink";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.Z8.b$b) self).e;
        iA1 = ((api.Z8.b) o0).read(arg1, arg2, arg3);
        return iA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.Z8.b$b) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ".inputStream()";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
