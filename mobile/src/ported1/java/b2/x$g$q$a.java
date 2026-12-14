package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final O2.l e;
    public final N2.b i;
    public final android.net.Uri j;

    public x$g$q$a(O2.l item, N2.b item2, android.net.Uri uri) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = uri;
    }

    public static void a(O2.l item, N2.b item2, android.net.Uri uri, android.view.View view, y4.p item3) {
        b2.x$g$q$a.c(item, item2, uri, view, item3);
    }

    public static final void c(O2.l item, N2.b item2, android.net.Uri uri, android.view.View view, y4.p item3) {
        kotlin.jvm.internal.p.g((Object) item2, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        if (item == null) {
            if (uri == null) {
                return;
            }
            O2.i$u item4 = new O2.i$u(uri);
            item2.k0((O2.i) item4);
            return;
        }
        O2.i$j item5 = new O2.i$j(item);
        item2.k0((O2.i) item5);
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        O2.l item2 = this.e;
        N2.b item3 = this.i;
        android.net.Uri uri = this.j;
        b2.d0 item4 = new b2.d0(item2, item3, uri);
        item.a((E4.f) item4);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
