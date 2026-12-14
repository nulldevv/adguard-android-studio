package V2;

/** ApplicationStatisticsViewModel.kt */
public final class e$k extends kotlin.jvm.internal.r implements t7.a {
    public final V2.e e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;

    public e$k(V2.e item, com.adguard.android.storage.DatePeriod datePeriod, String text) {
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
        V2.e item = this.e;
        j1.c item2 = V2.e.h(item);
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        item2.T(datePeriod);
        V2.e item3 = this.e;
        String text = this.j;
        item3.m(text);
    }
}
