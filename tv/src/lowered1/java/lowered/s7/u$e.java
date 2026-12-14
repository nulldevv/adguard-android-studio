package lowered.s7;

/** s7.u$e */
public final class u$e {
    /** Ls7/u$c; */
    public Object e;
    /** Ls7/p; */
    public Object i;
    public int j;
    public int k;
    public int l;
    public int m;
    /** Ls7/u; */
    public Object n;

    /** <init>(Ls7/u;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.s7.u$e) self).n = arg1;
        ((api.java.io.InputStream) self).$init();
        ((api.s7.u$e) self).i();
        return;
    }

    /** available()I */
    public static int available(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.s7.u$e) self).l;
        i1 = ((api.s7.u$e) self).k;
        i0 = i0 + i1;
        o1 = ((api.s7.u$e) self).n;
        i1 = ((api.s7.u) o1).size();
        i1 = i1 - i0;
        return i1;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.u$e) self).i;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.s7.u$e) self).k;
                    i1 = ((api.s7.u$e) self).j;
                    if (i0 != i1) { block = 5; continue; }
                case 2:
                    i0 = ((api.s7.u$e) self).l;
                    i0 = i0 + i1;
                    ((api.s7.u$e) self).l = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.s7.u$e) self).k = i0;
                    o1 = ((api.s7.u$e) self).e;
                    i1 = ((api.s7.u$c) o1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.s7.u$e) self).e;
                    o0 = ((api.s7.u$c) o0).c();
                    ((api.s7.u$e) self).i = o0;
                    i0 = ((api.s7.p) o0).size();
                    ((api.s7.u$e) self).j = i0;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.s7.u$e) self).i = o1;
                    ((api.s7.u$e) self).j = i0;
                case 5:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        o0 = api.s7.u$c.$allocate();
        o1 = ((api.s7.u$e) self).n;
        i2 = 0;
        o2 = null;
        ((api.s7.u$c) o0).$init(o1, o2);
        ((api.s7.u$e) self).e = o0;
        o0 = ((api.s7.u$c) o0).c();
        ((api.s7.u$e) self).i = o0;
        i0 = ((api.s7.p) o0).size();
        ((api.s7.u$e) self).j = i0;
        i0 = 0;
        o0 = null;
        ((api.s7.u$e) self).k = i0;
        ((api.s7.u$e) self).l = i0;
        return;
    }

    /** m([BII)I */
    public static int m(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3;
                case 1:
                    if (i0 <= 0) { block = 8; continue; }
                case 2:
                    ((api.s7.u$e) self).f();
                    o1 = ((api.s7.u$e) self).i;
                    if (o1 != null) { block = 5; continue; }
                case 3:
                    if (i0 != arg3) { block = 8; continue; }
                case 4:
                    iA1 = -1;
                    return iA1;
                case 5:
                    i1 = ((api.s7.u$e) self).j;
                    i2 = ((api.s7.u$e) self).k;
                    i1 = i1 - i2;
                    i1 = api.java.lang.Math.min(i1, i0);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.s7.u$e) self).i;
                    i3 = ((api.s7.u$e) self).k;
                    ((api.s7.d) o2).h(arg1, i3, arg2, i1);
                    arg2 = arg2 + i1;
                case 7:
                    i2 = ((api.s7.u$e) self).k;
                    i2 = i2 + i1;
                    ((api.s7.u$e) self).k = i2;
                    i0 = i0 - i1;
                    block = 1; continue;
                case 8:
                    arg3 = arg3 - i0;
                    return arg3;
            }
        }
    }

    /** mark(I)V */
    public static void mark(Object self, int arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.s7.u$e) self).l;
        i0 = ((api.s7.u$e) self).k;
        arg1 = arg1 + i0;
        ((api.s7.u$e) self).m = arg1;
        return;
    }

    /** markSupported()Z */
    public static int markSupported(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.u$e) self).f();
                    o0 = ((api.s7.u$e) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    i1 = ((api.s7.u$e) self).k;
                    i2 = i1 + 1;
                    ((api.s7.u$e) self).k = i2;
                    i0 = ((api.s7.p) o0).C(i1);
                    i0 = i0 & 255;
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
                    ((api.java.lang.Object) arg1).$getClass();
                    if (arg2 < 0) { block = 4; continue; }
                case 1:
                    if (arg3 < 0) { block = 4; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - arg2;
                    if (arg3 > i0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.s7.u$e) self).m(arg1, arg2, arg3);
                    return iA1;
                case 4:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.s7.u$e) self).i();
                        i0 = ((api.s7.u$e) self).m;
                        i1 = 0;
                        o1 = null;
                        i2 = 0;
                        o2 = null;
                        ((api.s7.u$e) self).m(o1, i2, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    l0 = 2147483647L;
                    i2 = Long.compare(arg1, l0);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    arg1 = l0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    iA1 = (int) arg1;
                    iA2 = 0;
                    oA2 = null;
                    iA1 = ((api.s7.u$e) self).m(oA2, i0, iA1);
                    arg1 = (long) iA1;
                    return arg1;
                case 4:
                    oA1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    ((api.java.lang.IndexOutOfBoundsException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }
}
