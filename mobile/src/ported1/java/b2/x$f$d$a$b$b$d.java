package b2;
import e7.E;
import O2.d$e;
import O2.d;
import L.a;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$d$a$b$b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N2.a e;
    public final O2.a i;

    public x$f$d$a$b$b$d(N2.a item, O2.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(boolean flag) {
        N2.a item = this.e;
        O2.a item2 = this.i;
        a item3 = item2.c();
        d$e item4 = new d$e(item3, flag);
        item.z((d) item4);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
