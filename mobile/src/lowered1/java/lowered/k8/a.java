package lowered.k8;

/** k8.a */
public final class a {
    public int e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.k8.a) self).e = i0;
        return;
    }

    /** g()Lk8/w; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k8.w.$allocate();
        ((api.k8.w) o0).$init(self);
        return o0;
    }

    /** h(Ljava/io/OutputStream;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.k8.q) self).c();
        i1 = api.k8.f.v(i0);
        i1 = i1 + i0;
        i1 = api.k8.f.u(i1);
        arg1 = api.k8.f.J(arg1, i1);
        ((api.k8.f) arg1).o0(i0);
        ((api.k8.q) self).f(arg1);
        ((api.k8.f) arg1).I();
        return;
    }
}
