package o2;
import o2.z0;
import o2.L0$b$a;
import o2.L0;
import m0.b;
import e7.E;

/** SupportSettingsCatalog.kt */
public final class L0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final L0 e;
    public final String i;

    public L0$b(L0 item, String text) {
        super(2);
        this.e = item;
        this.i = text;
    }

    public final void a(z0 host, android.view.View sourceView) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        L0 item = this.e;
        b item2 = L0.c(item);
        String text = this.i;
        L0$b$a item3 = new L0$b$a(host, sourceView);
        item2.a(text, (kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object, Object object2) {
        z0 item = (z0) object;
        android.view.View view = (android.view.View) object2;
        this.a(item, view);
        E item2 = E.a;
        return item2;
    }
}
