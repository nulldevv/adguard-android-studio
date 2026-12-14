package o2;

/** FiltersCatalog.kt */
public final class t$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.management.filtering.a e;
    public final int i;

    public t$f(com.adguard.android.management.filtering.a item, int value) {
        super(2);
        this.e = item;
        this.i = value;
    }

    public final o2.N0 a(boolean flag, o2.z0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        com.adguard.android.management.filtering.a item2 = this.e;
        int value = this.i;
        o2.t$f$a item3 = new o2.t$f$a(item2, value, flag);
        return o2.c0.d((t7.a) item3);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        o2.z0 item2 = (o2.z0) object2;
        o2.N0 item3 = this.a(flag, item2);
        return item3;
    }
}
