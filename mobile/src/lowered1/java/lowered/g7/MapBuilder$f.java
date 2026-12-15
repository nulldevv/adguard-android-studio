package lowered.g7;

/** MapBuilder.kt (g7.f) */
public final class MapBuilder$f {
    /** Lg7/d; */
    public Object backing;

    /** <init>(Lg7/d;)V */
    public static void initialize(Object self, Object backing) throws Throwable {
        Object o0 = null;
        o0 = "backing";
        api.kotlin.jvm.internal.Intrinsics.g(backing, o0);
        ((api.f7.AbstractMutableSet) self).$init();
        ((api.g7.MapBuilder$f) self).backing = backing;
        return;
    }

    /** a()I */
    public static int getSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.MapBuilder$f) self).backing;
        i0 = ((api.g7.d) o0).size();
        return i0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object element) throws Throwable {
        element = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) element).$init();
        throw (Throwable) element;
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

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.MapBuilder$f) self).backing;
        ((api.g7.d) o0).clear();
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object element) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.g7.MapBuilder$f) self).backing;
        iA1 = ((api.g7.d) o0).containsKey(element);
        return iA1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.MapBuilder$f) self).backing;
        i0 = ((api.g7.d) o0).isEmpty();
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.MapBuilder$f) self).backing;
        o0 = ((api.g7.d) o0).E();
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object element) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.MapBuilder$f) self).backing;
                    iA1 = ((api.g7.d) o0).N(element);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    element = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object elements) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.Intrinsics.g(elements, o0);
        o0 = ((api.g7.MapBuilder$f) self).backing;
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
        o0 = ((api.g7.MapBuilder$f) self).backing;
        ((api.g7.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$retainAll(elements);
        return iA1;
    }
}
