package o2;

/** FiltersCatalog.kt */
public final class t$n extends kotlin.jvm.internal.r implements t7.a {
    public final boolean e;
    public final o2.t i;
    public final com.adguard.android.model.filter.FilterGroup j;

    public t$n(boolean flag, o2.t item, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(0);
        this.e = flag;
        this.i = item;
        this.j = filterGroup;
    }

    public final o2.F0 a() {
        boolean flag = this.e;
        if (flag) {
            o2.t item = this.i;
            com.adguard.android.management.filtering.a item2 = o2.t.i(item);
            com.adguard.android.model.filter.FilterGroup filterGroup = this.j;
            return o2.t.e(item, item2, filterGroup);
        }
        o2.F0$e item3 = o2.F0$e.a;
        return item3;
    }

    public Object invoke() {
        o2.F0 item = this.a();
        return item;
    }
}
