package b2;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import b2.h0;
import O2.i$u;
import N2.b;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$t$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.net.Uri e;
    public final android.net.Uri i;
    public final b j;

    public x$g$t$b$b(android.net.Uri uri, android.net.Uri uri2, b item) {
        super(1);
        this.e = uri;
        this.i = uri2;
        this.j = item;
    }

    public static void a(android.net.Uri uri, android.net.Uri uri2, b item, p item2, j item3) {
        b2.x$g$t$b$b.c(uri, uri2, item, item2, item3);
    }

    public static final void c(android.net.Uri uri, android.net.Uri uri2, b item, p item2, j item3) {
        kotlin.jvm.internal.p.g((Object) item, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        if (uri != null) {
            i$u item4 = new i$u(uri);
            item.k0((O2.i) item4);
            return;
        }
        if (uri2 != null) {
            i$u item5 = new i$u(uri2);
            item.k0((O2.i) item5);
            return;
        }
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.Yl;
        item2.h(value);
        android.net.Uri uri = this.e;
        android.net.Uri uri2 = this.i;
        b item3 = this.j;
        h0 item4 = new h0(uri, uri2, item3);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
