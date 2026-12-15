package lowered.n6;

/** Collections.kt (n6.g) */
public final class Collections$g {
    /** [Ljava/lang/Object; */
    public Object[] values;
    public boolean isVarargs;

    /** <init>([Ljava/lang/Object;Z)V */
    public static void initialize(Object self, Object values, int isVarargs) throws Throwable {
        Object o0 = null;
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(values, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n6.Collections$g) self).values = values;
        ((api.n6.Collections$g) self).isVarargs = isVarargs;
        return;
    }

    /** a()I */
    public static int getSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.n6.Collections$g) self).values;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object element) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.n6.Collections$g) self).values;
        iA1 = api.n6.i.D(o0, element);
        return iA1;
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object elements) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.Intrinsics.f(elements, o0);
                    i0 = ((api.java.util.Collection) elements).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    elements = ((api.java.lang.Iterable) elements).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) elements).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) elements).next();
                    i0 = ((api.n6.Collections$g) self).contains(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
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
                    o0 = ((api.n6.Collections$g) self).values;
                    i0 = java.lang.reflect.Array.getLength(o0);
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
        o0 = ((api.n6.Collections$g) self).values;
        o0 = api.kotlin.jvm.internal.ArrayIterator$c.a(o0);
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.n6.Collections$g) self).getSize();
        return i0;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.n6.Collections$g) self).values;
        i1 = ((api.n6.Collections$g) self).isVarargs;
        o0 = api.n6.CollectionsJVM.b(o0, i1);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "array";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.kotlin.jvm.internal.CollectionToArray.b(self, arg1);
        return arg1;
    }
}
