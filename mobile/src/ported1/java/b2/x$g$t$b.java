package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$t$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.net.Uri e;
    public final android.net.Uri i;
    public final N2.b j;

    public x$g$t$b(android.net.Uri uri, android.net.Uri uri2, N2.b item) {
        super(1);
        this.e = uri;
        this.i = uri2;
        this.j = item;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        b2.x$g$t$b$a item2 = b2.x$g$t$b$a.e;
        item.q((kotlin.jvm.functions.Function1) item2);
        android.net.Uri uri = this.e;
        android.net.Uri uri2 = this.i;
        N2.b item3 = this.j;
        b2.x$g$t$b$b item4 = new b2.x$g$t$b$b(uri, uri2, item3);
        item.o((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
