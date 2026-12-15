package lowered.f7;

/** AbstractList.kt (f7.c) */
public abstract class AbstractList {
    /** Lf7/c$a; */
    public static Object e;

    /** get(I)Ljava/lang/Object; */
    public abstract Object get(int index);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f7.AbstractList$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f7.AbstractList$a) o0).$init(o1);
        api.f7.AbstractList.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.f7.AbstractCollection) self).$init();
        return;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(arg2);
        throw (Throwable) oA1;
    }

    /** addAll(ILjava/util/Collection;)Z */
    public static int addAll(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(arg2);
        throw (Throwable) oA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (other != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = (other instanceof api.java.util.List ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    other = null;
                    return iA1;
                case 4:
                    o0 = api.f7.AbstractList.e;
                    other = bridge.Runtime.cast(other, api.java.util.Collection.class);
                    iA1 = ((api.f7.AbstractList$a) o0).f(self, other);
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.f7.AbstractList.e;
        i0 = ((api.f7.AbstractList$a) o0).g(self);
        return i0;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.List) self).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, element);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = -1;
                case 6:
                    return i1;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.AbstractList$b.$allocate();
        ((api.f7.AbstractList$b) o0).$init(self);
        return o0;
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) self).size();
                    o0 = ((api.java.util.List) self).listIterator(i0);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, element);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    iA1 = ((api.java.util.ListIterator) o0).nextIndex();
                    block = 5; continue;
                case 4:
                    iA1 = -1;
                case 5:
                    return iA1;
            }
        }
    }

    /** listIterator()Ljava/util/ListIterator; */
    public static Object listIterator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f7.AbstractList$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f7.AbstractList$c) o0).$init(self, i1);
        return o0;
    }

    /** listIterator(I)Ljava/util/ListIterator; */
    public static Object listIterator2(Object self, int index) throws Throwable {
        Object o0 = null;
        o0 = api.f7.AbstractList$c.$allocate();
        ((api.f7.AbstractList$c) o0).$init(self, index);
        return o0;
    }

    /** remove(I)Ljava/lang/Object; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
        throw (Throwable) oA1;
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) oA1).$init(arg2);
        throw (Throwable) oA1;
    }

    /** subList(II)Ljava/util/List; */
    public static Object subList(Object self, int fromIndex, int toIndex) throws Throwable {
        Object o0 = null;
        o0 = api.f7.AbstractList$d.$allocate();
        ((api.f7.AbstractList$d) o0).$init(self, fromIndex, toIndex);
        return o0;
    }
}
