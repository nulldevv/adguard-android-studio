package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$t$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;

    public x$g$t$a(kotlin.jvm.internal.G item) {
        super(1);
        this.e = item;
    }

    public static void a(kotlin.jvm.internal.G item, android.view.View view, y4.p item2) {
        b2.x$g$t$a.c(item, view, item2);
    }

    private static final void c(kotlin.jvm.internal.G item, android.view.View view, y4.p item2) {
        kotlin.jvm.internal.p.g((Object) item, "$partialSuccessState");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            if (0 != 0) {
                Object object = item.e;
                O2.k$i item3 = (O2.k$i) object;
                if (item3 == null) {
                    return;
                }
                java.util.Set set = item3.a();
                if (set != null) {
                    b2.x$g$t$a$a item4 = new b2.x$g$t$a$a(set);
                    N4.K.d((androidx.recyclerview.widget.RecyclerView) null, (N4.T) null, (kotlin.jvm.functions.Function1) item4, 2, (Object) null);
                    return;
                }
                return;
            }
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        if (recyclerView != null) {
            Object object2 = item.e;
            O2.k$i item5 = (O2.k$i) object2;
            if (item5 == null) {
                return;
            }
            java.util.Set set2 = item5.a();
            if (set2 != null) {
                b2.x$g$t$a$a item6 = new b2.x$g$t$a$a(set2);
                N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item6, 2, (Object) null);
                return;
            }
            return;
        }
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        kotlin.jvm.internal.G item2 = this.e;
        b2.g0 item3 = new b2.g0(item2);
        item.a((E4.f) item3);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
