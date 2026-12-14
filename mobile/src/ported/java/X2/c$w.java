package X2;

/** UserRulesViewModel.kt */
public final class c$w extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;

    public c$w(X2.c item) {
        super(0);
        this.e = item;
    }

    public final X2.c$h a() {
        X2.c item = this.e;
        com.adguard.android.management.filtering.a item2 = X2.c.g(item);
        java.util.List list = item2.a();
        X2.c item3 = this.e;
        com.adguard.android.management.filtering.a item4 = X2.c.g(item3);
        java.util.List list2 = item4.c();
        return X2.c.e(item, list, list2);
    }

    public Object invoke() {
        X2.c$h item = this.a();
        return item;
    }
}
