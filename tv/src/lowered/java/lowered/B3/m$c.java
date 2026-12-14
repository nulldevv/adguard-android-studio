package lowered.B3;

/** B3.m$c */
public final class m$c {
    /** LB3/m; */
    public Object e;
    /** Landroid/view/ViewGroup; */
    public Object i;
    /** LB3/r; */
    public Object j;

    /** <init>(LB3/m;Landroid/view/ViewGroup;LB3/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.B3.m$c) self).e = arg1;
        ((api.B3.m$c) self).i = arg2;
        ((api.B3.m$c) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Landroid/view/View; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.B3.m$c) self).e;
        o0 = api.B3.m.q(o0);
        o1 = ((api.B3.m$c) self).i;
        o1 = ((api.android.view.View) o1).getContext();
        o2 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.B3.p) o0).a(o1);
        o0 = ((api.B3.m$c) self).j;
        ((api.B3.r) o0).c();
        i0 = 0;
        o0 = null;
        throw (Throwable) o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B3.m$c) self).a();
        return o0;
    }
}
