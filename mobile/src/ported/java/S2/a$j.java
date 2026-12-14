package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$j extends kotlin.jvm.internal.r implements t7.a {
    public final S2.a e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;
    public final String j;

    public a$j(S2.a item, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, String text) {
        super(0);
        this.e = item;
        this.i = httpsFilteringMode;
        this.j = text;
    }

    public final Integer a() {
        S2.a item = this.e;
        J.i item2 = item.h();
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        String text = this.j;
        int value = item2.c8(httpsFilteringMode, text);
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
