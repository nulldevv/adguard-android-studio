package lowered.g7;

/** g7.b */
public final class b {
    /** Lg7/b$a; */
    public static Object n;
    /** Lg7/b; */
    public static Object o;
    /** [Ljava/lang/Object; */
    public Object[] e;
    public int i;
    public int j;
    public boolean k;
    /** Lg7/b; */
    public Object l;
    /** Lg7/b; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g7.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g7.b$a) o0).$init(o1);
        api.g7.b.n = o0;
        o0 = api.g7.b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g7.b) o0).$init(i1);
        i1 = 1;
        ((api.g7.b) o0).k = i1;
        api.g7.b.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 10;
        ((api.g7.b) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o1 = api.g7.c.d(arg1);
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.g7.b) o0).$init(o1, i2, i3, i4, o5, o6);
        return;
    }

    /** <init>([Ljava/lang/Object;IIZLg7/b;Lg7/b;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.f7.e) self).$init();
                    ((api.g7.b) self).e = arg1;
                    ((api.g7.b) self).i = arg2;
                    ((api.g7.b) self).j = arg3;
                    ((api.g7.b) self).k = arg4;
                    ((api.g7.b) self).l = arg5;
                    ((api.g7.b) self).m = arg6;
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.util.AbstractList) arg5).modCount;
                    ((api.java.util.AbstractList) self).modCount = iA1;
                case 2:
                    return;
            }
        }
    }

    /** c(Lg7/b;)[Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.g7.b) arg1).e;
        return arg1;
    }

    /** d(Lg7/b;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.g7.b) arg1).j;
        return iA0;
    }

    /** e(Lg7/b;)I */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.AbstractList) arg1).modCount;
        return iA0;
    }

    /** g(Lg7/b;)I */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.g7.b) arg1).i;
        return iA0;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.b) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.AbstractList) o0).modCount;
                    i1 = ((api.java.util.AbstractList) self).modCount;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.util.ConcurrentModificationException.$allocate();
                    ((api.java.util.ConcurrentModificationException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        ((api.g7.b) self).l();
        i0 = ((api.g7.b) self).j;
        return i0;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.g7.b) self).m();
        ((api.g7.b) self).l();
        o0 = api.f7.c.e;
        i1 = ((api.g7.b) self).j;
        ((api.f7.c$a) o0).c(arg1, i1);
        i0 = ((api.g7.b) self).i;
        i0 = i0 + arg1;
        ((api.g7.b) self).j(i0, arg2);
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.g7.b) self).m();
        ((api.g7.b) self).l();
        i0 = ((api.g7.b) self).i;
        i1 = ((api.g7.b) self).j;
        i0 = i0 + i1;
        ((api.g7.b) self).j(i0, arg1);
        iA1 = 1;
        return iA1;
    }

    /** addAll(ILjava/util/Collection;)Z */
    public static int addAll(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.g7.b) self).m();
                    ((api.g7.b) self).l();
                    o0 = api.f7.c.e;
                    i1 = ((api.g7.b) self).j;
                    ((api.f7.c$a) o0).c(arg1, i1);
                    i0 = ((api.java.util.Collection) arg2).size();
                    i1 = ((api.g7.b) self).i;
                    i1 = i1 + arg1;
                    ((api.g7.b) self).h(i1, arg2, i0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.g7.b) self).m();
                    ((api.g7.b) self).l();
                    i0 = ((api.java.util.Collection) arg1).size();
                    i1 = ((api.g7.b) self).i;
                    i2 = ((api.g7.b) self).j;
                    i1 = i1 + i2;
                    ((api.g7.b) self).h(i1, arg1, i0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** b(I)Ljava/lang/Object; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        ((api.g7.b) self).m();
        ((api.g7.b) self).l();
        o0 = api.f7.c.e;
        i1 = ((api.g7.b) self).j;
        ((api.f7.c$a) o0).b(arg1, i1);
        i0 = ((api.g7.b) self).i;
        i0 = i0 + arg1;
        oA1 = ((api.g7.b) self).x(i0);
        return oA1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        ((api.g7.b) self).m();
        ((api.g7.b) self).l();
        i0 = ((api.g7.b) self).i;
        i1 = ((api.g7.b) self).j;
        ((api.g7.b) self).y(i0, i1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.b) self).l();
                    if (arg1 == self) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA1 = ((api.g7.b) self).o(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        ((api.g7.b) self).l();
        o0 = api.f7.c.e;
        i1 = ((api.g7.b) self).j;
        ((api.f7.c$a) o0).b(arg1, i1);
        o0 = ((api.g7.b) self).e;
        i1 = ((api.g7.b) self).i;
        i1 = i1 + arg1;
        oA1 = ((Object[]) o0)[i1];
        return oA1;
    }

    /** h(ILjava/util/Collection;I)V */
    public static void h(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.b) self).w();
                    o0 = ((api.g7.b) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.g7.b) o0).h(arg1, arg2, arg3);
                    oA1 = ((api.g7.b) self).l;
                    oA1 = ((api.g7.b) oA1).e;
                    ((api.g7.b) self).e = oA1;
                    arg1 = ((api.g7.b) self).j;
                    arg1 = arg1 + arg3;
                    ((api.g7.b) self).j = arg1;
                    block = 5; continue;
                case 2:
                    ((api.g7.b) self).t(arg1, arg3);
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= arg3) { block = 5; continue; }
                case 4:
                    o1 = ((api.g7.b) self).e;
                    i2 = arg1 + i0;
                    o3 = ((api.java.util.Iterator) arg2).next();
                    ((Object[]) o1)[i2] = o3;
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.g7.b) self).l();
        o0 = ((api.g7.b) self).e;
        i1 = ((api.g7.b) self).i;
        i2 = ((api.g7.b) self).j;
        i0 = api.g7.c.b(o0, i1, i2);
        return i0;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.b) self).l();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.g7.b) self).j;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.g7.b) self).e;
                    i2 = ((api.g7.b) self).i;
                    i2 = i2 + i0;
                    o1 = ((Object[]) o1)[i2];
                    i1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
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
                    ((api.g7.b) self).l();
                    i0 = ((api.g7.b) self).j;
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
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.g7.b) self).listIterator(i0);
        return o0;
    }

    /** j(ILjava/lang/Object;)V */
    public static void j(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.b) self).w();
                    o0 = ((api.g7.b) self).l;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.g7.b) o0).j(arg1, arg2);
                    oA1 = ((api.g7.b) self).l;
                    oA1 = ((api.g7.b) oA1).e;
                    ((api.g7.b) self).e = oA1;
                    arg1 = ((api.g7.b) self).j;
                    arg1 = arg1 + i1;
                    ((api.g7.b) self).j = arg1;
                    block = 3; continue;
                case 2:
                    ((api.g7.b) self).t(arg1, i1);
                    o0 = ((api.g7.b) self).e;
                    ((Object[]) o0)[arg1] = arg2;
                case 3:
                    return;
            }
        }
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.b) self).l;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    ((api.g7.b) self).m();
                    i0 = 1;
                    ((api.g7.b) self).k = i0;
                    i0 = ((api.g7.b) self).j;
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = self;
                    block = 4; continue;
                case 3:
                    o0 = api.g7.b.o;
                case 4:
                    return o0;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.b) self).l();
                    i0 = ((api.g7.b) self).j;
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.g7.b) self).e;
                    i2 = ((api.g7.b) self).i;
                    i2 = i2 + i0;
                    o1 = ((Object[]) o1)[i2];
                    i1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** listIterator()Ljava/util/ListIterator; */
    public static Object listIterator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.g7.b) self).listIterator(i0);
        return o0;
    }

    /** listIterator(I)Ljava/util/ListIterator; */
    public static Object listIterator$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.g7.b) self).l();
        o0 = api.f7.c.e;
        i1 = ((api.g7.b) self).j;
        ((api.f7.c$a) o0).c(arg1, i1);
        o0 = api.g7.b$b.$allocate();
        ((api.g7.b$b) o0).$init(self, arg1);
        return o0;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.b) self).u();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** o(Ljava/util/List;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.g7.b) self).e;
        i1 = ((api.g7.b) self).i;
        i2 = ((api.g7.b) self).j;
        iA1 = api.g7.c.a(o0, i1, i2, arg1);
        return iA1;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.g7.b) self).e;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    o1 = api.f7.c.e;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    arg1 = ((api.f7.c$a) o1).e(i0, arg1);
                    o0 = ((api.g7.b) self).e;
                    oA1 = api.g7.c.e(o0, arg1);
                    ((api.g7.b) self).e = oA1;
                case 3:
                    return;
                case 4:
                    oA1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** r(I)V */
    public static void r(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.g7.b) self).j;
        i0 = i0 + arg1;
        ((api.g7.b) self).q(i0);
        return;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.b) self).m();
                    ((api.g7.b) self).l();
                    iA1 = ((api.g7.b) self).indexOf(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    ((api.f7.e) self).remove(iA1);
                case 2:
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.g7.b) self).m();
                    ((api.g7.b) self).l();
                    i0 = ((api.g7.b) self).i;
                    i1 = ((api.g7.b) self).j;
                    i2 = 0;
                    o2 = null;
                    iA1 = ((api.g7.b) self).z(i0, i1, arg1, i2);
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    i2 = 1;
                case 2:
                    return i2;
            }
        }
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.g7.b) self).m();
                    ((api.g7.b) self).l();
                    i0 = ((api.g7.b) self).i;
                    i1 = ((api.g7.b) self).j;
                    i2 = 1;
                    iA1 = ((api.g7.b) self).z(i0, i1, arg1, i2);
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    return i2;
            }
        }
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        ((api.g7.b) self).m();
        ((api.g7.b) self).l();
        o0 = api.f7.c.e;
        i1 = ((api.g7.b) self).j;
        ((api.f7.c$a) o0).b(arg1, i1);
        o0 = ((api.g7.b) self).e;
        i1 = ((api.g7.b) self).i;
        i2 = i1 + arg1;
        o2 = ((Object[]) o0)[i2];
        i1 = i1 + arg1;
        ((Object[]) o0)[i1] = arg2;
        return o2;
    }

    /** subList(II)Ljava/util/List; */
    public static Object subList(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, o8 = null, oA1 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.c.e;
                    i1 = ((api.g7.b) self).j;
                    ((api.f7.c$a) o0).d(arg1, arg2, i1);
                    o0 = api.g7.b.$allocate();
                    o3 = ((api.g7.b) self).e;
                    i1 = ((api.g7.b) self).i;
                    i4 = i1 + arg1;
                    i5 = arg2 - arg1;
                    i6 = ((api.g7.b) self).k;
                    oA1 = ((api.g7.b) self).m;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    o8 = self;
                    block = 3; continue;
                case 2:
                    o8 = oA1;
                case 3:
                    o2 = o0;
                    o7 = self;
                    ((api.g7.b) o2).$init(o3, i4, i5, i6, o7, o8);
                    return o0;
            }
        }
    }

    /** t(II)V */
    public static void t(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.g7.b) self).r(arg2);
        o0 = ((api.g7.b) self).e;
        i1 = ((api.g7.b) self).i;
        i2 = ((api.g7.b) self).j;
        i1 = i1 + i2;
        i2 = arg1 + arg2;
        api.f7.i.h(o0, o0, i2, arg1, i1);
        arg1 = ((api.g7.b) self).j;
        arg1 = arg1 + arg2;
        ((api.g7.b) self).j = arg1;
        return;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.g7.b) self).l();
        o0 = ((api.g7.b) self).e;
        i1 = ((api.g7.b) self).i;
        i2 = ((api.g7.b) self).j;
        i2 = i2 + i1;
        o0 = api.f7.i.l(o0, i1, i2);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.g7.b) self).l();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.g7.b) self).j;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.g7.b) self).e;
                    i2 = ((api.g7.b) self).i;
                    i1 = i1 + i2;
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.java.util.Arrays.copyOfRange(o0, i2, i1, arg1);
                    o0 = "copyOfRange(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    return arg1;
                case 2:
                    o0 = ((api.g7.b) self).e;
                    i2 = ((api.g7.b) self).i;
                    i1 = i1 + i2;
                    i3 = 0;
                    o3 = null;
                    api.f7.i.h(o0, arg1, i3, i2, i1);
                    i0 = ((api.g7.b) self).j;
                    arg1 = api.f7.q.g(i0, arg1);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.g7.b) self).l();
        o0 = ((api.g7.b) self).e;
        i1 = ((api.g7.b) self).i;
        i2 = ((api.g7.b) self).j;
        o0 = api.g7.c.c(o0, i1, i2, self);
        return o0;
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g7.b) self).k;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.g7.b) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.g7.b) o0).k;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.AbstractList) self).modCount;
        i0 = i0 + 1;
        ((api.java.util.AbstractList) self).modCount = i0;
        return;
    }

    /** x(I)Ljava/lang/Object; */
    public static Object x(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.g7.b) self).w();
                    o0 = ((api.g7.b) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.g7.b) o0).x(arg1);
                    i0 = ((api.g7.b) self).j;
                    i0 = i0 + -1;
                    ((api.g7.b) self).j = i0;
                    return oA1;
                case 2:
                    o0 = ((api.g7.b) self).e;
                    o1 = ((Object[]) o0)[arg1];
                    i2 = arg1 + 1;
                    i3 = ((api.g7.b) self).i;
                    i4 = ((api.g7.b) self).j;
                    i3 = i3 + i4;
                    api.f7.i.h(o0, o0, arg1, i2, i3);
                    oA1 = ((api.g7.b) self).e;
                    i0 = ((api.g7.b) self).i;
                    i2 = ((api.g7.b) self).j;
                    i0 = i0 + i2;
                    i0 = i0 + -1;
                    api.g7.c.f(oA1, i0);
                    arg1 = ((api.g7.b) self).j;
                    arg1 = arg1 + -1;
                    ((api.g7.b) self).j = arg1;
                    return o1;
            }
        }
    }

    /** y(II)V */
    public static void y(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    ((api.g7.b) self).w();
                case 2:
                    o0 = ((api.g7.b) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.g7.b) o0).y(arg1, arg2);
                    block = 5; continue;
                case 4:
                    o0 = ((api.g7.b) self).e;
                    i1 = arg1 + arg2;
                    i2 = ((api.g7.b) self).j;
                    api.f7.i.h(o0, o0, arg1, i1, i2);
                    oA1 = ((api.g7.b) self).e;
                    i0 = ((api.g7.b) self).j;
                    i1 = i0 - arg2;
                    api.g7.c.g(oA1, i1, i0);
                case 5:
                    arg1 = ((api.g7.b) self).j;
                    arg1 = arg1 - arg2;
                    ((api.g7.b) self).j = arg1;
                    return;
            }
        }
    }

    /** z(IILjava/util/Collection;Z)I */
    public static int z(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.b) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.g7.b) o0).z(arg1, arg2, arg3, arg4);
                    block = 8; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    if (i0 >= arg2) { block = 7; continue; }
                case 4:
                    o2 = ((api.g7.b) self).e;
                    i3 = arg1 + i0;
                    o2 = ((Object[]) o2)[i3];
                    i2 = ((api.java.util.Collection) arg3).contains(o2);
                    if (i2 != arg4) { block = 6; continue; }
                case 5:
                    o2 = ((api.g7.b) self).e;
                    i4 = i1 + 1;
                    i1 = i1 + arg1;
                    i0 = i0 + 1;
                    o3 = ((Object[]) o2)[i3];
                    ((Object[]) o2)[i1] = o3;
                    i1 = i4;
                    block = 3; continue;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    iA3 = arg2 - i1;
                    oA4 = ((api.g7.b) self).e;
                    arg2 = arg2 + arg1;
                    i0 = ((api.g7.b) self).j;
                    arg1 = arg1 + i1;
                    api.f7.i.h(oA4, oA4, arg1, arg2, i0);
                    oA1 = ((api.g7.b) self).e;
                    arg2 = ((api.g7.b) self).j;
                    arg4 = arg2 - iA3;
                    api.g7.c.g(oA1, arg4, arg2);
                    arg1 = iA3;
                case 8:
                    if (arg1 <= 0) { block = 10; continue; }
                case 9:
                    ((api.g7.b) self).w();
                case 10:
                    arg2 = ((api.g7.b) self).j;
                    arg2 = arg2 - arg1;
                    ((api.g7.b) self).j = arg2;
                    return arg1;
            }
        }
    }
}
