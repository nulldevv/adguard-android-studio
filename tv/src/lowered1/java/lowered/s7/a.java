package lowered.s7;

/** s7.a */
public final class a {
    public int e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.s7.a) self).e = i0;
        return;
    }

    /** g()Ls7/w; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.s7.w.$allocate();
        ((api.s7.w) o0).$init(self);
        return o0;
    }

    /** h(Ljava/io/OutputStream;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.s7.q) self).c();
        i1 = api.s7.f.v(i0);
        i1 = i1 + i0;
        i1 = api.s7.f.u(i1);
        arg1 = api.s7.f.J(arg1, i1);
        ((api.s7.f) arg1).o0(i0);
        ((api.s7.q) self).f(arg1);
        ((api.s7.f) arg1).I();
        return;
    }
}
