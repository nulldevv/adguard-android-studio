package V2;

/** SubdomainStatisticsViewModel.kt */
public final class n$i extends kotlin.jvm.internal.r implements t7.a {
    public final V2.n e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;
    public final String k;
    public final String l;

    public n$i(V2.n item, com.adguard.android.storage.DatePeriod datePeriod, String text, String text2, String text3) {
        super(0);
        this.e = item;
        this.i = datePeriod;
        this.j = text;
        this.k = text2;
        this.l = text3;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.n item = this.e;
        j1.c item2 = V2.n.e(item);
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        item2.T(datePeriod);
        V2.n item3 = this.e;
        String text = this.j;
        String text2 = this.k;
        String text3 = this.l;
        item3.h(text, text2, text3);
    }
}
