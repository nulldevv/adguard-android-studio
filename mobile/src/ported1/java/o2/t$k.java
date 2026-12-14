package o2;

/** FiltersCatalog.kt */
public final class t$k extends kotlin.jvm.internal.r implements t7.a {
    public final boolean e;
    public final o2.t i;
    public final p1.d j;
    public final com.adguard.android.model.filter.FilterGroup k;

    public t$k(boolean flag, o2.t item, p1.d item2, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(0);
        this.e = flag;
        this.i = item;
        this.j = item2;
        this.k = filterGroup;
    }

    public final o2.F0 a() {
        boolean flag = this.e;
        if (flag) {
            o2.t item = this.i;
            com.adguard.android.management.filtering.a item2 = o2.t.i(item);
            p1.d item3 = this.j;
            int value = item3.b();
            com.adguard.android.model.filter.FilterGroup filterGroup = this.k;
            return o2.t.g(item, item2, value, filterGroup);
        }
        o2.F0$e item4 = o2.F0$e.a;
        return item4;
    }

    public Object invoke() {
        o2.F0 item = this.a();
        return item;
    }
}
