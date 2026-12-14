package lowered.Y0;

/** Y0.c */
public final class c {

    /** <init>(Landroid/content/Context;Ls1/a;LY0/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        arg2 = ((api.s1.a) arg2).b();
        ((api.O2.c) self).$init(arg1, arg2, arg3);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Y0.b.getEntries();
        i1 = 0;
        o1 = null;
        o1 = new api.Y0.b[i1];
        o0 = ((api.java.util.Collection) o0).toArray(o1);
        o0 = bridge.Runtime.cast(o0, api.Y0.b[].class);
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.O2.a[].class);
        ((api.O2.c) self).b(o0);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Y0.b.MergeStatistics;
        o0 = new api.Y0.b[] {(api.Y0.b) o0};
        o0 = bridge.Runtime.cast(o0, api.O2.a[].class);
        ((api.O2.c) self).g(o0);
        return;
    }
}
