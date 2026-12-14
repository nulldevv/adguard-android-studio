package o2;
import o2.K;
import X4.b;
import X4.a;
import J.l;
import J.i;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K e;

    public K$k(K item) {
        super(1);
        this.e = item;
    }

    public final a a(boolean flag) {
        K item = this.e;
        i item2 = K.c(item);
        l item3 = item2.B4();
        boolean flag2 = item3.f();
        if (!flag2) {
            return b.j(false);
        }
        boolean flag3 = item3.d();
        if (!flag3) {
            return b.j(false);
        }
        return b.j(true);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        a item2 = this.a(flag);
        return item2;
    }
}
