package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$f$c$a;
import N2.a;
import F4.c;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;
    public final android.net.Uri i;

    public x$f$c(a item, android.net.Uri uri) {
        super(1);
        this.e = item;
        this.i = uri;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.jk;
        item2.h(value);
        int value2 = g.j5;
        a item3 = this.e;
        android.net.Uri uri = this.i;
        x$f$c$a item4 = new x$f$c$a(item3, uri);
        item.e(value2, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
