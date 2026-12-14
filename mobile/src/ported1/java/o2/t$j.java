package o2;

/** FiltersCatalog.kt */
public final class t$j extends kotlin.jvm.internal.r implements t7.a {
    public final o2.t e;
    public final p1.d i;

    public t$j(o2.t item, p1.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final o2.F0 a() {
        o2.t item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.t.i(item);
        p1.d item3 = this.i;
        int value = item3.b();
        o2.t item4 = this.e;
        F5.f item5 = o2.t.k(item4);
        return o2.t.h(item, item2, value, item5);
    }

    public Object invoke() {
        o2.F0 item = this.a();
        return item;
    }
}
