package b2;
import e7.E;
import O2.i$v;
import O2.i;
import N2.b;
import L.a;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$r$a$b$b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;
    public final O2.a i;

    public x$g$r$a$b$b$d(b item, O2.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(boolean flag) {
        b item = this.e;
        O2.a item2 = this.i;
        a item3 = item2.c();
        i$v item4 = new i$v(item3, flag);
        item.k0((i) item4);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
