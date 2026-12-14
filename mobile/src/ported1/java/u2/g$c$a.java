package u2;

/** RelatedToAnnoyanceFiltersConsentExtensions.kt */
public final class g$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final String i;
    public final p0.a j;

    public g$c$a(java.util.List list, String text, p0.a item) {
        super(1);
        this.e = list;
        this.i = text;
        this.j = item;
    }

    public static void a(java.util.List list, String text, p0.a item, android.view.View view, y4.b item2) {
        u2.g$c$a.c(list, text, item, view, item2);
    }

    public static final void c(java.util.List list, String text, p0.a item, android.view.View view, y4.b item2) {
        kotlin.jvm.internal.p.g((Object) list, "$annoyanceFilters");
        kotlin.jvm.internal.p.g((Object) text, "$filterPolicyLink");
        kotlin.jvm.internal.p.g((Object) item, "$localizationManager");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            if (0 != 0) {
                u2.g$c$a$a item3 = new u2.g$c$a$a(list, text, item);
                N4.K.d((androidx.recyclerview.widget.RecyclerView) null, (N4.T) null, (kotlin.jvm.functions.Function1) item3, 2, (Object) null);
                return;
            }
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        if (recyclerView != null) {
            u2.g$c$a$a item4 = new u2.g$c$a$a(list, text, item);
            N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item4, 2, (Object) null);
            return;
        }
    }

    public final void b(D4.s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        java.util.List list = this.e;
        String text = this.i;
        p0.a item2 = this.j;
        u2.i item3 = new u2.i(list, text, item2);
        item.a((D4.i) item3);
    }

    public Object invoke(Object object) {
        D4.s item = (D4.s) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
