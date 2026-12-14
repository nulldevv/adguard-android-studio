package o2;
import o2.K;
import e7.E;
import J.i;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final K e;

    public K$e(K item) {
        super(1);
        this.e = item;
    }

    public final void a(boolean flag) {
        K item = this.e;
        i item2 = K.c(item);
        if (!flag) {
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
            item2.A1(httpsFilteringMode);
            return;
        }
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = com.adguard.android.management.https.HttpsFilteringMode.OnlyDomainsFromList;
        item2.A1(httpsFilteringMode2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
