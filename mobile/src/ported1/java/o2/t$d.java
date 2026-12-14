package o2;

/** FiltersCatalog.kt */
public final class t$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.model.filter.FilterGroup e;

    public t$d(com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(1);
        this.e = filterGroup;
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        com.adguard.android.model.filter.FilterGroup filterGroup = this.e;
        int value = filterGroup.getCode();
        ((android.os.BaseBundle) bundle).putInt("filter_group", value);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
