package lowered.C3;

/** C3.c$a */
public final class c$a {
    /** LC3/c; */
    public Object e;
    /** Landroid/view/ViewGroup; */
    public Object i;
    /** LB3/f; */
    public Object j;

    /** <init>(LC3/c;Landroid/view/ViewGroup;LB3/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.C3.c$a) self).e = arg1;
        ((api.C3.c$a) self).i = arg2;
        ((api.C3.c$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Landroid/view/View; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.C3.c$a) self).e;
        o0 = api.C3.c.f(o0);
        o1 = ((api.C3.c$a) self).i;
        o1 = ((api.android.view.View) o1).getContext();
        o2 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        ((api.B3.p) o0).a(o1);
        o0 = ((api.C3.c$a) self).j;
        ((api.B3.f) o0).c();
        i0 = 0;
        o0 = null;
        throw (Throwable) o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C3.c$a) self).a();
        return o0;
    }
}
