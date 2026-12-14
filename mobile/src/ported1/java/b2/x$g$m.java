package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$g$m$a;
import N2.b;
import F4.c;
import C4.f;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.internal.G i;
    public final b j;

    public x$g$m(kotlin.jvm.internal.D item, kotlin.jvm.internal.G item2, b item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.u;
        item.k(value);
        d item2 = item.j();
        int value2 = l.SE;
        item2.h(value2);
        f item3 = item.h();
        int value3 = l.Hl;
        item3.g(value3);
        kotlin.jvm.internal.D item4 = this.e;
        kotlin.jvm.internal.G item5 = this.i;
        b item6 = this.j;
        x$g$m$a item7 = new x$g$m$a(item4, item5, item6);
        item.d((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
