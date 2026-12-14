package o2;

/** FiltersCatalog.kt */
public final class t$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.t e;
    public final com.adguard.android.model.filter.FilterGroup i;

    public t$l(o2.t item, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(1);
        this.e = item;
        this.i = filterGroup;
    }

    public final X4.a a(boolean flag) {
        o2.t item = this.e;
        com.adguard.android.management.filtering.a item2 = o2.t.i(item);
        com.adguard.android.model.filter.FilterGroup filterGroup = this.i;
        return o2.t.c(item, item2, filterGroup);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        X4.a item2 = this.a(flag);
        return item2;
    }
}
