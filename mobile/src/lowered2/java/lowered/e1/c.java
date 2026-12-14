package lowered.e1;

/** e1.c */
public final class c {

    /** <init>(Landroid/content/Context;LD1/a;Le1/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "jobFactory";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        arg2 = ((api.D1.a) arg2).b();
        ((api.L3.c) self).$init(arg1, arg2, arg3);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e1.b.getEntries();
        i1 = 0;
        o1 = null;
        o1 = new api.e1.b[i1];
        o0 = ((api.java.util.Collection) o0).toArray(o1);
        o0 = bridge.Runtime.cast(o0, api.e1.b[].class);
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf(o0, i1);
        o0 = bridge.Runtime.cast(o0, api.L3.a[].class);
        ((api.L3.c) self).b(o0);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.e1.b.MergeStatistics;
        o0 = new api.e1.b[] {(api.e1.b) o0};
        o0 = bridge.Runtime.cast(o0, api.L3.a[].class);
        ((api.L3.c) self).g(o0);
        return;
    }
}
