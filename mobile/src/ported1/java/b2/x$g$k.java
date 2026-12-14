package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$g$k$a;
import N2.b;
import F4.c;
import C4.f;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;

    public x$g$k(b item) {
        super(1);
        this.e = item;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.t5;
        item.k(value);
        d item2 = item.j();
        int value2 = l.bm;
        item2.h(value2);
        f item3 = item.h();
        int value3 = l.cm;
        item3.g(value3);
        b item4 = this.e;
        x$g$k$a item5 = new x$g$k$a(item4);
        item.d((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
