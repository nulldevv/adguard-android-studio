package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$f extends kotlin.jvm.internal.r implements t7.a {
    public final S2.a e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;
    public final String j;
    public final String k;
    public final boolean l;

    public a$f(S2.a item, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, String text, String text2, boolean flag) {
        super(0);
        this.e = item;
        this.i = httpsFilteringMode;
        this.j = text;
        this.k = text2;
        this.l = flag;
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
        String text2 = this.k;
        boolean flag = this.l;
        item2.w4(httpsFilteringMode, text, text2, flag);
    }
}
