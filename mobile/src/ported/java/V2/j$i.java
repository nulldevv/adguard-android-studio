package V2;

/** DomainStatisticsViewModel.kt */
public final class j$i extends kotlin.jvm.internal.r implements t7.a {
    public final V2.j e;
    public final com.adguard.android.storage.DatePeriod i;
    public final String j;
    public final String k;

    public j$i(V2.j item, com.adguard.android.storage.DatePeriod datePeriod, String text, String text2) {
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
        V2.j item = this.e;
        j1.c item2 = V2.j.e(item);
        com.adguard.android.storage.DatePeriod datePeriod = this.i;
        item2.T(datePeriod);
        V2.j item3 = this.e;
        String text = this.j;
        String text2 = this.k;
        item3.h(text, text2);
    }
}
