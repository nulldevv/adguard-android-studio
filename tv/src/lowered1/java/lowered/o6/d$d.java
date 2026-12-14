package lowered.o6;

/** o6.d$d */
public final class d$d {
    /** Lo6/d; */
    public Object e;
    public int i;
    public int j;
    public int k;

    /** <init>(Lo6/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "map";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o6.d$d) self).e = arg1;
        i0 = -1;
        ((api.o6.d$d) self).j = i0;
        iA1 = api.o6.d.e(arg1);
        ((api.o6.d$d) self).k = iA1;
        ((api.o6.d$d) self).e();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.d$d) self).e;
                    i0 = api.o6.d.e(o0);
                    i1 = ((api.o6.d$d) self).k;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o6.d$d) self).i;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o6.d$d) self).j;
        return i0;
    }

    /** d()Lo6/d; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.d$d) self).e;
        return o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.d$d) self).i;
                    o1 = ((api.o6.d$d) self).e;
                    i1 = api.o6.d.d(o1);
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.o6.d$d) self).e;
                    o0 = api.o6.d.g(o0);
                    i1 = ((api.o6.d$d) self).i;
                    i0 = ((int[]) o0)[i1];
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    i1 = i1 + 1;
                    ((api.o6.d$d) self).i = i1;
                    block = 0; continue;
                case 3:
                    return;
            }
        }
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        ((api.o6.d$d) self).i = arg1;
        return;
    }

    /** h(I)V */
    public static void h(Object self, int arg1) throws Throwable {
        ((api.o6.d$d) self).j = arg1;
        return;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.d$d) self).i;
                    o1 = ((api.o6.d$d) self).e;
                    i1 = api.o6.d.d(o1);
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.d$d) self).a();
                    i0 = ((api.o6.d$d) self).j;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.o6.d$d) self).e;
                    ((api.o6.d) o0).m();
                    o0 = ((api.o6.d$d) self).e;
                    i2 = ((api.o6.d$d) self).j;
                    api.o6.d.i(o0, i2);
                    ((api.o6.d$d) self).j = i1;
                    o0 = ((api.o6.d$d) self).e;
                    i0 = api.o6.d.e(o0);
                    ((api.o6.d$d) self).k = i0;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Call next() before removing element from the iterator.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
