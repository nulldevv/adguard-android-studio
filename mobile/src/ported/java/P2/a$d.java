package P2;

/** LowLevelPreferencesBlockingModeViewModel.kt */
public final class a$d extends kotlin.jvm.internal.r implements t7.a {
    public final P2.a e;
    public final com.adguard.android.ui.preferences.catalog.BlockingModeType i;

    public a$d(P2.a item, com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType) {
        super(0);
        this.e = item;
        this.i = blockingModeType;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        P2.a item = this.e;
        y.c item2 = P2.a.b(item);
        item2.L6(true);
        P2.a item3 = this.e;
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = this.i;
        P2.a.k(item3, blockingModeType, (w3.c) null, 2, (Object) null);
    }
}
