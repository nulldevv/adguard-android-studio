package lowered.g2;

/** g2.c */
public final class c {

    /** <init>(Landroid/content/Context;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "App";
        ((api.m1.e) self).$init(arg1, arg2, o0);
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        ((api.m1.e) self).$parent$d();
        o0 = api.y2.d.a;
        o1 = ((api.Z2.c) self).u();
        o4 = api.g2.c$a.e;
        i5 = 2;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 1;
        api.y2.d.h(o0, o1, o2, i3, o4, i5, o6);
        return;
    }
}
