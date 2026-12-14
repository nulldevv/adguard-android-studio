package b2;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import b2.T;
import O2.i$r;
import N2.b;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$h$c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;

    public x$g$h$c$b(b item) {
        super(1);
        this.e = item;
    }

    public static void a(b item, p item2, j item3) {
        b2.x$g$h$c$b.c(item, item2, item3);
    }

    private static final void c(b item, p item2, j item3) {
        kotlin.jvm.internal.p.g((Object) item, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        i$r item4 = i$r.a;
        item.k0((O2.i) item4);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$neutral");
        d item2 = item.c();
        int value = l.Jl;
        item2.h(value);
        b item3 = this.e;
        T item4 = new T(item3);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
