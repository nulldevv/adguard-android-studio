package lowered.N4;

/** N4.e0 */
public final class e0 {
    /** LN4/e0$b; */
    public static Object d;
    /** LC3/a; */
    public static Object e;
    /** Ljava/util/HashMap; */
    public Object a;
    /** LN4/e0$a; */
    public Object b;
    /** LC5/c; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.N4.e0$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N4.e0$b) o0).$init(o1);
        api.N4.e0.d = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.N4.e0.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.N4.e0.e = o0;
        return;
    }

    /** <init>(Landroid/view/ViewGroup;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "parentView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.N4.e0.d;
        arg1 = api.N4.e0$b.a(o0, arg1, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).$init(arg1);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.N4.e0) self).a = arg1;
        arg1 = api.N4.e0$a.$allocate();
        ((api.N4.e0$a) arg1).$init(self);
        ((api.N4.e0) self).b = arg1;
        arg1 = api.C5.c.$allocate();
        arg2 = 0;
        oA2 = null;
        ((api.C5.c) arg1).$init(oA2);
        ((api.N4.e0) self).c = arg1;
        return;
    }

    /** a(LN4/e0;)Ljava/util/HashMap; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.N4.e0) arg1).a;
        return arg1;
    }

    /** b()LN4/e0$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.e0) self).b;
        return o0;
    }

    /** c()LC5/c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.e0) self).c;
        return o0;
    }
}
