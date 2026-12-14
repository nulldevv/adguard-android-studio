package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$g$h$c;
import b2.x$g$h$b;
import b2.x$g$h$a;
import N2.b;
import F4.c;
import C4.f;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;
    public final kotlin.jvm.internal.G i;

    public x$g$h(b item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.T;
        item.k(value);
        d item2 = item.j();
        int value2 = l.km;
        item2.h(value2);
        f item3 = item.h();
        b item4 = this.e;
        x$g$h$a item5 = new x$g$h$a(item4);
        item3.i((kotlin.jvm.functions.Function1) item5);
        int value3 = g.q5;
        kotlin.jvm.internal.G item6 = this.i;
        x$g$h$b item7 = new x$g$h$b(item6);
        item.e(value3, (kotlin.jvm.functions.Function1) item7);
        b item8 = this.e;
        x$g$h$c item9 = new x$g$h$c(item8);
        item.d((kotlin.jvm.functions.Function1) item9);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
