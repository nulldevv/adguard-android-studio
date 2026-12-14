package lowered.io.sentry;

/** io.sentry.f */
public final class f {
    /** [Ljava/lang/Object; */
    public transient Object[] e;
    public transient int i;
    public transient int j;
    public transient boolean k;
    public int l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 32;
        ((api.io.sentry.f) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.util.AbstractCollection) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.f) self).i = i0;
                    ((api.io.sentry.f) self).j = i0;
                    ((api.io.sentry.f) self).k = i0;
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    oA1 = new api.java.lang.Object[arg1];
                    ((api.io.sentry.f) self).e = oA1;
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                    ((api.io.sentry.f) self).l = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The size must be greater than 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** a(Lio/sentry/f;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.f) arg1).i;
        return iA0;
    }

    /** b(Lio/sentry/f;)Z */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.f) arg1).k;
        return iA0;
    }

    /** c(Lio/sentry/f;Z)Z */
    public static int c(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.f) arg1).k = arg2;
        return arg2;
    }

    /** d(Lio/sentry/f;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.f) arg1).j;
        return iA0;
    }

    /** e(Lio/sentry/f;I)I */
    public static int e(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.f) arg1).j = arg2;
        return arg2;
    }

    /** g(Lio/sentry/f;I)I */
    public static int g(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.f) arg1).m(arg2);
        return iA0;
    }

    /** h(Lio/sentry/f;)[Ljava/lang/Object; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.f) arg1).e;
        return arg1;
    }

    /** j(Lio/sentry/f;)I */
    public static int j(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.f) arg1).l;
        return iA0;
    }

    /** k(Lio/sentry/f;I)I */
    public static int k(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.f) arg1).l(arg2);
        return iA0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.io.sentry.f) self).o();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.io.sentry.f) self).remove();
                case 3:
                    o0 = ((api.io.sentry.f) self).e;
                    i1 = ((api.io.sentry.f) self).j;
                    i2 = i1 + 1;
                    ((api.io.sentry.f) self).j = i2;
                    ((Object[]) o0)[i1] = arg1;
                    iA1 = ((api.io.sentry.f) self).l;
                    if (i2 < iA1) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.io.sentry.f) self).j = iA1;
                case 5:
                    iA1 = ((api.io.sentry.f) self).j;
                    i0 = ((api.io.sentry.f) self).i;
                    i1 = 1;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    ((api.io.sentry.f) self).k = i1;
                case 7:
                    return i1;
                case 8:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "Attempted to add null object to queue";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.f) self).k = i0;
        ((api.io.sentry.f) self).i = i0;
        ((api.io.sentry.f) self).j = i0;
        o0 = ((api.io.sentry.f) self).e;
        i1 = 0;
        o1 = null;
        api.java.util.Arrays.fill(o0, o1);
        return;
    }

    /** element()Ljava/lang/Object; */
    public static Object element(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.f) self).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.f) self).peek();
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    o1 = "queue is empty";
                    ((api.java.util.NoSuchElementException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.f) self).size();
                    if (i0 != 0) { block = 2; continue; }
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

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.f$a.$allocate();
        ((api.io.sentry.f$a) o0).$init(self);
        return o0;
    }

    /** l(I)I */
    public static int l(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + -1;
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.f) self).l;
                    arg1 = arg1 + -1;
                case 2:
                    return arg1;
            }
        }
    }

    /** m(I)I */
    public static int m(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + 1;
                    i0 = ((api.io.sentry.f) self).l;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                case 2:
                    return arg1;
            }
        }
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.f) self).size();
                    i1 = ((api.io.sentry.f) self).l;
                    if (i0 != i1) { block = 2; continue; }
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

    /** offer(Ljava/lang/Object;)Z */
    public static int offer(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.io.sentry.f) self).add(arg1);
        return iA1;
    }

    /** peek()Ljava/lang/Object; */
    public static Object peek(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.f) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.f) self).e;
                    i1 = ((api.io.sentry.f) self).i;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
            }
        }
    }

    /** poll()Ljava/lang/Object; */
    public static Object poll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.f) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.f) self).remove();
                    return o0;
            }
        }
    }

    /** remove()Ljava/lang/Object; */
    public static Object remove(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.f) self).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.io.sentry.f) self).e;
                    i1 = ((api.io.sentry.f) self).i;
                    o2 = ((Object[]) o0)[i1];
                    if (o2 == null) { block = 5; continue; }
                case 2:
                    i3 = i1 + 1;
                    ((api.io.sentry.f) self).i = i3;
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o0)[i1] = o4;
                    i0 = ((api.io.sentry.f) self).l;
                    i1 = 0;
                    o1 = null;
                    if (i3 < i0) { block = 4; continue; }
                case 3:
                    ((api.io.sentry.f) self).i = i1;
                case 4:
                    ((api.io.sentry.f) self).k = i1;
                case 5:
                    return o2;
                case 6:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    o1 = "queue is empty";
                    ((api.java.util.NoSuchElementException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.f) self).j;
                    i1 = ((api.io.sentry.f) self).i;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i2 = ((api.io.sentry.f) self).l;
                    i2 = i2 - i1;
                    i2 = i2 + i0;
                    block = 8; continue;
                case 2:
                    if (i0 != i1) { block = 7; continue; }
                case 3:
                    i0 = ((api.io.sentry.f) self).k;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.io.sentry.f) self).l;
                case 5:
                    i2 = i0;
                    block = 8; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 7:
                    i2 = i0 - i1;
                case 8:
                    return i2;
            }
        }
    }
}
