package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$l extends kotlin.jvm.internal.r implements t7.a {
    public final S2.a e;
    public final boolean i;
    public final com.adguard.android.management.https.HttpsFilteringMode j;

    public a$l(S2.a item, boolean flag, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        super(0);
        this.e = item;
        this.i = flag;
        this.j = httpsFilteringMode;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        S2.a item = this.e;
        J.i item2 = item.h();
        boolean flag = this.i;
        item2.R7(flag);
        S2.a item3 = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.j;
        S2.a.a(item3, httpsFilteringMode);
    }
}
