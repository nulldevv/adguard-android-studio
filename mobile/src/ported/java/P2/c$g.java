package P2;

/** LowLevelPreferencesFallbackUpstreamsViewModel.kt */
public final class c$g extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final P2.c i;

    public c$g(String text, P2.c item) {
        super(0);
        this.e = text;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        String text = this.e;
        if (text == null) {
            return;
        }
        P2.c item = this.i;
        java.util.List list = P2.c.e(item, text);
        if (list == null) {
            return;
        }
        boolean flag = list.isEmpty();
        P2.c item2 = this.i;
        y.c item3 = P2.c.a(item2);
        com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType = item3.X1();
        com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType2 = com.adguard.android.storage.DnsFallbackUpstreamsType.CustomDns;
        if (dnsFallbackUpstreamsType != dnsFallbackUpstreamsType2) {
            P2.c item4 = this.i;
            y.c item5 = P2.c.a(item4);
            item5.D4(list);
            return;
        }
        if (!flag) {
            P2.c item6 = this.i;
            y.c item7 = P2.c.a(item6);
            item7.D4(list);
            return;
        }
        P2.c item8 = this.i;
        y.c item9 = P2.c.a(item8);
        com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType3 = com.adguard.android.storage.DnsFallbackUpstreamsType.Automatic;
        item9.F3(dnsFallbackUpstreamsType3);
        P2.c item10 = this.i;
        y.c item11 = P2.c.a(item10);
        item11.D4(list);
    }
}
