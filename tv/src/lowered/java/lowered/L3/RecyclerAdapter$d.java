package lowered.L3;

/** RecyclerAdapter.kt (L3.n$d) */
public final class RecyclerAdapter$d {
    /** LL3/n; */
    public Object b;

    /** <init>(LL3/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.L3.RecyclerAdapter$d) self).b = arg1;
        ((api.L3.RecyclerAdapter$b) self).$init(arg1);
        return;
    }

    /** a(I)LL3/p; */
    public static Object a(Object self, int position) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.L3.RecyclerAdapter$d) self).b;
        o0 = ((api.androidx.recyclerview.widget.ListAdapter) o0).getCurrentList();
        o1 = "getCurrentList(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        oA1 = api.n6.q.p0(o0, position);
        oA1 = bridge.Runtime.cast(oA1, api.L3.RecyclerEntities$p.class);
        return oA1;
    }
}
