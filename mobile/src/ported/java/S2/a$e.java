package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public final S2.a e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;
    public final String j;
    public final int k;

    public a$e(S2.a item, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, String text, int value) {
        super(0);
        this.e = item;
        this.i = httpsFilteringMode;
        this.j = text;
        this.k = value;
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
        int value = this.k;
        item2.J7(httpsFilteringMode, text, value);
    }
}
