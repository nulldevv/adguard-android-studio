package lowered.N4;

/** N4.N$b */
public final class N$b {
    /** LN4/N; */
    public Object a;

    /** <init>(LN4/N;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.N$b) self).a = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) self).$init();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.N4.N$b) self).a;
        i1 = 1;
        api.N4.N.h(o0, i1);
        return;
    }

    /** onItemRangeInserted(II)V */
    public static void onItemRangeInserted(Object self, int arg1, int arg2) throws Throwable {
        ((api.N4.N$b) self).a();
        return;
    }

    /** onItemRangeRemoved(II)V */
    public static void onItemRangeRemoved(Object self, int arg1, int arg2) throws Throwable {
        ((api.N4.N$b) self).a();
        return;
    }
}
