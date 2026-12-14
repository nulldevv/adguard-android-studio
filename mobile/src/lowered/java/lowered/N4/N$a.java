package lowered.N4;

/** N4.N$a */
public final class N$a {
    /** LN4/N; */
    public Object a;

    /** <init>(LN4/N;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.N$a) self).a = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$init();
        return;
    }

    /** onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onScrolled(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        oA2 = "recyclerView";
        api.kotlin.jvm.internal.p.g(arg1, oA2);
        arg1 = ((api.N4.N$a) self).a;
        api.N4.N.b(arg1);
        return;
    }
}
