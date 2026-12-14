package lowered.k8;

/** k8.a$a$a */
public final class a$a$a {
    public int e;

    /** <init>(Ljava/io/InputStream;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.io.FilterInputStream) self).$init(arg1);
        ((api.k8.a$a$a) self).e = arg2;
        return;
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.java.io.FilterInputStream) self).$parent$available();
        i1 = ((api.k8.a$a$a) self).e;
        i0 = api.java.lang.Math.min(i0, i1);
        return i0;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.a$a$a) self).e;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    i0 = ((api.java.io.FilterInputStream) self).$parent$read();
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.k8.a$a$a) self).e;
                    i1 = i1 + -1;
                    ((api.k8.a$a$a) self).e = i1;
                case 4:
                    return i0;
            }
        }
    }

    /** read([BII)I */
    public static int read$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.a$a$a) self).e;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg3 = api.java.lang.Math.min(arg3, i0);
                    iA1 = ((api.java.io.FilterInputStream) self).$parent$read(arg1, arg2, arg3);
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.k8.a$a$a) self).e;
                    arg2 = arg2 - iA1;
                    ((api.k8.a$a$a) self).e = arg2;
                case 4:
                    return iA1;
            }
        }
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.a$a$a) self).e;
                    l0 = (long) i0;
                    arg1 = api.java.lang.Math.min(arg1, l0);
                    arg1 = ((api.java.io.FilterInputStream) self).$parent$skip(arg1);
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.k8.a$a$a) self).e;
                    l0 = (long) i0;
                    l0 = l0 - arg1;
                    i0 = (int) l0;
                    ((api.k8.a$a$a) self).e = i0;
                case 2:
                    return arg1;
            }
        }
    }
}
