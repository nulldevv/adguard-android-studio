package b2;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import b2.c0;
import O2.i$f;
import N2.b;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$o$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;

    public x$g$o$a$a(b item) {
        super(1);
        this.e = item;
    }

    public static void a(b item, p item2, j item3) {
        b2.x$g$o$a$a.c(item, item2, item3);
    }

    private static final void c(b item, p dialog, j item2) {
        kotlin.jvm.internal.p.g((Object) item, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        i$f item3 = i$f.a;
        item.k0((O2.i) item3);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Dl;
        item2.h(value);
        b item3 = this.e;
        c0 item4 = new c0(item3);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
