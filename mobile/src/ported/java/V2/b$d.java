package V2;

/** AllCompaniesStatisticsViewModel.kt */
public final class b$d extends kotlin.jvm.internal.r implements t7.a {
    public final V2.b e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;

    public b$d(V2.b item, com.adguard.android.storage.DatePeriod datePeriod, String text) {
        super(0);
        this.e = item;
        this.i = datePeriod;
        this.j = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.b item = this.e;
        j1.c item2 = V2.b.d(item);
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        item2.T(datePeriod);
        V2.b item3 = this.e;
        String text = this.j;
        item3.g(text);
    }
}
