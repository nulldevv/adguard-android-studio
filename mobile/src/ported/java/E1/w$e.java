package E1;
import X3.c;
import X3.a;
import H.B$a;
import H.B;
import E1.w;

/** FirewallSettingsStorageImpl.kt */
public final class w$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w e;

    public w$e(w item) {
        super(1);
        this.e = item;
    }

    public final B a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        w item = this.e;
        c item2 = w.a(item);
        B$a item3 = B.m;
        Object object = item2.b(it, (a) item3);
        return (B) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        B item = this.a(text);
        return item;
    }
}
