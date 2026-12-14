package lowered.g6;

/** g6.f */
public final class f {
    /** Lg6/h; */
    public static Object d;
    /** Ljava/util/concurrent/ThreadFactory; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = "rx3.newthread-priority";
        i1 = 5;
        o0 = api.java.lang.Integer.getInteger(o0, i1);
        i0 = ((api.java.lang.Integer) o0).intValue();
        i1 = 10;
        i0 = api.java.lang.Math.min(i1, i0);
        i1 = 1;
        i0 = api.java.lang.Math.max(i1, i0);
        o1 = api.g6.h.$allocate();
        o2 = "RxNewThreadScheduler";
        ((api.g6.h) o1).$init(o2, i0);
        api.g6.f.d = o1;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g6.f.d;
        ((api.g6.f) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/concurrent/ThreadFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.X5.g) self).$init();
        ((api.g6.f) self).c = arg1;
        return;
    }

    /** c()LX5/g$b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.g6.g.$allocate();
        o1 = ((api.g6.f) self).c;
        ((api.g6.g) o0).$init(o1);
        return o0;
    }
}
