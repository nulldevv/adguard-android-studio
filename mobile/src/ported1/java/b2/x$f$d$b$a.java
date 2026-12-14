package b2;
import y4.p;
import y4.d$b;
import e7.E;
import e.l;
import b2.D;
import O2.d$a;
import O2.d;
import N2.a;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$d$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a e;

    public x$f$d$b$a(a item) {
        super(1);
        this.e = item;
    }

    public static void a(a item, p item2, j item3) {
        b2.x$f$d$b$a.c(item, item2, item3);
    }

    public static final void c(a item, p item2, j item3) {
        kotlin.jvm.internal.p.g((Object) item, "$exportViewModel");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        d$a item4 = d$a.a;
        item.z((d) item4);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        i5.d item2 = item.c();
        int value = l.ck;
        item2.h(value);
        a item3 = this.e;
        D item4 = new D(item3);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
