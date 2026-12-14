package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N2.a e;
    public final android.net.Uri i;

    public x$f$c$a(N2.a item, android.net.Uri uri) {
        super(1);
        this.e = item;
        this.i = uri;
    }

    public static void a(N2.a item, android.net.Uri uri, android.view.View view, y4.p item2) {
        b2.x$f$c$a.c(item, uri, view, item2);
    }

    public static final void c(N2.a item, android.net.Uri uri, android.view.View view, y4.p item2) {
        kotlin.jvm.internal.p.g((Object) item, "$exportViewModel");
        kotlin.jvm.internal.p.g((Object) uri, "$uri");
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        O2.d$d item3 = new O2.d$d(uri);
        item.z((O2.d) item3);
    }

    public final void b(E4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        N2.a item2 = this.e;
        android.net.Uri uri = this.i;
        b2.B item3 = new b2.B(item2, uri);
        item.a((E4.f) item3);
    }

    public Object invoke(Object object) {
        E4.e item = (E4.e) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
