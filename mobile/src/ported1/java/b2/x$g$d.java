package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$g$d$b;
import b2.x$g$d$a;
import N2.b;
import F4.c;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final b i;

    public x$g$d(kotlin.jvm.internal.G item, b item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.F1;
        item2.h(value);
        int value2 = g.p;
        kotlin.jvm.internal.G item3 = this.e;
        x$g$d$a item4 = new x$g$d$a(item3);
        item.e(value2, (kotlin.jvm.functions.Function1) item4);
        b item5 = this.i;
        x$g$d$b item6 = new x$g$d$b(item5);
        item.d((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
