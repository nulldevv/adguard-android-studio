package lowered.o6;

/** ListBuilder.kt (o6.b) */
public final class b {
    /** Lo6/b$a; */
    public static Object n;
    /** Lo6/b; */
    public static Object o;
    /** [Ljava/lang/Object; */
    public Object[] array;
    public int offset;
    public int length;
    public boolean isReadOnly;
    /** Lo6/b; */
    public Object backing;
    /** Lo6/b; */
    public Object root;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o6.ListBuilder$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o6.ListBuilder$a) o0).$init(o1);
        api.o6.b.n = o0;
        o0 = api.o6.b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o6.b) o0).$init(i1);
        i1 = 1;
        ((api.o6.b) o0).isReadOnly = i1;
        api.o6.b.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 10;
        ((api.o6.b) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int initialCapacity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o1 = api.o6.ListBuilder$c.d(initialCapacity);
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
        ((api.o6.b) o0).$init(o1, i2, i3, i4, o5, o6);
        return;
    }

    /** <init>([Ljava/lang/Object;IIZLo6/b;Lo6/b;)V */
    public static void initialize$3(Object self, Object array, int offset, int length, int isReadOnly, Object backing, Object root) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.n6.AbstractMutableList) self).$init();
                    ((api.o6.b) self).array = array;
                    ((api.o6.b) self).offset = offset;
                    ((api.o6.b) self).length = length;
                    ((api.o6.b) self).isReadOnly = isReadOnly;
                    ((api.o6.b) self).backing = backing;
                    ((api.o6.b) self).root = root;
                    if (backing == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.util.AbstractList) backing).modCount;
                    ((api.java.util.AbstractList) self).modCount = iA1;
                case 2:
                    return;
            }
        }
    }

    /** c(Lo6/b;)[Ljava/lang/Object; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.o6.b) arg1).array;
        return arg1;
    }

    /** d(Lo6/b;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.o6.b) arg1).length;
        return iA0;
    }

    /** e(Lo6/b;)I */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.AbstractList) arg1).modCount;
        return iA0;
    }

    /** g(Lo6/b;)I */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.o6.b) arg1).offset;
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
                    o0 = ((api.o6.b) self).root;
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
    public static int getSize(Object self) throws Throwable {
        int i0 = 0;
        ((api.o6.b) self).l();
        i0 = ((api.o6.b) self).length;
        return i0;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int index, Object element) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.o6.b) self).p();
        ((api.o6.b) self).l();
        o0 = api.n6.AbstractList.e;
        i1 = ((api.o6.b) self).length;
        ((api.n6.AbstractList$a) o0).c(index, i1);
        i0 = ((api.o6.b) self).offset;
        i0 = i0 + index;
        ((api.o6.b) self).j(i0, element);
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add2(Object self, Object element) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.o6.b) self).p();
        ((api.o6.b) self).l();
        i0 = ((api.o6.b) self).offset;
        i1 = ((api.o6.b) self).length;
        i0 = i0 + i1;
        ((api.o6.b) self).j(i0, element);
        iA1 = 1;
        return iA1;
    }

    /** addAll(ILjava/util/Collection;)Z */
    public static int addAll(Object self, int index, Object elements) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    ((api.o6.b) self).p();
                    ((api.o6.b) self).l();
                    o0 = api.n6.AbstractList.e;
                    i1 = ((api.o6.b) self).length;
                    ((api.n6.AbstractList$a) o0).c(index, i1);
                    i0 = ((api.java.util.Collection) elements).size();
                    i1 = ((api.o6.b) self).offset;
                    i1 = i1 + index;
                    ((api.o6.b) self).h(i1, elements, i0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    index = 1;
                    block = 3; continue;
                case 2:
                    index = 0;
                    oA1 = null;
                case 3:
                    return index;
            }
        }
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll2(Object self, Object elements) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    ((api.o6.b) self).p();
                    ((api.o6.b) self).l();
                    i0 = ((api.java.util.Collection) elements).size();
                    i1 = ((api.o6.b) self).offset;
                    i2 = ((api.o6.b) self).length;
                    i1 = i1 + i2;
                    ((api.o6.b) self).h(i1, elements, i0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    elements = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** b(I)Ljava/lang/Object; */
    public static Object b(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        ((api.o6.b) self).p();
        ((api.o6.b) self).l();
        o0 = api.n6.AbstractList.e;
        i1 = ((api.o6.b) self).length;
        ((api.n6.AbstractList$a) o0).b(index, i1);
        i0 = ((api.o6.b) self).offset;
        i0 = i0 + index;
        oA1 = ((api.o6.b) self).x(i0);
        return oA1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        ((api.o6.b) self).p();
        ((api.o6.b) self).l();
        i0 = ((api.o6.b) self).offset;
        i1 = ((api.o6.b) self).length;
        ((api.o6.b) self).y(i0, i1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.b) self).l();
                    if (other == self) { block = 5; continue; }
                case 1:
                    i0 = (other instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    other = bridge.Runtime.cast(other, api.java.util.List.class);
                    iA1 = ((api.o6.b) self).q(other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        ((api.o6.b) self).l();
        o0 = api.n6.AbstractList.e;
        i1 = ((api.o6.b) self).length;
        ((api.n6.AbstractList$a) o0).b(index, i1);
        o0 = ((api.o6.b) self).array;
        i1 = ((api.o6.b) self).offset;
        i1 = i1 + index;
        oA1 = ((Object[]) o0)[i1];
        return oA1;
    }

    /** h(ILjava/util/Collection;I)V */
    public static void h(Object self, int arg1, Object elements, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.b) self).w();
                    o0 = ((api.o6.b) self).backing;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o6.b) o0).h(arg1, elements, arg3);
                    oA1 = ((api.o6.b) self).backing;
                    oA1 = ((api.o6.b) oA1).array;
                    ((api.o6.b) self).array = oA1;
                    arg1 = ((api.o6.b) self).length;
                    arg1 = arg1 + arg3;
                    ((api.o6.b) self).length = arg1;
                    block = 5; continue;
                case 2:
                    ((api.o6.b) self).t(arg1, arg3);
                    elements = ((api.java.util.Collection) elements).iterator();
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= arg3) { block = 5; continue; }
                case 4:
                    o1 = ((api.o6.b) self).array;
                    i2 = arg1 + i0;
                    o3 = ((api.java.util.Iterator) elements).next();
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
        ((api.o6.b) self).l();
        o0 = ((api.o6.b) self).array;
        i1 = ((api.o6.b) self).offset;
        i2 = ((api.o6.b) self).length;
        i0 = api.o6.ListBuilder$c.b(o0, i1, i2);
        return i0;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.b) self).l();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.o6.b) self).length;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.o6.b) self).array;
                    i2 = ((api.o6.b) self).offset;
                    i2 = i2 + i0;
                    o1 = ((Object[]) o1)[i2];
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, element);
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
                    ((api.o6.b) self).l();
                    i0 = ((api.o6.b) self).length;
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
        o0 = ((api.o6.b) self).listIterator(i0);
        return o0;
    }

    /** j(ILjava/lang/Object;)V */
    public static void j(Object self, int arg1, Object element) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.b) self).w();
                    o0 = ((api.o6.b) self).backing;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.o6.b) o0).j(arg1, element);
                    oA1 = ((api.o6.b) self).backing;
                    oA1 = ((api.o6.b) oA1).array;
                    ((api.o6.b) self).array = oA1;
                    arg1 = ((api.o6.b) self).length;
                    arg1 = arg1 + i1;
                    ((api.o6.b) self).length = arg1;
                    block = 3; continue;
                case 2:
                    ((api.o6.b) self).t(arg1, i1);
                    o0 = ((api.o6.b) self).array;
                    ((Object[]) o0)[arg1] = element;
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
                    o0 = ((api.o6.b) self).backing;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    ((api.o6.b) self).p();
                    i0 = 1;
                    ((api.o6.b) self).isReadOnly = i0;
                    i0 = ((api.o6.b) self).length;
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = self;
                    block = 4; continue;
                case 3:
                    o0 = api.o6.b.o;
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
    public static int lastIndexOf(Object self, Object element) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.b) self).l();
                    i0 = ((api.o6.b) self).length;
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.o6.b) self).array;
                    i2 = ((api.o6.b) self).offset;
                    i2 = i2 + i0;
                    o1 = ((Object[]) o1)[i2];
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, element);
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
        o0 = ((api.o6.b) self).listIterator(i0);
        return o0;
    }

    /** listIterator(I)Ljava/util/ListIterator; */
    public static Object listIterator2(Object self, int index) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.o6.b) self).l();
        o0 = api.n6.AbstractList.e;
        i1 = ((api.o6.b) self).length;
        ((api.n6.AbstractList$a) o0).c(index, i1);
        o0 = api.o6.ListBuilder$b.$allocate();
        ((api.o6.ListBuilder$b) o0).$init(self, index);
        return o0;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.b) self).isEffectivelyReadOnly();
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

    /** q(Ljava/util/List;)Z */
    public static int q(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.o6.b) self).array;
        i1 = ((api.o6.b) self).offset;
        i2 = ((api.o6.b) self).length;
        iA1 = api.o6.ListBuilder$c.a(o0, i1, i2, other);
        return iA1;
    }

    /** r(I)V */
    public static void r(Object self, int minCapacity) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (minCapacity < 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.o6.b) self).array;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (minCapacity <= i1) { block = 3; continue; }
                case 2:
                    o1 = api.n6.AbstractList.e;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    minCapacity = ((api.n6.AbstractList$a) o1).e(i0, minCapacity);
                    o0 = ((api.o6.b) self).array;
                    oA1 = api.o6.ListBuilder$c.e(o0, minCapacity);
                    ((api.o6.b) self).array = oA1;
                case 3:
                    return;
                case 4:
                    oA1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object element) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o6.b) self).p();
                    ((api.o6.b) self).l();
                    iA1 = ((api.o6.b) self).indexOf(element);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    ((api.n6.AbstractMutableList) self).remove(iA1);
                case 2:
                    if (iA1 < 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    element = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object elements) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    ((api.o6.b) self).p();
                    ((api.o6.b) self).l();
                    i0 = ((api.o6.b) self).offset;
                    i1 = ((api.o6.b) self).length;
                    i2 = 0;
                    o2 = null;
                    iA1 = ((api.o6.b) self).z(i0, i1, elements, i2);
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    i2 = 1;
                case 2:
                    return i2;
            }
        }
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object elements) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    ((api.o6.b) self).p();
                    ((api.o6.b) self).l();
                    i0 = ((api.o6.b) self).offset;
                    i1 = ((api.o6.b) self).length;
                    i2 = 1;
                    iA1 = ((api.o6.b) self).z(i0, i1, elements, i2);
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

    /** s(I)V */
    public static void s(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.o6.b) self).length;
        i0 = i0 + arg1;
        ((api.o6.b) self).r(i0);
        return;
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int index, Object element) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        ((api.o6.b) self).p();
        ((api.o6.b) self).l();
        o0 = api.n6.AbstractList.e;
        i1 = ((api.o6.b) self).length;
        ((api.n6.AbstractList$a) o0).b(index, i1);
        o0 = ((api.o6.b) self).array;
        i1 = ((api.o6.b) self).offset;
        i2 = i1 + index;
        o2 = ((Object[]) o0)[i2];
        i1 = i1 + index;
        ((Object[]) o0)[i1] = element;
        return o2;
    }

    /** subList(II)Ljava/util/List; */
    public static Object subList(Object self, int fromIndex, int toIndex) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, o8 = null, oA1 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n6.AbstractList.e;
                    i1 = ((api.o6.b) self).length;
                    ((api.n6.AbstractList$a) o0).d(fromIndex, toIndex, i1);
                    o0 = api.o6.b.$allocate();
                    o3 = ((api.o6.b) self).array;
                    i1 = ((api.o6.b) self).offset;
                    i4 = i1 + fromIndex;
                    i5 = toIndex - fromIndex;
                    i6 = ((api.o6.b) self).isReadOnly;
                    oA1 = ((api.o6.b) self).root;
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    o8 = self;
                    block = 3; continue;
                case 2:
                    o8 = oA1;
                case 3:
                    o2 = o0;
                    o7 = self;
                    ((api.o6.b) o2).$init(o3, i4, i5, i6, o7, o8);
                    return o0;
            }
        }
    }

    /** t(II)V */
    public static void t(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.o6.b) self).s(arg2);
        o0 = ((api.o6.b) self).array;
        i1 = ((api.o6.b) self).offset;
        i2 = ((api.o6.b) self).length;
        i1 = i1 + i2;
        i2 = arg1 + arg2;
        api.n6.i.h(o0, o0, i2, arg1, i1);
        arg1 = ((api.o6.b) self).length;
        arg1 = arg1 + arg2;
        ((api.o6.b) self).length = arg1;
        return;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.o6.b) self).l();
        o0 = ((api.o6.b) self).array;
        i1 = ((api.o6.b) self).offset;
        i2 = ((api.o6.b) self).length;
        i2 = i2 + i1;
        o0 = api.n6.i.l(o0, i1, i2);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray2(Object self, Object destination) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.f(destination, o0);
                    ((api.o6.b) self).l();
                    i0 = java.lang.reflect.Array.getLength(destination);
                    i1 = ((api.o6.b) self).length;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.o6.b) self).array;
                    i2 = ((api.o6.b) self).offset;
                    i1 = i1 + i2;
                    destination = ((api.java.lang.Object) destination).$getClass();
                    destination = api.java.util.Arrays.copyOfRange(o0, i2, i1, destination);
                    o0 = "copyOfRange(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(destination, o0);
                    return destination;
                case 2:
                    o0 = ((api.o6.b) self).array;
                    i2 = ((api.o6.b) self).offset;
                    i1 = i1 + i2;
                    i3 = 0;
                    o3 = null;
                    api.n6.i.h(o0, destination, i3, i2, i1);
                    i0 = ((api.o6.b) self).length;
                    destination = api.n6.q.g(i0, destination);
                    return destination;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        ((api.o6.b) self).l();
        o0 = ((api.o6.b) self).array;
        i1 = ((api.o6.b) self).offset;
        i2 = ((api.o6.b) self).length;
        o0 = api.o6.ListBuilder$c.c(o0, i1, i2, self);
        return o0;
    }

    /** v()Z */
    public static int isEffectivelyReadOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o6.b) self).isReadOnly;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.o6.b) self).root;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.o6.b) o0).isReadOnly;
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
                    ((api.o6.b) self).w();
                    o0 = ((api.o6.b) self).backing;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.o6.b) o0).x(arg1);
                    i0 = ((api.o6.b) self).length;
                    i0 = i0 + -1;
                    ((api.o6.b) self).length = i0;
                    return oA1;
                case 2:
                    o0 = ((api.o6.b) self).array;
                    o1 = ((Object[]) o0)[arg1];
                    i2 = arg1 + 1;
                    i3 = ((api.o6.b) self).offset;
                    i4 = ((api.o6.b) self).length;
                    i3 = i3 + i4;
                    api.n6.i.h(o0, o0, arg1, i2, i3);
                    oA1 = ((api.o6.b) self).array;
                    i0 = ((api.o6.b) self).offset;
                    i2 = ((api.o6.b) self).length;
                    i0 = i0 + i2;
                    i0 = i0 + -1;
                    api.o6.ListBuilder$c.f(oA1, i0);
                    arg1 = ((api.o6.b) self).length;
                    arg1 = arg1 + -1;
                    ((api.o6.b) self).length = arg1;
                    return o1;
            }
        }
    }

    /** y(II)V */
    public static void y(Object self, int rangeOffset, int rangeLength) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (rangeLength <= 0) { block = 2; continue; }
                case 1:
                    ((api.o6.b) self).w();
                case 2:
                    o0 = ((api.o6.b) self).backing;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.o6.b) o0).y(rangeOffset, rangeLength);
                    block = 5; continue;
                case 4:
                    o0 = ((api.o6.b) self).array;
                    i1 = rangeOffset + rangeLength;
                    i2 = ((api.o6.b) self).length;
                    api.n6.i.h(o0, o0, rangeOffset, i1, i2);
                    oA1 = ((api.o6.b) self).array;
                    i0 = ((api.o6.b) self).length;
                    i1 = i0 - rangeLength;
                    api.o6.ListBuilder$c.g(oA1, i1, i0);
                case 5:
                    rangeOffset = ((api.o6.b) self).length;
                    rangeOffset = rangeOffset - rangeLength;
                    ((api.o6.b) self).length = rangeOffset;
                    return;
            }
        }
    }

    /** z(IILjava/util/Collection;Z)I */
    public static int z(Object self, int rangeOffset, int rangeLength, Object elements, int retain) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.b) self).backing;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    rangeOffset = ((api.o6.b) o0).z(rangeOffset, rangeLength, elements, retain);
                    block = 8; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    if (i0 >= rangeLength) { block = 7; continue; }
                case 4:
                    o2 = ((api.o6.b) self).array;
                    i3 = rangeOffset + i0;
                    o2 = ((Object[]) o2)[i3];
                    i2 = ((api.java.util.Collection) elements).contains(o2);
                    if (i2 != retain) { block = 6; continue; }
                case 5:
                    o2 = ((api.o6.b) self).array;
                    i4 = i1 + 1;
                    i1 = i1 + rangeOffset;
                    i0 = i0 + 1;
                    o3 = ((Object[]) o2)[i3];
                    ((Object[]) o2)[i1] = o3;
                    i1 = i4;
                    block = 3; continue;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    iA3 = rangeLength - i1;
                    oA4 = ((api.o6.b) self).array;
                    rangeLength = rangeLength + rangeOffset;
                    i0 = ((api.o6.b) self).length;
                    rangeOffset = rangeOffset + i1;
                    api.n6.i.h(oA4, oA4, rangeOffset, rangeLength, i0);
                    oA1 = ((api.o6.b) self).array;
                    rangeLength = ((api.o6.b) self).length;
                    retain = rangeLength - iA3;
                    api.o6.ListBuilder$c.g(oA1, retain, rangeLength);
                    rangeOffset = iA3;
                case 8:
                    if (rangeOffset <= 0) { block = 10; continue; }
                case 9:
                    ((api.o6.b) self).w();
                case 10:
                    rangeLength = ((api.o6.b) self).length;
                    rangeLength = rangeLength - rangeOffset;
                    ((api.o6.b) self).length = rangeLength;
                    return rangeOffset;
            }
        }
    }
}
