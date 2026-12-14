package f2;

/** TabFragment.kt */
public final class L$y$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final String i;
    public final f2.L j;

    public L$y$a(java.util.List list, String text, f2.L item) {
        super(1);
        this.e = list;
        this.i = text;
        this.j = item;
    }

    public static void a(java.util.List list, String text, f2.L item, android.view.View view, y4.b item2) {
        f2.L$y$a.c(list, text, item, view, item2);
    }

    public static final void c(java.util.List list, String text, f2.L item, android.view.View view, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) list, "$otherBrowserList");
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            if (0 != 0) {
                f2.L$y$a$a item2 = new f2.L$y$a$a(list, text, item, dialog);
                N4.K.d((androidx.recyclerview.widget.RecyclerView) null, (N4.T) null, (kotlin.jvm.functions.Function1) item2, 2, (Object) null);
                return;
            }
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        if (recyclerView != null) {
            f2.L$y$a$a item3 = new f2.L$y$a$a(list, text, item, dialog);
            N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item3, 2, (Object) null);
            return;
        }
    }

    public final void b(D4.s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        java.util.List list = this.e;
        String text = this.i;
        f2.L item2 = this.j;
        f2.e0 item3 = new f2.e0(list, text, item2);
        item.a((D4.i) item3);
    }

    public Object invoke(Object object) {
        D4.s item = (D4.s) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
