package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$h extends kotlin.jvm.internal.r implements t7.a {
    public final S2.a e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;
    public final String j;

    public a$h(S2.a item, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, String text) {
        super(0);
        this.e = item;
        this.i = httpsFilteringMode;
        this.j = text;
    }

    public final Boolean invokeTyped() {
        S2.a item = this.e;
        J.i item2 = item.h();
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        String text = this.j;
        boolean flag = item2.aa(httpsFilteringMode, text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
