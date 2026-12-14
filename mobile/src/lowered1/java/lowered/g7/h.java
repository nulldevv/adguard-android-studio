package lowered.g7;

/** g7.h */
public final class h {
    /** Lg7/h$a; */
    public static Object i;
    /** Lg7/h; */
    public static Object j;
    /** Lg7/d; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g7.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g7.h$a) o0).$init(o1);
        api.g7.h.i = o0;
        o0 = api.g7.h.$allocate();
        o1 = api.g7.d.u;
        o1 = ((api.g7.d$a) o1).e();
        ((api.g7.h) o0).$init(o1);
        api.g7.h.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g7.d.$allocate();
        ((api.g7.d) o0).$init();
        ((api.g7.h) self).$init(o0);
        return;
    }

    /** <init>(Lg7/d;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "backing";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.f7.f) self).$init();
        ((api.g7.h) self).e = arg1;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.h) self).e;
        i0 = ((api.g7.d) o0).size();
        return i0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.h) self).e;
                    iA1 = ((api.g7.d) o0).j(arg1);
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

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.g7.h) self).e;
        ((api.g7.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$addAll(arg1);
        return iA1;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g7.h) self).e;
                    ((api.g7.d) o0).l();
                    i0 = ((api.f7.f) self).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.g7.h.j;
                case 3:
                    return o0;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.h) self).e;
        ((api.g7.d) o0).clear();
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.g7.h) self).e;
        iA1 = ((api.g7.d) o0).containsKey(arg1);
        return iA1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.g7.h) self).e;
        i0 = ((api.g7.d) o0).isEmpty();
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g7.h) self).e;
        o0 = ((api.g7.d) o0).E();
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
                    o0 = ((api.g7.h) self).e;
                    iA1 = ((api.g7.d) o0).N(arg1);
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
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.g7.h) self).e;
        ((api.g7.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$removeAll(arg1);
        return iA1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "elements";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.g7.h) self).e;
        ((api.g7.d) o0).m();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$retainAll(arg1);
        return iA1;
    }
}
