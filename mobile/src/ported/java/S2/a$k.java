package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$k extends kotlin.jvm.internal.r implements t7.a {
    public final S2.a e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;

    public a$k(S2.a item, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(0);
        this.e = item;
        this.i = httpsFilteringMode;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        S2.a item = this.e;
        J.i item2 = item.h();
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        item2.u7(httpsFilteringMode);
        S2.a item3 = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = this.i;
        S2.a.a(item3, httpsFilteringMode2);
    }
}
