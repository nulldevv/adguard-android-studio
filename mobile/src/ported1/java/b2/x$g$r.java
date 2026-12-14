package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$g$r$b;
import b2.x$g$r$a;
import N2.b;
import C5.c;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c e;
    public final kotlin.jvm.internal.G i;
    public final kotlin.jvm.internal.G j;
    public final b k;

    public x$g$r(c item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.G item3, b item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final void a(F4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.Nl;
        item2.h(value);
        int value2 = g.o5;
        c item3 = this.e;
        kotlin.jvm.internal.G item4 = this.i;
        kotlin.jvm.internal.G item5 = this.j;
        b item6 = this.k;
        x$g$r$a item7 = new x$g$r$a(item3, item4, item5, item6);
        item.e(value2, (kotlin.jvm.functions.Function1) item7);
        b item8 = this.k;
        x$g$r$b item9 = new x$g$r$b(item8);
        item.d((kotlin.jvm.functions.Function1) item9);
    }

    public Object invoke(Object object) {
        F4.c item = (F4.c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
