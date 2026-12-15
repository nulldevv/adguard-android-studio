package lowered.g7;

/** MapBuilder.kt (g7.e) */
public final class MapBuilder$e {
    /** Lg7/d; */
    public Object backing;

    /** <init>(Lg7/d;)V */
    public static void initialize(Object self, Object backing) throws Throwable {
        Object o0 = null;
        o0 = "backing";
        api.kotlin.jvm.internal.Intrinsics.g(backing, o0);
        ((api.g7.a) self).$init();
        ((api.g7.MapBuilder$e) self).backing = backing;
        return;
    }

    /** a()I */
    public static int getSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.MapBuilder$e) self).backing;
        i0 = ((api.g7.d) o0).size();
        return i0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        iA1 = ((api.g7.MapBuilder$e) self).e(arg1);
        return iA1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object elements) throws Throwable {
        Object o0 = null;
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.g(elements, o0);
        elements = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) elements).$init();
        throw (Throwable) elements;
    }

    /** c(Ljava/util/Map$Entry;)Z */
    public static int c(Object self, Object element) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "element";
        api.kotlin.jvm.internal.Intrinsics.g(element, o0);
        o0 = ((api.g7.MapBuilder$e) self).backing;
        iA1 = ((api.g7.d) o0).p(element);
        return iA1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.MapBuilder$e) self).backing;
        ((api.g7.d) o0).clear();
        return;
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object elements) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.g(elements, o0);
        o0 = ((api.g7.MapBuilder$e) self).backing;
        iA1 = ((api.g7.d) o0).o(elements);
        return iA1;
    }

    /** d(Ljava/util/Map$Entry;)Z */
    public static int d(Object self, Object element) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "element";
        api.kotlin.jvm.internal.Intrinsics.g(element, o0);
        o0 = ((api.g7.MapBuilder$e) self).backing;
        iA1 = ((api.g7.d) o0).L(element);
        return iA1;
    }

    /** e(Ljava/util/Map$Entry;)Z */
    public static int e(Object self, Object element) throws Throwable {
        Object o0 = null;
        o0 = "element";
        api.kotlin.jvm.internal.Intrinsics.g(element, o0);
        element = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) element).$init();
        throw (Throwable) element;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.MapBuilder$e) self).backing;
        i0 = ((api.g7.d) o0).isEmpty();
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.MapBuilder$e) self).backing;
        o0 = ((api.g7.d) o0).u();
        return o0;
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object elements) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.g(elements, o0);
        o0 = ((api.g7.MapBuilder$e) self).backing;
        ((api.g7.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$removeAll(elements);
        return iA1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object elements) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.g(elements, o0);
        o0 = ((api.g7.MapBuilder$e) self).backing;
        ((api.g7.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$retainAll(elements);
        return iA1;
    }
}
