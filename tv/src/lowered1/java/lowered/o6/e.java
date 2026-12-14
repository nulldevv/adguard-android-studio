package lowered.o6;

/** o6.e */
public final class e {
    /** Lo6/d; */
    public Object e;

    /** <init>(Lo6/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "backing";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.o6.a) self).$init();
        ((api.o6.e) self).e = arg1;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o6.e) self).e;
        i0 = ((api.o6.d) o0).size();
        return i0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        iA1 = ((api.o6.e) self).e(arg1);
        return iA1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "elements";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** c(Ljava/util/Map$Entry;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "element";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.o6.e) self).e;
        iA1 = ((api.o6.d) o0).q(arg1);
        return iA1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.e) self).e;
        ((api.o6.d) o0).clear();
        return;
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.o6.e) self).e;
        iA1 = ((api.o6.d) o0).p(arg1);
        return iA1;
    }

    /** d(Ljava/util/Map$Entry;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "element";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.o6.e) self).e;
        iA1 = ((api.o6.d) o0).L(arg1);
        return iA1;
    }

    /** e(Ljava/util/Map$Entry;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "element";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o6.e) self).e;
        i0 = ((api.o6.d) o0).isEmpty();
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.e) self).e;
        o0 = ((api.o6.d) o0).u();
        return o0;
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.o6.e) self).e;
        ((api.o6.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$removeAll(arg1);
        return iA1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.o6.e) self).e;
        ((api.o6.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$retainAll(arg1);
        return iA1;
    }
}
