package lowered.U1;

/** U1.b */
public final class b {
    public int a;
    public int b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.U1.b) self).$init(i2, i0, o1);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$init();
        ((api.U1.b) self).a = arg1;
        return;
    }

    /** <init>(IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 1;
                    arg2 = arg2 & iA3;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = iA3;
                case 2:
                    ((api.U1.b) self).$init(arg1);
                    return;
            }
        }
    }

    /** onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V */
    public static void onScrollStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$parent$onScrollStateChanged(arg1, arg2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getLayoutManager();
                    i1 = (o0 instanceof api.androidx.recyclerview.widget.LinearLayoutManager ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.LinearLayoutManager.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (arg2 != 0) { block = 10; continue; }
                case 6:
                    arg2 = ((api.U1.b) self).b;
                    if (arg2 >= 0) { block = 10; continue; }
                case 7:
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).findFirstVisibleItemPosition();
                    i1 = ((api.U1.b) self).a;
                    if (arg2 != i1) { block = 10; continue; }
                case 8:
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).findFirstCompletelyVisibleItemPosition();
                    i0 = ((api.U1.b) self).a;
                    i0 = i0 + 1;
                    if (arg2 != i0) { block = 10; continue; }
                case 9:
                    arg2 = 0;
                    oA2 = null;
                    ((api.U1.b) self).b = arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollToPosition(arg2);
                case 10:
                    return;
            }
        }
    }

    /** onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onScrolled(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "recyclerView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$parent$onScrolled(arg1, arg2, arg3);
        ((api.U1.b) self).b = arg3;
        return;
    }
}
