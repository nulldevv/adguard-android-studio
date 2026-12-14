package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$r$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.c e;
    public final kotlin.jvm.internal.G i;
    public final kotlin.jvm.internal.G j;
    public final N2.b k;

    public x$g$r$a(C5.c item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.G item3, N2.b item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public static void a(C5.c item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.G item3, N2.b item4, android.view.View view, y4.p item5) {
        b2.x$g$r$a.c(item, item2, item3, item4, view, item5);
    }

    public static final void c(C5.c item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.G item3, N2.b item4, android.view.View view, y4.p dialog) {
        kotlin.jvm.internal.p.g((Object) item, "$impexButtonViewsHolder");
        kotlin.jvm.internal.p.g((Object) item2, "$recyclerAssistant");
        kotlin.jvm.internal.p.g((Object) item3, "$categoriesState");
        kotlin.jvm.internal.p.g((Object) item4, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        boolean flag = view instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            if (0 != 0) {
                b2.x$g$r$a$a item5 = new b2.x$g$r$a$a(item3);
                b2.x.c(view, dialog, (androidx.recyclerview.widget.RecyclerView) null, item, (t7.a) item5);
                b2.x$g$r$a$b item6 = new b2.x$g$r$a$b(item3, item4);
                N4.Q item7 = N4.K.d((androidx.recyclerview.widget.RecyclerView) null, (N4.T) null, (kotlin.jvm.functions.Function1) item6, 2, (Object) null);
                item2.e = item7;
                return;
            }
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        if (recyclerView != null) {
            b2.x$g$r$a$a item8 = new b2.x$g$r$a$a(item3);
            b2.x.c(view, dialog, recyclerView, item, (t7.a) item8);
            b2.x$g$r$a$b item9 = new b2.x$g$r$a$b(item3, item4);
            N4.Q item10 = N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item9, 2, (Object) null);
            item2.e = item10;
            return;
        }
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        item.c(true);
        C5.c item2 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        kotlin.jvm.internal.G item4 = this.j;
        N2.b item5 = this.k;
        b2.e0 item6 = new b2.e0(item2, item3, item4, item5);
        item.a((E4.f) item6);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
