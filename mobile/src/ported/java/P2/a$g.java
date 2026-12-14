package P2;

/** LowLevelPreferencesBlockingModeViewModel.kt */
public final class a$g extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.preferences.catalog.BlockingModeType e;
    public final P2.a i;
    public final com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode j;

    public a$g(com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType, P2.a item, com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode) {
        super(0);
        this.e = blockingModeType;
        this.i = item;
        this.j = blockingMode;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = this.e;
        int[] array = P2.a$g$a.a;
        int value = ((Enum) blockingModeType).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            P2.a item = this.i;
            y.c item2 = P2.a.b(item);
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = this.j;
            item2.e1(blockingMode);
            P2.a item3 = this.i;
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType2 = this.e;
            P2.a.k(item3, blockingModeType2, (w3.c) null, 2, (Object) null);
            return;
        }
        if (value2 == 2) {
            P2.a item4 = this.i;
            y.c item5 = P2.a.b(item4);
            com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode2 = this.j;
            item5.n0(blockingMode2);
            P2.a item6 = this.i;
            com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType3 = this.e;
            P2.a.k(item6, blockingModeType3, (w3.c) null, 2, (Object) null);
            return;
        }
        P2.a item7 = this.i;
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType4 = this.e;
        P2.a.k(item7, blockingModeType4, (w3.c) null, 2, (Object) null);
    }
}
