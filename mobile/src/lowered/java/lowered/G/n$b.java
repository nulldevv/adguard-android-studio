package lowered.G;

/** G.n$b */
public final class n$b {
    /** Ljava/util/Set; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;
    /** Ljava/util/Set; */
    public Object c;
    /** Ljava/util/Set; */
    public Object d;
    /** Ljava/util/Set; */
    public Object e;
    /** Ljava/util/Set; */
    public Object f;
    public boolean g;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.G.g.getEntries();
        o0 = api.f7.q.d1(o0);
        ((api.G.n$b) self).a = o0;
        o0 = api.G.f.getEntries();
        o0 = api.f7.q.d1(o0);
        ((api.G.n$b) self).b = o0;
        o0 = api.G.e.getEntries();
        o0 = api.f7.q.d1(o0);
        ((api.G.n$b) self).c = o0;
        o0 = api.d3.a.class;
        o0 = api.java.util.EnumSet.allOf(o0);
        o1 = api.d3.a.ANY;
        ((api.java.util.AbstractCollection) o0).remove(o1);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        ((api.G.n$b) self).d = o0;
        o0 = api.f7.V.d();
        ((api.G.n$b) self).e = o0;
        o0 = api.f7.V.d();
        ((api.G.n$b) self).f = o0;
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n$b) self).e;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n$b) self).f;
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n$b) self).c;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n$b) self).b;
        return o0;
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n$b) self).a;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.n$b) self).d;
        return o0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G.n$b) self).g;
        return i0;
    }
}
