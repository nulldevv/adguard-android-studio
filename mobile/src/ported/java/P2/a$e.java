package P2;

/** LowLevelPreferencesBlockingModeViewModel.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public final P2.a e;
    public final w3.e i;

    public a$e(P2.a item, w3.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        P2.a item = this.e;
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = P2.a.a(item);
        if (blockingModeType != null) {
            P2.a item2 = this.e;
            w3.e item3 = this.i;
            w3.c item4 = item3.a();
            P2.a.d(item2, blockingModeType, item4);
            return;
        }
    }
}
