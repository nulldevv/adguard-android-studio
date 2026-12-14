package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$o extends kotlin.jvm.internal.r implements t7.a {
    public final S2.a e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;
    public final String j;
    public final boolean k;

    public a$o(S2.a item, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, String text, boolean flag) {
        super(0);
        this.e = item;
        this.i = httpsFilteringMode;
        this.j = text;
        this.k = flag;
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
        String text = this.j;
        boolean flag = this.k;
        item2.t4(httpsFilteringMode, text, flag);
    }
}
