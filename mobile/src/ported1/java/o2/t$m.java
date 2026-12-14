package o2;

/** FiltersCatalog.kt */
public final class t$m extends kotlin.jvm.internal.r implements t7.a {
    public final o2.t e;
    public final com.adguard.android.model.filter.FilterGroup i;
    public final boolean j;

    public t$m(o2.t item, com.adguard.android.model.filter.FilterGroup filterGroup, boolean flag) {
        super(0);
        this.e = item;
        this.i = filterGroup;
        this.j = flag;
    }

    public final o2.F0 a() {
        o2.t item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.t.i(item);
        com.adguard.android.model.filter.FilterGroup filterGroup = this.i;
        boolean flag = this.j;
        return o2.t.f(item, item2, filterGroup, flag);
    }

    public Object invoke() {
        o2.F0 item = this.a();
        return item;
    }
}
