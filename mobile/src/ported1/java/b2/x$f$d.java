package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$f$d$b;
import b2.x$f$d$a;
import N2.a;
import C5.c;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c e;
    public final kotlin.jvm.internal.G i;
    public final kotlin.jvm.internal.G j;
    public final a k;

    public x$f$d(c item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.G item3, a item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final void a(F4.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        d item2 = item.j();
        int value = l.jk;
        item2.h(value);
        int value2 = g.o5;
        c item3 = this.e;
        kotlin.jvm.internal.G item4 = this.i;
        kotlin.jvm.internal.G item5 = this.j;
        a item6 = this.k;
        x$f$d$a item7 = new x$f$d$a(item3, item4, item5, item6);
        item.e(value2, (kotlin.jvm.functions.Function1) item7);
        a item8 = this.k;
        x$f$d$b item9 = new x$f$d$b(item8);
        item.d((kotlin.jvm.functions.Function1) item9);
    }

    public Object invoke(Object object) {
        F4.c item = (F4.c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
