package lowered.o6;

/** o6.f */
public final class f {
    /** Lo6/d; */
    public Object e;

    /** <init>(Lo6/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "backing";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.n6.f) self).$init();
        ((api.o6.f) self).e = arg1;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o6.f) self).e;
        i0 = ((api.o6.d) o0).size();
        return i0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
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

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.f) self).e;
        ((api.o6.d) o0).clear();
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.o6.f) self).e;
        iA1 = ((api.o6.d) o0).containsKey(arg1);
        return iA1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.o6.f) self).e;
        i0 = ((api.o6.d) o0).isEmpty();
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o6.f) self).e;
        o0 = ((api.o6.d) o0).E();
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o6.f) self).e;
                    iA1 = ((api.o6.d) o0).N(arg1);
                    if (iA1 < 0) { block = 2; continue; }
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

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.o6.f) self).e;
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
        o0 = ((api.o6.f) self).e;
        ((api.o6.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$retainAll(arg1);
        return iA1;
    }
}
