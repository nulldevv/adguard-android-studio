package lowered.L3;

/** L3.v */
public final class v {
    /** LL3/v$b; */
    public static Object d;
    /** LF2/a; */
    public static Object e;
    /** Ljava/util/HashMap; */
    public Object a;
    /** LL3/v$a; */
    public Object b;
    /** Ly4/c; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.L3.v$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L3.v$b) o0).$init(o1);
        api.L3.v.d = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.L3.v.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.L3.v.e = o0;
        return;
    }

    /** <init>(Landroid/view/ViewGroup;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "parentView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.L3.v.d;
        arg1 = api.L3.v$b.a(o0, arg1, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).$init(arg1);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.L3.v) self).a = arg1;
        arg1 = api.L3.v$a.$allocate();
        ((api.L3.v$a) arg1).$init(self);
        ((api.L3.v) self).b = arg1;
        arg1 = api.y4.c.$allocate();
        arg2 = 0;
        oA2 = null;
        ((api.y4.c) arg1).$init(oA2);
        ((api.L3.v) self).c = arg1;
        return;
    }

    /** a()LL3/v$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L3.v) self).b;
        return o0;
    }

    /** b()Ly4/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L3.v) self).c;
        return o0;
    }
}
