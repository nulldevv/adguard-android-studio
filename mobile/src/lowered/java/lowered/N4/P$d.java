package lowered.N4;

/** N4.P$d */
public final class P$d {
    /** LN4/P; */
    public Object b;

    /** <init>(LN4/P;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.P$d) self).b = arg1;
        ((api.N4.P$b) self).$init(arg1);
        return;
    }

    /** r(LN4/I;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "entityPositionInfo";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N4.P$d) self).b;
        o0 = api.N4.P.d(o0);
        o1 = ((api.N4.I) arg1).a();
        iA1 = ((api.N4.I) arg1).b();
        ((api.O4.c) o0).c(o1, iA1);
        arg1 = ((api.N4.P$d) self).b;
        o0 = api.N4.P.d(arg1);
        o0 = ((api.O4.c) o0).h();
        ((api.N4.P) arg1).q(o0);
        return;
    }

    /** s(LN4/e0$a;)LN4/I; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        arg1 = ((api.N4.P$b) self).g(iA1);
        return arg1;
    }

    /** t(I)LN4/S; */
    public static Object t(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.N4.P$d) self).b;
        o0 = ((api.androidx.recyclerview.widget.ListAdapter) o0).getCurrentList();
        o1 = "getCurrentList(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        oA1 = api.f7.q.o0(o0, arg1);
        oA1 = bridge.Runtime.cast(oA1, api.N4.S.class);
        return oA1;
    }

    /** u(LN4/e0$a;)LN4/I; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        iA1 = ((api.N4.e0$a) arg1).a();
        arg1 = ((api.N4.P$b) self).j(iA1);
        return arg1;
    }

    /** v(I)V */
    public static void v(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.P$d) self).b;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).notifyItemChanged(arg1);
        return;
    }
}
