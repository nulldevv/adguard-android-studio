package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$g$t$b;
import b2.x$g$t$a;
import N2.b;
import F4.c;
import C4.f;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$t extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final android.net.Uri i;
    public final android.net.Uri j;
    public final b k;

    public x$g$t(kotlin.jvm.internal.G item, android.net.Uri uri, android.net.Uri uri2, b item2) {
        super(1);
        this.e = item;
        this.i = uri;
        this.j = uri2;
        this.k = item2;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.t;
        item.k(value);
        d item2 = item.j();
        int value2 = l.am;
        item2.h(value2);
        f item3 = item.h();
        int value3 = l.Zl;
        item3.g(value3);
        int value4 = g.x;
        kotlin.jvm.internal.G item4 = this.e;
        x$g$t$a item5 = new x$g$t$a(item4);
        item.e(value4, (kotlin.jvm.functions.Function1) item5);
        android.net.Uri uri = this.i;
        android.net.Uri uri2 = this.j;
        b item6 = this.k;
        x$g$t$b item7 = new x$g$t$b(uri, uri2, item6);
        item.d((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
