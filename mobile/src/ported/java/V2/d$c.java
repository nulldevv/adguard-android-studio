package V2;

/** AllSubdomainsStatisticsViewModel.kt */
public final class d$c extends kotlin.jvm.internal.r implements t7.a {
    public final V2.d e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;
    public final String k;

    public d$c(V2.d item, com.adguard.android.storage.DatePeriod datePeriod, String text, String text2) {
        super(0);
        this.e = item;
        this.i = datePeriod;
        this.j = text;
        this.k = text2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.d item = this.e;
        j1.c item2 = V2.d.c(item);
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        item2.T(datePeriod);
        V2.d item3 = this.e;
        String text = this.j;
        String text2 = this.k;
        item3.e(text, text2);
    }
}
