package t1;
import t1.w;
import a3.c;
import a3.a;
import F.B$a;
import F.B;

/** FirewallSettingsStorageImpl.kt */
public final class w$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w e;

    public w$e(w item) {
        super(1);
        this.e = item;
    }

    public final B a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        w item = this.e;
        c item2 = w.j(item);
        B$a item3 = B.m;
        Object object = item2.a(it, (a) item3);
        return (B) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        B item = this.a(text);
        return item;
    }
}
