package o2;
import o2.K;
import e7.E;
import J.i;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K e;

    public K$c(K item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        K item = this.e;
        i item2 = K.c(item);
        item2.K4(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
