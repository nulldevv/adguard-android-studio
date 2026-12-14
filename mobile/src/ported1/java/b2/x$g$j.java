package b2;
import i5.d;
import e7.E;
import e.l;
import e.g;
import b2.x$g$j$a;
import N2.b;
import F4.c;
import C4.f;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final b i;
    public final androidx.activity.ComponentActivity j;

    public x$g$j(kotlin.jvm.internal.D item, b item2, androidx.activity.ComponentActivity componentActivity) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = componentActivity;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = g.T;
        item.k(value);
        d item2 = item.j();
        int value2 = l.fm;
        item2.h(value2);
        f item3 = item.h();
        int value3 = l.em;
        item3.g(value3);
        kotlin.jvm.internal.D item4 = this.e;
        b item5 = this.i;
        androidx.activity.ComponentActivity componentActivity = this.j;
        x$g$j$a item6 = new x$g$j$a(item4, item5, componentActivity);
        item.d((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
